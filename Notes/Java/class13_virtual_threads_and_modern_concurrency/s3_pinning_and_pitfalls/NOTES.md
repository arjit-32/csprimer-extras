# Virtual Thread Pinning & Pitfalls (Java 21)

## 1. What Is Pinning?
Normally, when a virtual thread blocks on I/O or `Thread.sleep()`, the JVM unmounts it so the underlying OS carrier thread can run another task.

**Pinning** happens when the virtual thread **cannot unmount** — it stays stuck on its carrier thread while waiting, starving other virtual threads if many do this at once.

### Two causes of pinning
1. Blocking inside a **`synchronized`** block or method (the main one to watch out for).
2. Blocking inside a native C/JNI call.

---

## 2. Fix: Use `ReentrantLock` Instead of `synchronized`
If code inside a lock performs I/O or waits, replace `synchronized` with `ReentrantLock` — virtual threads unmount cleanly while waiting on a `ReentrantLock`:

```java
// BAD: pins the carrier thread during I/O
public synchronized void process() {
    callExternalApi();
}

// GOOD: unmounts cleanly
private final ReentrantLock lock = new ReentrantLock();

public void process() {
    lock.lock();
    try {
        callExternalApi();
    } finally {
        lock.unlock();
    }
}
```
*(You can detect pinning at runtime with `-Djdk.tracePinnedThreads=short`.)*

---

## 3. Other Pitfalls to Avoid
| Mistake | Why it hurts | What to do instead |
|---|---|---|
| Using virtual threads for **CPU-heavy** work | CPU cores are still the bottleneck | Use platform thread pools / `ForkJoinPool` |
| Heavy **`ThreadLocal` buffers** | 500,000 threads × 1 MB buffer = OOM | Pass values as parameters or use `ScopedValue` |
| **Pooling** virtual threads | Wastes memory, caps concurrency | Use `Executors.newVirtualThreadPerTaskExecutor()` |
