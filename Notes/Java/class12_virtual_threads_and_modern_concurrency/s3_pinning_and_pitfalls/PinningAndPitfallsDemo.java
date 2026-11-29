package class12_virtual_threads_and_modern_concurrency.s3_pinning_and_pitfalls;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PinningAndPitfallsDemo — Diagnosing and Fixing Virtual Thread Pitfalls.
 *
 * Demonstrates:
 * 1. Carrier Pinning with synchronized and blocking operations.
 * 2. The Solution: Non-pinning synchronization using ReentrantLock.
 * 3. CPU-bound vs. I/O-bound reality: Virtual threads do NOT accelerate CPU work.
 * 4. ThreadLocal considerations with virtual threads.
 */
public class PinningAndPitfallsDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Carrier Pinning with 'synchronized' ===");
        demonstrateSynchronizedPinning();

        System.out.println("\n=== 2. Modern Solution: ReentrantLock (No Pinning) ===");
        demonstrateReentrantLockFix();

        System.out.println("\n=== 3. CPU-Bound Workload Reality Check ===");
        demonstrateCpuBoundWork();

        System.out.println("\n=== 4. ThreadLocal Memory Multiplier Warning ===");
        demonstrateThreadLocalBehavior();
    }

    /**
     * Demonstrates pinning: When a virtual thread blocks inside a 'synchronized'
     * block, the JVM CANNOT unmount it from the carrier thread!
     */
    static void demonstrateSynchronizedPinning() throws InterruptedException {
        Object monitor = new Object();

        Thread vt = Thread.ofVirtual().name("pinned-worker").start(() -> {
            synchronized (monitor) {
                System.out.println("[SYNCHRONIZED] Acquired monitor lock on " + Thread.currentThread());
                try {
                    // Blocking inside synchronized PINs the carrier thread!
                    Thread.sleep(Duration.ofMillis(100));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("[SYNCHRONIZED] Completed work on " + Thread.currentThread());
            }
        });
        vt.join();
        System.out.println("Note: If thousands of threads do this, carrier pool threads get exhausted!");
    }

    /**
     * Demonstrates the solution: ReentrantLock allows the virtual thread
     * to safely unmount its continuation while parked waiting on the lock or I/O.
     */
    static void demonstrateReentrantLockFix() throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();

        Thread vt = Thread.ofVirtual().name("lock-worker").start(() -> {
            lock.lock();
            try {
                System.out.println("[REENTRANT_LOCK] Acquired lock cleanly on " + Thread.currentThread());
                // Non-pinning sleep: Unmounts smoothly from the carrier!
                Thread.sleep(Duration.ofMillis(100));
                System.out.println("[REENTRANT_LOCK] Resumed cleanly on " + Thread.currentThread());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
            }
        });
        vt.join();
        System.out.println("Result: Carrier thread was free to serve other virtual threads during sleep!");
    }

    /**
     * Demonstrates that Virtual Threads do NOT speed up CPU-bound calculations.
     * CPU computation is bounded by physical CPU cores, not thread count.
     */
    static void demonstrateCpuBoundWork() throws Exception {
        int tasks = 8;
        int computations = 5_000_000;

        // Run on Virtual Threads
        Instant startVt = Instant.now();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < tasks; i++) {
                executor.submit(() -> computePrimes(computations));
            }
        }
        long vtDuration = Duration.between(startVt, Instant.now()).toMillis();

        // Run on Platform Threads (sized to available cores)
        int cores = Runtime.getRuntime().availableProcessors();
        Instant startPt = Instant.now();
        try (var executor = Executors.newFixedThreadPool(cores)) {
            for (int i = 0; i < tasks; i++) {
                executor.submit(() -> computePrimes(computations));
            }
        }
        long ptDuration = Duration.between(startPt, Instant.now()).toMillis();

        System.out.printf("CPU-Bound computation (%d tasks, %d cores):%n", tasks, cores);
        System.out.printf("  Virtual Threads Executor: %,d ms%n", vtDuration);
        System.out.printf("  Fixed Platform Pool (%d): %,d ms%n", cores, ptDuration);
        System.out.println("Insight: Virtual threads are for concurrent I/O throughput, NOT CPU speedup.");
    }

    private static long computePrimes(int limit) {
        long count = 0;
        for (int i = 2; i < limit; i++) {
            if (isPrime(i)) count++;
        }
        return count;
    }

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /**
     * Demonstrates ThreadLocal behavior with virtual threads.
     */
    private static final ThreadLocal<String> TRANSACTION_CONTEXT = new ThreadLocal<>();

    static void demonstrateThreadLocalBehavior() throws InterruptedException {
        Thread vt = Thread.ofVirtual().name("tx-worker").start(() -> {
            TRANSACTION_CONTEXT.set("TX-99824-ACTIVE");
            System.out.println("ThreadLocal inside Virtual Thread: " + TRANSACTION_CONTEXT.get());
            // Always clean up to prevent memory leaks across huge thread counts
            TRANSACTION_CONTEXT.remove();
        });
        vt.join();
        System.out.println("Warning: In Java 21+, use Scoped Values (ScopedValue) instead of heavy ThreadLocals.");
    }
}
