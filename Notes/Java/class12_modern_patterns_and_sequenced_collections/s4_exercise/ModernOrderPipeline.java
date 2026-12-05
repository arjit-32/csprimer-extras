package class12_modern_patterns_and_sequenced_collections.s4_exercise;

import java.time.LocalDateTime;
import java.util.*;

/**
 * ModernOrderPipeline — Complete Solution for Class 5 Capstone Exercise.
 *
 * Combines:
 * - Sealed interfaces and Records
 * - Pattern matching switch expressions with 'when' guards
 * - Nested record pattern deconstruction
 * - Sequenced Collections for bi-directional audit logging
 */
public class ModernOrderPipeline {

    // 1. Sealed Domain Hierarchy for Payment Methods
    public sealed interface PaymentMethod 
        permits CreditCard, UpiPayment, CryptoWallet {}

    public record CreditCard(String last4, String expiry, double creditLimit) implements PaymentMethod {}
    public record UpiPayment(String vpa, String bankCode) implements PaymentMethod {}
    public record CryptoWallet(String walletAddress, String network) implements PaymentMethod {}

    // Audit Event Record
    public record AuditEvent(String eventId, String orderId, LocalDateTime timestamp, String status) {}

    // 2. Settlement Engine
    public static class PaymentEngine {

        public static String settle(PaymentMethod method, double amount) {
            // Exhaustive switch over sealed interface — no default clause needed
            return switch (method) {
                case CreditCard(var last4, var expiry, var limit) when amount > limit -> 
                    String.format("[DECLINED] Card ending in %s exceeded limit (Limit: %.2f, Attempted: %.2f)", 
                        last4, limit, amount);

                case CreditCard(var last4, var expiry, var limit) -> 
                    String.format("[SUCCESS] Charged %.2f to card ending in %s (Expires: %s)", 
                        amount, last4, expiry);

                case UpiPayment(var vpa, var bank) when !vpa.contains("@") -> 
                    String.format("[DECLINED] Invalid UPI VPA handle '%s'", vpa);

                case UpiPayment(var vpa, var bank) -> 
                    String.format("[SUCCESS] Transferred %.2f via UPI (%s via %s)", 
                        amount, vpa, bank);

                case CryptoWallet(var addr, var net) when !net.equalsIgnoreCase("Mainnet") && !net.equalsIgnoreCase("Polygon") -> 
                    String.format("[DECLINED] Unsupported crypto network: %s", net);

                case CryptoWallet(var addr, var net) -> 
                    String.format("[SUCCESS] Settled %.2f USD-equivalent on %s network to wallet %s", 
                        amount, net, truncate(addr));
            };
        }

        private static String truncate(String text) {
            return text.length() > 10 ? text.substring(0, 6) + "..." + text.substring(text.length() - 4) : text;
        }
    }

    // 3. Sequenced Audit Journal
    public static class AuditJournal {
        private final SequencedCollection<AuditEvent> log = new ArrayList<>();

        public void record(String orderId, String status) {
            String eventId = "EVT-" + UUID.randomUUID().toString().substring(0, 8);
            AuditEvent event = new AuditEvent(eventId, orderId, LocalDateTime.now(), status);
            log.addLast(event);
        }

        public AuditEvent getGenesisEvent() {
            if (log.isEmpty()) throw new NoSuchElementException("Audit log is empty");
            return log.getFirst();
        }

        public AuditEvent getLatestEvent() {
            if (log.isEmpty()) throw new NoSuchElementException("Audit log is empty");
            return log.getLast();
        }

        public void printChronological() {
            System.out.println("--- Chronological Audit Trail ---");
            log.forEach(this::printEvent);
        }

        public void printReverseChronological() {
            System.out.println("--- Reverse Chronological (Most Recent First) ---");
            log.reversed().forEach(this::printEvent);
        }

        private void printEvent(AuditEvent e) {
            System.out.printf("  [%s] Order: %s | Status: %s (%s)%n", 
                e.eventId(), e.orderId(), e.status(), e.timestamp());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Modern Java Order Settlement Pipeline ===");

        PaymentMethod card1 = new CreditCard("4321", "12/28", 5000.0);
        PaymentMethod card2 = new CreditCard("8899", "05/27", 1000.0);
        PaymentMethod upi1  = new UpiPayment("learner@okhdfcbank", "HDFC");
        PaymentMethod upi2  = new UpiPayment("invalid_handle", "SBI");
        PaymentMethod cryp1 = new CryptoWallet("0x71C813233C92464192039234A812894104928123", "Mainnet");
        PaymentMethod cryp2 = new CryptoWallet("0xTEST1234567890", "TestnetRopsten");

        List<Map.Entry<String, PaymentMethod>> orders = List.of(
            Map.entry("ORD-101", card1),
            Map.entry("ORD-102", card2),
            Map.entry("ORD-103", upi1),
            Map.entry("ORD-104", upi2),
            Map.entry("ORD-105", cryp1),
            Map.entry("ORD-106", cryp2)
        );

        AuditJournal journal = new AuditJournal();

        for (var entry : orders) {
            String orderId = entry.getKey();
            PaymentMethod method = entry.getValue();
            double amountToCharge = 2500.00;

            String result = PaymentEngine.settle(method, amountToCharge);
            System.out.println(orderId + " -> " + result);

            journal.record(orderId, result.startsWith("[SUCCESS]") ? "SETTLED" : "REJECTED");
        }

        System.out.println();
        System.out.println("Genesis Event: " + journal.getGenesisEvent());
        System.out.println("Latest Event : " + journal.getLatestEvent());
        System.out.println();

        journal.printChronological();
        System.out.println();
        journal.printReverseChronological();
    }
}
