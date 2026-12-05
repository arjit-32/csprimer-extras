# Virtual Thread Executors & Lifecycle (Java 21)

## 1. Never Pool Virtual Threads
For platform threads, we used fixed pools (`Executors.newFixedThreadPool(100)`) because creating OS threads is slow and expensive.

Virtual threads are cheap to create and discard, so **pooling them is an anti-pattern**. Instead, spawn a fresh virtual thread for every task:

```java
ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
```
- Each `submit(...)` or `execute(...)` creates a new virtual thread that is garbage-collected when done.

---

## 2. Clean Shutdown with `try-with-resources`
Since Java 19+, `ExecutorService` implements `AutoCloseable`:

```java
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    Future<String> f1 = executor.submit(task1);
    Future<String> f2 = executor.submit(task2);
    // submit as many tasks as needed...
}   // automatically shuts down and waits for all submitted tasks to finish!
```
No manual `shutdown()` / `awaitTermination()` boilerplate required.

---

## 3. Practical Rules
1. **Great for I/O-heavy work:** If 1,000 tasks each wait 100 ms on an API call, a 50-thread platform pool takes ~2 seconds (queuing 950 tasks), while `newVirtualThreadPerTaskExecutor()` runs all 1,000 concurrently in ~100 ms.
2. **Throttling external systems:** If a database only allows 20 concurrent connections, don't create a pool of 20 virtual threads — use a **`Semaphore(20)`** inside the task to limit concurrent DB calls cleanly.
