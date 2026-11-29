package class12_virtual_threads_and_modern_concurrency.s2_virtual_thread_executors;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * VirtualThreadExecutorsDemo — Java 21 LTS Executors.newVirtualThreadPerTaskExecutor.
 *
 * Demonstrates:
 * 1. Idiomatic try-with-resources lifecycle with ExecutorService.
 * 2. Submitting Callables and retrieving Future results.
 * 3. Side-by-side throughput benchmark:
 *    Fixed Platform Pool (20 threads) vs. Virtual Thread Executor (unbounded M:N).
 * 4. Protecting downstream resources using Semaphore instead of thread pools.
 */
public class VirtualThreadExecutorsDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Modern Try-With-Resources Executor Lifecycle ===");
        demonstrateTryWithResourcesExecutor();

        System.out.println("\n=== 2. Throughput Benchmark: Platform Pool vs. Virtual Threads ===");
        int totalTasks = 200;
        int simulatedIoDelayMs = 50;

        benchmarkPlatformThreadPool(totalTasks, simulatedIoDelayMs, 20);
        benchmarkVirtualThreadExecutor(totalTasks, simulatedIoDelayMs);

        System.out.println("\n=== 3. Rate-Limiting Downstream I/O with Semaphores ===");
        demonstrateSemaphoreThrottling();
    }

    /**
     * Demonstrates the modern AutoCloseable pattern with VirtualThreadPerTaskExecutor.
     * The try block automatically waits for all submitted tasks to complete before exiting!
     */
    static void demonstrateTryWithResourcesExecutor() throws ExecutionException, InterruptedException {
        List<Future<String>> futures = new ArrayList<>();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 5; i++) {
                final int taskId = i;
                Future<String> future = executor.submit(() -> {
                    Thread.sleep(Duration.ofMillis(50));
                    return "Result from Task #" + taskId + " on " + Thread.currentThread();
                });
                futures.add(future);
            }
            System.out.println("Submitted 5 tasks. Waiting at try-with-resources closing brace...");
        } // All tasks are guaranteed to have completed here!

        System.out.println("All tasks finished successfully. Results:");
        for (Future<String> f : futures) {
            System.out.println("  -> " + f.get());
        }
    }

    /**
     * Runs 200 tasks against a fixed platform thread pool of 20 threads.
     * Throughput is bounded by pool size: 200 tasks / 20 threads = 10 rounds of 50ms = ~500ms.
     */
    static void benchmarkPlatformThreadPool(int tasks, int ioDelayMs, int poolSize) throws InterruptedException {
        System.out.printf("Running %,d tasks on FixedThreadPool(%d)...%n", tasks, poolSize);
        Instant start = Instant.now();

        try (ExecutorService executor = Executors.newFixedThreadPool(poolSize)) {
            for (int i = 0; i < tasks; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(Duration.ofMillis(ioDelayMs));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        } // waits for completion

        long elapsed = Duration.between(start, Instant.now()).toMillis();
        System.out.printf("  [FixedThreadPool(%d)] Finished in: %,d ms%n", poolSize, elapsed);
    }

    /**
     * Runs 200 tasks against a virtual thread per task executor.
     * All 200 tasks run concurrently: Total time = ~50ms!
     */
    static void benchmarkVirtualThreadExecutor(int tasks, int ioDelayMs) throws InterruptedException {
        System.out.printf("Running %,d tasks on VirtualThreadPerTaskExecutor...%n", tasks);
        Instant start = Instant.now();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < tasks; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(Duration.ofMillis(ioDelayMs));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        } // waits for completion

        long elapsed = Duration.between(start, Instant.now()).toMillis();
        System.out.printf("  [VirtualThreads] Finished in: %,d ms%n", elapsed);
    }

    /**
     * Demonstrates how to throttle database queries or 3rd-party API calls
     * when using virtual threads: use a Semaphore, NOT a thread pool!
     */
    static void demonstrateSemaphoreThrottling() {
        int maxConcurrentDbConnections = 3;
        Semaphore dbConnectionPool = new Semaphore(maxConcurrentDbConnections);

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 6; i++) {
                final int reqId = i;
                executor.submit(() -> {
                    try {
                        // Acquire permit before hitting the downstream limited resource
                        dbConnectionPool.acquire();
                        try {
                            System.out.printf("[DB] Request %d acquired DB connection permit on %s%n", 
                                reqId, Thread.currentThread());
                            Thread.sleep(Duration.ofMillis(60)); // Simulating DB query
                        } finally {
                            dbConnectionPool.release();
                            System.out.printf("[DB] Request %d released DB connection permit.%n", reqId);
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
    }
}
