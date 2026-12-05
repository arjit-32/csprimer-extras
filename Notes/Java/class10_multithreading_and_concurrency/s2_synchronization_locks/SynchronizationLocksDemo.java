package class10_multithreading_and_concurrency.s2_synchronization_locks;

import java.util.concurrent.locks.ReentrantLock;

/**
 * SynchronizationLocksDemo — Demonstrates race conditions, synchronized blocks,
 * and ReentrantLock protection.
 */
public class SynchronizationLocksDemo {

    // Unsafe counter demonstrating race condition
    static class UnsafeCounter {
        private int count = 0;
        public void increment() { count++; } // Non-atomic read-modify-write
        public int getCount() { return count; }
    }

    // Synchronized counter (thread-safe)
    static class SynchronizedCounter {
        private int count = 0;
        public synchronized void increment() { count++; }
        public synchronized int getCount() { return count; }
    }

    // Explicit Lock counter (ReentrantLock)
    static class LockCounter {
        private final ReentrantLock lock = new ReentrantLock();
        private int count = 0;

        public void increment() {
            lock.lock();
            try {
                count++;
            } finally {
                lock.unlock(); // Always release in finally block
            }
        }

        public int getCount() {
            lock.lock();
            try {
                return count;
            } finally {
                lock.unlock();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int threads = 10;
        int incrementsPerThread = 10_000;
        int expectedTotal = threads * incrementsPerThread;

        System.out.println("=== 1. Live Race Condition Demonstration ===");
        UnsafeCounter unsafe = new UnsafeCounter();
        runBenchmark(threads, incrementsPerThread, unsafe::increment);
        System.out.printf("Unsafe count: %,d (Expected: %,d) -> MISSED UPDATES!%n", 
            unsafe.getCount(), expectedTotal);

        System.out.println("\n=== 2. Thread-Safe synchronized Counter ===");
        SynchronizedCounter safeSync = new SynchronizedCounter();
        runBenchmark(threads, incrementsPerThread, safeSync::increment);
        System.out.printf("Synchronized count: %,d (Expected: %,d) -> PERFECT!%n", 
            safeSync.getCount(), expectedTotal);

        System.out.println("\n=== 3. Thread-Safe ReentrantLock Counter ===");
        LockCounter safeLock = new LockCounter();
        runBenchmark(threads, incrementsPerThread, safeLock::increment);
        System.out.printf("ReentrantLock count: %,d (Expected: %,d) -> PERFECT!%n", 
            safeLock.getCount(), expectedTotal);
    }

    private static void runBenchmark(int threadCount, int iterations, Runnable task) throws InterruptedException {
        Thread[] pool = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            pool[i] = new Thread(() -> {
                for (int j = 0; j < iterations; j++) {
                    task.run();
                }
            });
            pool[i].start();
        }
        for (Thread t : pool) {
            t.join();
        }
    }
}
