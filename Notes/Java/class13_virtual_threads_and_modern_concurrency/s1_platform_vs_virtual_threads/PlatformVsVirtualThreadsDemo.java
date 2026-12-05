package class13_virtual_threads_and_modern_concurrency.s1_platform_vs_virtual_threads;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * PlatformVsVirtualThreadsDemo — creating virtual threads and running 10,000 concurrently.
 */
public class PlatformVsVirtualThreadsDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main thread isVirtual? " + Thread.currentThread().isVirtual());

        // 1. Create and start a virtual thread
        Thread vt = Thread.ofVirtual().name("worker-1").start(() -> {
            System.out.println("Before sleep: " + Thread.currentThread());
            try {
                Thread.sleep(Duration.ofMillis(50)); // unmounts from carrier thread
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("After sleep : " + Thread.currentThread());
        });
        vt.join();

        // 2. Spawn 10,000 virtual threads concurrently
        int count = 10_000;
        AtomicInteger done = new AtomicInteger();
        Instant start = Instant.now();

        Thread[] threads = new Thread[count];
        for (int i = 0; i < count; i++) {
            threads[i] = Thread.startVirtualThread(() -> {
                try {
                    Thread.sleep(Duration.ofMillis(100)); // simulated I/O
                    done.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        for (Thread t : threads) {
            t.join();
        }

        long ms = Duration.between(start, Instant.now()).toMillis();
        System.out.printf("Completed %,d virtual threads in %,d ms%n", done.get(), ms);
    }
}
