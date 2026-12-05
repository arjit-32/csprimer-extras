package class13_virtual_threads_and_modern_concurrency.s3_pinning_and_pitfalls;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

/**
 * PinningAndPitfallsDemo — ReentrantLock vs synchronized pinning, and CPU-bound tasks.
 */
public class PinningAndPitfallsDemo {

    static void sleepMs(long ms) {
        try {
            Thread.sleep(Duration.ofMillis(ms));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. synchronized Pins the Carrier Thread ===");
        Object monitor = new Object();
        Thread pinned = Thread.ofVirtual().start(() -> {
            synchronized (monitor) {
                System.out.println("Inside synchronized on " + Thread.currentThread());
                sleepMs(50); // cannot unmount while inside synchronized
            }
        });
        pinned.join();

        System.out.println("\n=== 2. ReentrantLock Unmounts Cleanly (No Pinning) ===");
        ReentrantLock lock = new ReentrantLock();
        Thread unpinned = Thread.ofVirtual().start(() -> {
            lock.lock();
            try {
                System.out.println("Before sleep: " + Thread.currentThread());
                sleepMs(50); // unmounts cleanly!
                System.out.println("After sleep : " + Thread.currentThread());
            } finally {
                lock.unlock();
            }
        });
        unpinned.join();

        System.out.println("\n=== 3. CPU-Bound Work Doesn't Speed Up with Virtual Threads ===");
        try (var vt = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 4; i++) {
                vt.submit(() -> {
                    long sum = 0;
                    for (long j = 0; j < 50_000_000; j++) sum += j;
                    return sum;
                });
            }
        }
        System.out.println("Tip: use platform pools for heavy CPU work, virtual threads for I/O.");
    }
}
