package class09_multithreading_and_concurrency.s4_atomic_and_cas;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * AtomicVariablesDemo — Demonstrates Lock-Free CAS with AtomicInteger,
 * AtomicReference state machines, and deadlock prevention.
 */
public class AtomicVariablesDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Lock-Free AtomicInteger Benchmark ===");
        int threadCount = 10;
        int incrementsPerThread = 50_000;
        int expectedTotal = threadCount * incrementsPerThread;

        AtomicInteger atomicCount = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(threadCount);

        for (int i = 0; i < threadCount; i++) {
            new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    atomicCount.incrementAndGet(); // Atomic CAS increment!
                }
                latch.countDown();
            }).start();
        }

        latch.await();
        System.out.printf("Atomic count: %,d (Expected: %,d) -> Zero locks used!%n", 
            atomicCount.get(), expectedTotal);

        System.out.println("\n=== 2. Lock-Free State Machine with AtomicReference ===");
        record ServerState(String status, long timestamp) {}

        AtomicReference<ServerState> stateRef = new AtomicReference<>(
            new ServerState("INITIALIZING", System.currentTimeMillis())
        );

        System.out.println("Initial state: " + stateRef.get());

        // Attempting CAS update
        ServerState expectedOld = stateRef.get();
        ServerState updatedState = new ServerState("RUNNING", System.currentTimeMillis());

        boolean success = stateRef.compareAndSet(expectedOld, updatedState);
        System.out.println("CAS state transition successful? " + success);
        System.out.println("Current active state: " + stateRef.get());

        System.out.println("\n=== 3. Deadlock Demonstration & Safe Lock Ordering ===");
        demonstrateSafeLockOrdering();
    }

    private static void demonstrateSafeLockOrdering() throws InterruptedException {
        Object resourceA = new Object();
        Object resourceB = new Object();

        // Safe global lock ordering rule: Always acquire A before B!
        Thread t1 = new Thread(() -> {
            synchronized (resourceA) {
                System.out.println("[Thread 1] Acquired Resource A");
                synchronized (resourceB) {
                    System.out.println("[Thread 1] Acquired Resource B");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (resourceA) { // Orders identically to Thread 1 (prevents deadlock!)
                System.out.println("[Thread 2] Acquired Resource A");
                synchronized (resourceB) {
                    System.out.println("[Thread 2] Acquired Resource B");
                }
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Both threads finished smoothly with strict global lock ordering.");
    }
}
