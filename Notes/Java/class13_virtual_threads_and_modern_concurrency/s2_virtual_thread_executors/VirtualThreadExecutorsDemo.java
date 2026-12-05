package class13_virtual_threads_and_modern_concurrency.s2_virtual_thread_executors;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;

/**
 * VirtualThreadExecutorsDemo — try-with-resources executor, throughput comparison, and Semaphore throttling.
 */
public class VirtualThreadExecutorsDemo {

    static void sleepMs(long ms) {
        try {
            Thread.sleep(Duration.ofMillis(ms));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. try-with-resources Executor ===");
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> f1 = executor.submit(() -> { sleepMs(50); return "Task 1 done"; });
            Future<String> f2 = executor.submit(() -> { sleepMs(50); return "Task 2 done"; });
            System.out.println(f1.get() + " | " + f2.get());
        } // automatically shuts down and waits for all tasks

        System.out.println("\n=== 2. Throughput: Fixed Pool(20) vs Virtual Threads (200 I/O tasks) ===");
        Instant t1 = Instant.now();
        try (var pool = Executors.newFixedThreadPool(20)) {
            for (int i = 0; i < 200; i++) pool.submit(() -> sleepMs(50));
        }
        System.out.println("FixedThreadPool(20) : " + Duration.between(t1, Instant.now()).toMillis() + " ms");

        Instant t2 = Instant.now();
        try (var vt = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 200; i++) vt.submit(() -> sleepMs(50));
        }
        System.out.println("VirtualThreads      : " + Duration.between(t2, Instant.now()).toMillis() + " ms");

        System.out.println("\n=== 3. Rate-Limiting External Calls with Semaphore ===");
        Semaphore dbPermits = new Semaphore(3);   // max 3 concurrent DB calls
        try (var vt = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 5; i++) {
                int id = i;
                vt.submit(() -> {
                    try {
                        dbPermits.acquire();
                        try {
                            System.out.println("DB query " + id + " running");
                            sleepMs(50);
                        } finally {
                            dbPermits.release();
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
    }
}
