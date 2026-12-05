package class10_multithreading_and_concurrency.s1_threads_lifecycle;

/**
 * ThreadsLifecycleDemo — Demonstrates thread creation, thread states, and join().
 */
public class ThreadsLifecycleDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Creating and Inspecting Threads ===");

        Thread worker = new Thread(() -> {
            try {
                System.out.println("Worker thread executing on: " + Thread.currentThread().getName());
                Thread.sleep(150); // Enters TIMED_WAITING
                System.out.println("Worker thread waking up and finishing.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Background-Worker-1");

        System.out.println("State before start() : " + worker.getState()); // NEW

        worker.start();
        System.out.println("State after start()  : " + worker.getState()); // RUNNABLE

        Thread.sleep(50);
        System.out.println("State during sleep() : " + worker.getState()); // TIMED_WAITING

        worker.join(); // Main thread waits until worker terminates
        System.out.println("State after join()   : " + worker.getState()); // TERMINATED

        System.out.println("\n=== 2. Daemon Threads vs User Threads ===");
        Thread daemon = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ignored) {}
            }
        });
        daemon.setDaemon(true); // JVM will NOT wait for daemon threads to exit
        daemon.start();
        System.out.println("Daemon thread started. (JVM exits freely when user threads complete).");
    }
}
