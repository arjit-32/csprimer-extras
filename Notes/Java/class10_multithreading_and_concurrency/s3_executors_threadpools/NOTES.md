# The Executor Framework & Thread Pools

## 1. Why Thread Pools?
Spawning threads manually with `new Thread()` in server applications leads to severe issues:
1. **Thread Creation Overhead**: Creating an OS thread takes milliseconds and allocates ~1MB stack memory.
2. **Resource Exhaustion**: If 10,000 requests arrive, creating 10,000 platform threads will crash the JVM with `OutOfMemoryError`.
3. **Context Switching Thrashing**: Having more threads than CPU cores causes excessive CPU context switching, decreasing overall throughput.

A **Thread Pool** maintains a pool of worker threads that take tasks from a blocking queue, execute them, and return to the pool for reuse.

---

## 2. Core Executor Services (`java.util.concurrent`)

### Common Thread Pool Factories:
- `Executors.newFixedThreadPool(int nThreads)`: Bounded pool with a fixed number of threads. Perfect for controlling resource usage.
- `Executors.newCachedThreadPool()`: Dynamically creates threads as needed and reclaims idle threads after 60s. Suitable for short asynchronous tasks.
- `Executors.newSingleThreadExecutor()`: Single worker thread executing tasks sequentially in FIFO order.

---

## 3. Submitting Tasks & Futures
- `execute(Runnable)`: Fire-and-forget; returns `void`.
- `submit(Callable<T>)`: Returns a `Future<T>` representing pending result.

```java
ExecutorService pool = Executors.newFixedThreadPool(4);
Future<Integer> future = pool.submit(() -> {
    Thread.sleep(100);
    return 42;
});

Integer result = future.get(); // Blocks until task completes!
pool.shutdown();
```
