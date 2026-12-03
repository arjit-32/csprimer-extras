package class02_jvm_architecture_and_exceptions.s9_exception_handling;

/**
 * BankingExceptionDemo — a custom CHECKED exception that carries data the caller can act on,
 * with fail-fast validation for caller bugs (unchecked).
 *
 * Expected output:
 *   Withdrew 300.0, balance now 700.0
 *   Declined: Account ACC-1 is short by 500.0 (shortfall=500.0)
 *   Bug caught early: amount must be positive: -50.0
 */
public class BankingExceptionDemo {

    static class InsufficientBalanceException extends Exception {
        private final double shortfall;

        InsufficientBalanceException(String accountId, double shortfall) {
            super("Account " + accountId + " is short by " + shortfall);
            this.shortfall = shortfall;
        }

        double getShortfall() { return shortfall; }
    }

    static class Account {
        private final String id;
        private double balance;

        Account(String id, double balance) {
            this.id = id;
            this.balance = balance;
        }

        // Checked: an overdraw is an EXPECTED business outcome the caller must handle.
        void withdraw(double amount) throws InsufficientBalanceException {
            // Unchecked: a non-positive amount is a CALLER BUG -> fail fast.
            if (amount <= 0) {
                throw new IllegalArgumentException("amount must be positive: " + amount);
            }
            if (amount > balance) {
                throw new InsufficientBalanceException(id, amount - balance);
            }
            balance -= amount;
        }

        double getBalance() { return balance; }
    }

    public static void main(String[] args) {
        Account account = new Account("ACC-1", 1000);

        try {
            account.withdraw(300);
            System.out.println("Withdrew 300.0, balance now " + account.getBalance());
            account.withdraw(1200);     // 700 available -> short by 500
        } catch (InsufficientBalanceException e) {
            System.out.println("Declined: " + e.getMessage() + " (shortfall=" + e.getShortfall() + ")");
        }

        try {
            account.withdraw(-50);
        } catch (InsufficientBalanceException e) {
            System.out.println("not reached");
        } catch (IllegalArgumentException e) {
            System.out.println("Bug caught early: " + e.getMessage());
        }
    }
}
