package class05_abstraction_interfaces_and_object.s12_payment_exercise;

import java.util.Objects;
import java.util.UUID;

/**
 * PaymentGatewayApp — Complete Solution for Class 5 Capstone Exercise.
 */
public class PaymentGatewayApp {

    // Domain Model with equals/hashCode
    public static class PaymentRequest {
        private final String transactionId;
        private final double amount;
        private final String customerId;

        public PaymentRequest(String transactionId, double amount, String customerId) {
            this.transactionId = transactionId;
            this.amount = amount;
            this.customerId = customerId;
        }

        public double getAmount() { return amount; }
        public String getTransactionId() { return transactionId; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof PaymentRequest that)) return false;
            return Double.compare(amount, that.amount) == 0 &&
                    Objects.equals(transactionId, that.transactionId) &&
                    Objects.equals(customerId, that.customerId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(transactionId, amount, customerId);
        }

        @Override
        public String toString() {
            return "PaymentRequest{" + "txId='" + transactionId + '\'' + ", amount=" + amount + '}';
        }
    }

    // Interface with default and static methods
    public interface Auditable {
        void logAudit(String event);

        default void logSuccess(String txId) {
            logAudit("[AUDIT-SUCCESS] Tx: " + txId);
        }

        static String generateTrackingId() {
            return "TRK-" + UUID.randomUUID().toString().substring(0, 8);
        }
    }

    // Sealed Result Hierarchy
    public sealed interface PaymentResponse permits SuccessResponse, FailureResponse, RequiresOtpResponse {}

    public static final class SuccessResponse implements PaymentResponse {
        private final String referenceId;
        public SuccessResponse(String ref) { this.referenceId = ref; }
        public String getReferenceId() { return referenceId; }
    }

    public static final class FailureResponse implements PaymentResponse {
        private final String error;
        public FailureResponse(String err) { this.error = err; }
        public String getError() { return error; }
    }

    public static final class RequiresOtpResponse implements PaymentResponse {
        private final String challengeToken;
        public RequiresOtpResponse(String token) { this.challengeToken = token; }
        public String getChallengeToken() { return challengeToken; }
    }

    // Abstract Class
    public static abstract class AbstractPaymentGateway implements Auditable {
        protected final String gatewayName;

        public AbstractPaymentGateway(String name) {
            this.gatewayName = name;
        }

        @Override
        public void logAudit(String event) {
            System.out.printf("[%s] %s (Tracking: %s)%n", gatewayName, event, Auditable.generateTrackingId());
        }

        // Abstract method
        public abstract PaymentResponse executePayment(PaymentRequest req);
    }

    // Concrete Gateway 1
    public static class StripeGateway extends AbstractPaymentGateway {
        public StripeGateway() { super("STRIPE"); }

        @Override
        public PaymentResponse executePayment(PaymentRequest req) {
            if (req.getAmount() > 10_000) {
                return new RequiresOtpResponse("OTP-REQ-" + req.getTransactionId());
            }
            logSuccess(req.getTransactionId());
            return new SuccessResponse("ch_stripe_" + req.getTransactionId());
        }
    }

    // Concrete Gateway 2
    public static class PayPalGateway extends AbstractPaymentGateway {
        public PayPalGateway() { super("PAYPAL"); }

        @Override
        public PaymentResponse executePayment(PaymentRequest req) {
            if (req.getAmount() <= 0) {
                return new FailureResponse("Amount must be greater than zero");
            }
            logSuccess(req.getTransactionId());
            return new SuccessResponse("pp_pay_" + req.getTransactionId());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Multi-Gateway Framework Demo ===");

        AbstractPaymentGateway stripe = new StripeGateway();
        AbstractPaymentGateway paypal = new PayPalGateway();

        PaymentRequest req1 = new PaymentRequest("TX-1001", 450.00, "CUST-1");
        PaymentRequest req2 = new PaymentRequest("TX-1002", 15000.00, "CUST-2");

        process(stripe, req1);
        process(stripe, req2);
        process(paypal, new PaymentRequest("TX-1003", -10.0, "CUST-3"));
    }

    static void process(AbstractPaymentGateway gateway, PaymentRequest req) {
        PaymentResponse response = gateway.executePayment(req);
        if (response instanceof SuccessResponse s) {
            System.out.println("Payment Success: Ref = " + s.getReferenceId());
        } else if (response instanceof RequiresOtpResponse otp) {
            System.out.println("Action Required: OTP challenge = " + otp.getChallengeToken());
        } else if (response instanceof FailureResponse f) {
            System.out.println("Payment Failed: Error = " + f.getError());
        }
    }
}
