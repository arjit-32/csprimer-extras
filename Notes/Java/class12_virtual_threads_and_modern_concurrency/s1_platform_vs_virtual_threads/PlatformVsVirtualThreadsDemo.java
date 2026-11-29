package class12_virtual_threads_and_modern_concurrency.s1_platform_vs_virtual_threads;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * PlatformVsVirtualThreadsDemo — Java 21 LTS Virtual Threads (JEP 444).
 *
 * Demonstrates:
 * 1. How to create and inspect Virtual Threads.
 * 2. Revealing the underlying Carrier Thread during execution.
 * 3. Mounting and Unmounting during blocking operations.
 * 4. High-scale throughput: Spawning 10,000 concurrent Virtual Threads effortlessly.
 */
public class PlatformVsVirtualThreadsDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Inspecting Platform vs. Virtual Threads ===");
        inspectCurrentThread();

        System.out.println("\n=== 2. Creating Virtual Threads using Different APIs ===");
        demonstrateCreationApis();

        System.out.println("\n=== 3. Carrier Thread Mounting & Unmounting ===");
        demonstrateMountingBehavior();

        System.out.println("\n=== 4. Scalability Challenge: Spawning 10,000 Virtual Threads ===");
        spawnTenThousandVirtualThreads();
    }

    /**
     * Inspects the current thread (the main thread is a Platform Thread).
     */
    static void inspectCurrentThread() {
        Thread mainThread = Thread.currentThread();
        System.out.println("Thread Name     : " + mainThread.getName());
        System.out.println("Is Virtual?     : " + mainThread.isVirtual());
        System.out.println("Thread Group    : " + mainThread.getThreadGroup().getName());
        System.out.println("ToString output : " + mainThread);
    }

    /**
     * Demonstrates the three canonical Java 21 methods to create Virtual Threads.
     */
    static void demonstrateCreationApis() throws InterruptedException {
        // Method 1: Thread.startVirtualThread
        Thread vt1 = Thread.startVirtualThread(() -> {
            System.out.printf("[Method 1] Fast start: %s | isVirtual=%b%n", 
                Thread.currentThread(), Thread.currentThread().isVirtual());
        });
        vt1.join();

        // Method 2: Fluent Builder API
        Thread vt2 = Thread.ofVirtual()
            .name("custom-worker-1")
            .start(() -> {
                System.out.printf("[Method 2] Fluent builder: %s | isVirtual=%b%n", 
                    Thread.currentThread(), Thread.currentThread().isVirtual());
            });
        vt2.join();

        // Method 3: Virtual ThreadFactory (Ideal for ExecutorService integration)
        ThreadFactory factory = Thread.ofVirtual().name("factory-worker-", 1).factory();
        Thread vt3 = factory.newThread(() -> {
            System.out.printf("[Method 3] ThreadFactory: %s | isVirtual=%b%n", 
                Thread.currentThread(), Thread.currentThread().isVirtual());
        });
        vt3.start();
        vt3.join();
    }

    /**
     * Demonstrates that when a virtual thread blocks (e.g. Thread.sleep),
     * it unmounts from its carrier thread and can be remounted on a different
     * carrier thread when it wakes up.
     */
    static void demonstrateMountingBehavior() throws InterruptedException {
        Thread vt = Thread.ofVirtual().name("hopping-thread").start(() -> {
            System.out.println("Before sleep : " + Thread.currentThread());
            try {
                // Thread.sleep() blocks the virtual thread, UNMOUNTING it from the carrier
                Thread.sleep(Duration.ofMillis(100));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            // Upon waking, it may remount on ANY available carrier thread
            System.out.println("After sleep  : " + Thread.currentThread());
        });
        vt.join();
    }

    /**
     * Spawns 10,000 Virtual Threads concurrently.
     * Each thread simulates a 200ms network round-trip.
     * On traditional platform threads, 10,000 threads would require ~10 GB of RAM
     * and likely crash the JVM with OutOfMemoryError.
     */
    static void spawnTenThousandVirtualThreads() throws InterruptedException {
        int taskCount = 10_000;
        AtomicInteger completedCount = new AtomicInteger(0);

        System.out.printf("Starting %,d concurrent virtual threads...%n", taskCount);
        Instant start = Instant.now();

        Thread[] threads = new Thread[taskCount];
        for (int i = 0; i < taskCount; i++) {
            threads[i] = Thread.ofVirtual().start(() -> {
                try {
                    // Simulate I/O latency (e.g., HTTP request or database query)
                    Thread.sleep(Duration.ofMillis(100));
                    completedCount.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Wait for all 10,000 virtual threads to finish
        for (Thread t : threads) {
            t.join();
        }

        Instant end = Instant.now();
        long elapsedMillis = Duration.between(start, end).toMillis();

        System.out.printf("SUCCESS! Completed %,d tasks in %,d ms.%n", completedCount.get(), elapsedMillis);
        System.out.println("Memory consumed: Minimal heap allocations (no 1MB OS stack per thread!).");
    }
}
