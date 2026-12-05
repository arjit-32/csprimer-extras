package class10_multithreading_and_concurrency.s3_executors_threadpools;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * ExecutorsThreadPoolsDemo — Demonstrates FixedThreadPool, Callable, Future,
 * and CountDownLatch coordination.
 */
public class ExecutorsThreadPoolsDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. FixedThreadPool & Callable/Future ===");
        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(4);

        List<Future<String>> results = new ArrayList<>();
        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            // Submit Callable task returning a value
            Future<String> f = pool.submit(() -> {
                Thread.sleep(50);
                return "Task #" + taskId + " completed by " + Thread.currentThread().getName();
            });
            results.add(f);
        }

        for (Future<String> f : results) {
            System.out.println("Result: " + f.get());
        }

        pool.shutdown();
        System.out.println("ThreadPool shut down cleanly.");

        System.out.println("\n=== 2. Coordination with CountDownLatch ===");
        int workerCount = 3;
        CountDownLatch latch = new CountDownLatch(workerCount);

        for (int i = 1; i <= workerCount; i++) {
            final int id = i;
            new Thread(() -> {
                try {
                    Thread.sleep(50 * id);
                    System.out.println("Worker " + id + " finished initializing subsystem.");
                } catch (InterruptedException ignored) {
                } finally {
                    latch.countDown(); // Decrement count
                }
            }).start();
        }

        System.out.println("Main thread waiting for all subsystems to initialize...");
        latch.await(); // Blocks until latch count reaches zero
        System.out.println("All subsystems initialized! Server ready to accept traffic.");
    }
}
