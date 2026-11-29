# Virtual Thread Pinning & Common Pitfalls (Java 21 LTS)

## 1. What is Carrier Thread Pinning?

Under normal conditions, when a virtual thread performs a blocking operation (network socket read, database call, `Thread.sleep()`), the JVM **unmounts** it from the underlying carrier thread.

However, in certain scenarios, the virtual thread **cannot unmount**. It remains **pinned** to its carrier thread:
- The carrier thread (an OS platform thread in `ForkJoinPool`) is blocked alongside the virtual thread.
- If multiple virtual threads block while pinned, the carrier pool becomes starved.
- Other virtual threads waiting to run cannot get scheduled, causing severe system latency spikes.

---

## 2. The Two Causes of Pinning

1. **Inside a `synchronized` Block or Method**:
   - The classical Java object monitor (`monitorenter` / `monitorexit`) is historically tied to the native C-stack frame of the carrier thread.
   - When a virtual thread blocks inside `synchronized (lock) { ... }`, the JVM cannot safely detach the call frame.
2. **Inside Native Calls (JNI / FFM)**:
   - When calling native C/C++ code or foreign function bindings.

---

## 3. The Modern Solution: `ReentrantLock`

To prevent carrier thread pinning in modern Java 21+ applications:
**Replace `synchronized` blocks with `java.util.concurrent.locks.ReentrantLock`.**

```java
// PROBLEM: Pins the carrier thread if a blocking operation occurs inside:
public synchronized void processTransaction() {
    callExternalPaymentGateway(); // BLOCKS while pinning carrier thread!
}

// SOLUTION: Unmounts cleanly without pinning:
private final ReentrantLock lock = new ReentrantLock();

public void processTransaction() {
    lock.lock();
    try {
        callExternalPaymentGateway(); // Unmounts smoothly! Carrier stays free.
    } finally {
        lock.unlock();
    }
}
```

### Why does `ReentrantLock` work?
`ReentrantLock` is implemented in pure Java using `java.util.concurrent.locks.LockSupport.park()`.
Project Loom modified `LockSupport.park()` inside the JVM so that it notifies the virtual thread scheduler to unmount the continuation immediately.

---

## 4. Diagnosing Pinning with JVM Flags

You can instruct the JVM to print a stack trace whenever a virtual thread pins its carrier:

```bash
# Print stack trace when pinned on blocking operations:
java -Djdk.tracePinnedThreads=short -cp . MyClass

# Print full detailed stack traces:
java -Djdk.tracePinnedThreads=full -cp . MyClass
```

---

## 5. Other Critical Pitfalls Every Engineer Must Avoid

### A. Using Virtual Threads for CPU-Bound Work
- Virtual threads provide zero throughput benefit for computationally heavy algorithms (e.g. video encoding, cryptographic hashing, matrix multiplication).
- CPU-bound work is limited by the number of physical CPU cores, not the number of threads. Use platform thread pools or `ForkJoinPool` for CPU-bound tasks.

### B. Excessive `ThreadLocal` Memory Usage
- Platform thread pools usually have 20–200 threads. Allocating a 1 MB buffer in a `ThreadLocal` used $\approx 200\text{ MB}$.
- With virtual threads, you might have $500,000$ concurrent threads. If each allocates a 1 MB `ThreadLocal`, you will consume **500 GB** and crash with `OutOfMemoryError`!
- *Recommendation*: Prefer explicit parameter passing, or use Java 21+ **Scoped Values** (`ScopedValue`).

### C. Pooling Virtual Threads
- Never wrap virtual threads in a bounded `ThreadPoolExecutor`. Virtual threads are designed to be short-lived, unpooled, and discarded after execution.

---

## 6. Teaching Talking Points & Summary Table

| Scenario | Legacy Java Idiom | Modern Java 21+ Idiom |
| :--- | :--- | :--- |
| **Mutual Exclusion with I/O** | `synchronized(this)` | `ReentrantLock` |
| **Task Execution** | `Executors.newFixedThreadPool(100)` | `Executors.newVirtualThreadPerTaskExecutor()` |
| **Limiting Downstream Access** | Sizing thread pool to 10 | `Semaphore(10)` inside task |
| **Thread Context** | Heavy `ThreadLocal` caches | Scoped Values / direct method arguments |
