package class12_virtual_threads_and_modern_concurrency.s4_exercise;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * HighThroughputOrderGateway — Complete Solution for Class 6 Capstone Exercise.
 *
 * Demonstrates:
 * - Handling thousands of concurrent client requests via Virtual Threads.
 * - Subtask parallelization (fan-out / fan-in) per checkout request.
 * - Zero carrier thread pinning with ReentrantLock for metrics aggregation.
 * - Semaphore rate-limiting to protect third-party backend payment services.
 */
public class HighThroughputOrderGateway {

    // Domain DTOs
    public record CheckoutRequest(String orderId, String customerId, double amount, String zipCode) {}
    public record CheckoutResponse(String orderId, boolean approved, String reason, long latencyMs) {}

    // Simulated Subtask Results
    record InventoryResult(boolean inStock) {}
    record PaymentResult(boolean authorized, String txId) {}
    record ShippingResult(double cost, int estimatedDays) {}

    // Gateway Metrics Collector (Non-pinning ReentrantLock)
    public static class GatewayMetrics {
        private final ReentrantLock lock = new ReentrantLock();
        private int totalProcessed = 0;
        private int totalApproved = 0;
        private double totalRevenue = 0.0;

        public void recordSuccess(double amount) {
            lock.lock();
            try {
                totalProcessed++;
                totalApproved++;
                totalRevenue += amount;
            } finally {
                lock.unlock();
            }
        }

        public void recordFailure() {
            lock.lock();
            try {
                totalProcessed++;
            } finally {
                lock.unlock();
            }
        }

        public void printSummary() {
            lock.lock();
            try {
                System.out.println("\n=== Gateway Performance Metrics ===");
                System.out.printf("  Total Checkouts Processed : %,d%n", totalProcessed);
                System.out.printf("  Total Orders Approved     : %,d%n", totalApproved);
                System.out.printf("  Total Revenue Settled     : $%,.2f%n", totalRevenue);
            } finally {
                lock.unlock();
            }
        }
    }

    // Checkout Service Processor
    public static class CheckoutService {
        private final GatewayMetrics metrics = new GatewayMetrics();
        // Protect external payment processor from exceeding 50 concurrent connections
        private final Semaphore paymentGatewayLimiter = new Semaphore(50);

        public CheckoutResponse processCheckout(CheckoutRequest req) {
            Instant start = Instant.now();

            // Fan out 3 subtasks in parallel using virtual threads
            try (var subtaskExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
                Future<InventoryResult> inventoryFuture = subtaskExecutor.submit(() -> checkInventory(req.orderId()));
                Future<PaymentResult> paymentFuture = subtaskExecutor.submit(() -> validatePayment(req.orderId(), req.amount()));
                Future<ShippingResult> shippingFuture = subtaskExecutor.submit(() -> calculateShipping(req.zipCode()));

                // Await all subtasks (total latency = max(30, 50, 40) = ~50ms instead of 120ms sequential)
                InventoryResult inv = inventoryFuture.get();
                PaymentResult pay = paymentFuture.get();
                ShippingResult ship = shippingFuture.get();

                long elapsedMs = Duration.between(start, Instant.now()).toMillis();

                if (!inv.inStock()) {
                    metrics.recordFailure();
                    return new CheckoutResponse(req.orderId(), false, "Item out of stock", elapsedMs);
                }
                if (!pay.authorized()) {
                    metrics.recordFailure();
                    return new CheckoutResponse(req.orderId(), false, "Payment unauthorized", elapsedMs);
                }

                metrics.recordSuccess(req.amount());
                return new CheckoutResponse(req.orderId(), true, "Approved (Shipping: " + ship.estimatedDays() + " days)", elapsedMs);

            } catch (Exception e) {
                metrics.recordFailure();
                return new CheckoutResponse(req.orderId(), false, "System error: " + e.getMessage(), 0);
            }
        }

        // Subtask 1: Simulated Inventory Check (30ms I/O)
        private InventoryResult checkInventory(String orderId) throws InterruptedException {
            Thread.sleep(Duration.ofMillis(30));
            return new InventoryResult(true);
        }

        // Subtask 2: Simulated Payment Authorization (50ms I/O with Semaphore)
        private PaymentResult validatePayment(String orderId, double amount) throws InterruptedException {
            paymentGatewayLimiter.acquire();
            try {
                Thread.sleep(Duration.ofMillis(50));
                return new PaymentResult(true, "AUTH-" + orderId);
            } finally {
                paymentGatewayLimiter.release();
            }
        }

        // Subtask 3: Simulated Shipping Calculation (40ms I/O)
        private ShippingResult calculateShipping(String zipCode) throws InterruptedException {
            Thread.sleep(Duration.ofMillis(40));
            return new ShippingResult(12.50, 2);
        }

        public GatewayMetrics getMetrics() {
            return metrics;
        }
    }

    public static void main(String[] args) throws Exception {
        int simulatedConcurrentUsers = 2_000;
        System.out.printf("Starting simulation of %,d concurrent user checkouts on Virtual Threads...%n", 
            simulatedConcurrentUsers);

        CheckoutService checkoutService = new CheckoutService();
        List<Future<CheckoutResponse>> futures = new ArrayList<>(simulatedConcurrentUsers);

        Instant globalStart = Instant.now();

        // Gateway handles all incoming requests concurrently with Virtual Threads
        try (var gatewayExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= simulatedConcurrentUsers; i++) {
                final int id = i;
                CheckoutRequest req = new CheckoutRequest(
                    "ORD-" + id,
                    "CUST-" + (1000 + id),
                    149.99,
                    "560100"
                );
                futures.add(gatewayExecutor.submit(() -> checkoutService.processCheckout(req)));
            }
        } // AutoCloseable blocks until all 2,000 top-level checkouts and their 6,000 subtasks finish!

        Instant globalEnd = Instant.now();
        long totalElapsedMs = Duration.between(globalStart, globalEnd).toMillis();

        // Print first 5 sample responses
        System.out.println("\nSample Responses (First 5):");
        for (int i = 0; i < 5; i++) {
            CheckoutResponse resp = futures.get(i).get();
            System.out.printf("  [%s] Status: %s | Latency: %d ms | Details: %s%n", 
                resp.orderId(), resp.approved() ? "APPROVED" : "FAILED", resp.latencyMs(), resp.reason());
        }

        System.out.printf("%n=== Simulation Complete ===%n");
        System.out.printf("Total Execution Time for %,d checkouts (%,d subtasks): %,d ms%n", 
            simulatedConcurrentUsers, simulatedConcurrentUsers * 3, totalElapsedMs);

        checkoutService.getMetrics().printSummary();
    }
}
