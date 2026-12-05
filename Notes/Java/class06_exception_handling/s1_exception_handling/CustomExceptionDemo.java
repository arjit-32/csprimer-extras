package class06_exception_handling.s1_exception_handling;

import java.io.IOException;

/**
 * CustomExceptionDemo — creating a custom checked exception, fail-fast validation,
 * and preserving the root cause when wrapping exceptions.
 */
public class CustomExceptionDemo {

    // Checked exception: represents a recoverable business failure
    static class InsufficientBalanceException extends Exception {
        private final double shortfall;

        InsufficientBalanceException(String accountId, double shortfall) {
            super("Account " + accountId + " is short by " + shortfall);
            this.shortfall = shortfall;
        }

        double getShortfall() {
            return shortfall;
        }
    }

    // Domain exception used to wrap lower-level failures while keeping the cause
    static class AppStartupException extends RuntimeException {
        AppStartupException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class Account {
        private final String id;
        private double balance;

        Account(String id, double balance) {
            this.id = id;
            this.balance = balance;
        }

        void withdraw(double amount) throws InsufficientBalanceException {
            if (amount <= 0) {
                // Unchecked: caller passed invalid input (bug)
                throw new IllegalArgumentException("Amount must be positive: " + amount);
            }
            if (amount > balance) {
                // Checked: caller can recover (e.g., ask user to deposit more)
                throw new InsufficientBalanceException(id, amount - balance);
            }
            balance -= amount;
        }

        double getBalance() {
            return balance;
        }
    }

    static void loadConfig() {
        try {
            throw new IOException("config.json not found");
        } catch (IOException e) {
            // Wrap low-level exception AND pass 'e' so the root cause is not lost
            throw new AppStartupException("Failed to initialize application", e);
        }
    }

    public static void main(String[] args) {
        Account account = new Account("ACC-1", 1000);

        // 1. Normal withdrawal + custom checked exception
        try {
            account.withdraw(300);
            System.out.println("Withdrew 300.0, balance = " + account.getBalance());
            account.withdraw(1200);
        } catch (InsufficientBalanceException e) {
            System.out.println("Declined: " + e.getMessage() + " (shortfall=" + e.getShortfall() + ")");
        }

        // 2. Invalid input triggers unchecked IllegalArgumentException
        try {
            account.withdraw(-50);
        } catch (InsufficientBalanceException e) {
            System.out.println("Not reached");
        } catch (IllegalArgumentException e) {
            System.out.println("Bug caught early: " + e.getMessage());
        }

        // 3. Exception chaining preserves the original cause
        try {
            loadConfig();
        } catch (AppStartupException e) {
            System.out.println("Wrapped error: " + e.getMessage());
            System.out.println("Root cause   : " + e.getCause());
        }
    }
}
