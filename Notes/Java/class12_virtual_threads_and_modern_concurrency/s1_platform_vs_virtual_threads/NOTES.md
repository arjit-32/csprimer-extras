# Platform Threads vs. Virtual Threads (Java 21 LTS - JEP 444)

## 1. First Principles & The Architectural Bottleneck

For 28 years (from Java 1.0 in 1995 to Java 20 in 2023), every `java.lang.Thread` was a **Platform Thread**:
- A **1:1 wrapper** around an underlying Operating System (kernel) thread.
- **Fixed Memory Cost**: Each OS thread reserves roughly **1 MB** of off-heap call stack memory by default (`-Xss`).
- **Scalability Limit**: Creating 10,000 threads consumes $\approx 10\text{ GB}$ of RAM solely for thread stacks, quickly triggering:
  ```
  java.lang.OutOfMemoryError: unable to create native thread
  ```
- **Context Switch Overhead**: Switching between thousands of platform threads requires kernel mode context switching, CPU register saving, CPU cache thrashing, and TLB flushes.
- **The Thread-Per-Request Dilemma**: In modern web microservices, threads spend $90\%+$ of their lifetime **blocked waiting on I/O** (network sockets, database queries, file systems, HTTP APIs), tying up precious OS threads while doing zero CPU work.

```
Classical 1:1 Model:
Java Thread ───> OS Kernel Thread (1 MB Stack) ───> CPU Core
(Limited to ~2,000 - 5,000 threads per JVM instance)
```

---

## 2. The Modern Solution: Virtual Threads (M:N Model)

Java 21 introduced **Virtual Threads (Project Loom - JEP 444)**:
- Virtual threads are lightweight threads managed entirely by the **Java Virtual Machine (JVM)**, not the OS kernel.
- **M:N Scheduling**: Millions of virtual threads ($M$) are multiplexed over a tiny pool of platform threads called **Carrier Threads** ($N$), typically sized to `Runtime.getRuntime().availableProcessors()`.
- **Minimal Footprint**:
  - A newly created virtual thread consumes only **a few hundred bytes** of heap memory.
  - Call stacks are allocated dynamically in the Java heap and resize as needed.
- **Non-blocking Blocking**: When a virtual thread executes a blocking operation (`Socket.read()`, `Thread.sleep()`, `LockSupport.park()`), HotSpot **unmounts** the virtual thread from its carrier thread and parks it in the heap. The carrier thread immediately picks up another virtual thread. When the I/O event completes, HotSpot **remounts** the continuation onto any available carrier thread and resumes execution!

```
Modern M:N Model:
Virtual Thread 1 ──┐
Virtual Thread 2 ──┼──> Carrier Thread (ForkJoinPool worker) ──> OS Kernel Thread ──> CPU Core
Virtual Thread K ──┘
```

---

## 3. Creating Virtual Threads

Java 21 provides builder APIs and factory methods:

```java
// 1. Direct creation and start
Thread vt1 = Thread.startVirtualThread(() -> {
    System.out.println("Running inside: " + Thread.currentThread());
});

// 2. Fluent Builder API
Thread vt2 = Thread.ofVirtual()
    .name("worker-", 1)
    .start(runnableTask);

// 3. Unstarted Virtual Thread
Thread vt3 = Thread.ofVirtual()
    .name("unstarted-task")
    .unstarted(runnableTask);
vt3.start();

// 4. ThreadFactory for integration with frameworks
ThreadFactory factory = Thread.ofVirtual().name("rpc-pool-", 0).factory();
```

---

## 4. Comparing Platform vs Virtual Threads

| Property | Platform Thread (`Thread`) | Virtual Thread (`VirtualThread`) |
| :--- | :--- | :--- |
| **Managed By** | Operating System Kernel (1:1) | Java Virtual Machine (M:N) |
| **Memory Footprint** | $\approx 1\text{ MB}$ reserved per thread | $\approx 200\text{--}1,000\text{ bytes}$ initial heap |
| **Max Practical Count** | $1,000\text{ to }5,000$ per JVM | **$1,000,000+$** per JVM |
| **Context Switch Cost** | Kernel transition, high CPU cost | JVM Continuation yield, cheap user-space |
| **Lifecycle Design** | Expensive: Pool them (`ThreadPoolExecutor`) | Ephemeral: **Never pool them!** Create & discard |
| **Best Used For** | Continuous heavy CPU computation | Concurrent I/O, network requests, DB calls |

---

## 5. Teaching Talking Points & Classroom Discussion

- **Ask Students**: *"Do virtual threads make individual HTTP requests run faster?"*
  - *Answer*: **No!** A single I/O call takes the exact same latency. Virtual threads increase **system throughput** (handling 100,000 concurrent requests without queueing or dropping), not raw single-thread computation speed.
- **Continuation Magic**: Explain that HotSpot stores call frames in an internal `Continuation` object. Yielding a continuation is just an ordinary object reference manipulation in Java heap.
