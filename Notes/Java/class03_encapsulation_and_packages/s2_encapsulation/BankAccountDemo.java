package class03_encapsulation_and_packages.s2_encapsulation;

/** Good encapsulation: invariants hold, bad input fails loudly. */
public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-1", "Rahul", 1000);

        account.deposit(500);
        account.withdraw(200);
        System.out.println(account);              // ACC-1 [Rahul] balance=1300.0
        System.out.println(account.getHistory()); // [500.0, -200.0]

        // Invalid operations are rejected with an exception (not silently ignored):
        tryIt(() -> account.deposit(-100));       // Rejected: Deposit must be positive: -100.0
        tryIt(() -> account.withdraw(5000));      // Rejected: Insufficient funds: balance=1300.0, requested=5000.0
        tryIt(() -> account.setAccountHolder(" ")); // Rejected: Account holder name must not be blank
        tryIt(() -> new BankAccount("ACC-2", "Priya", -5)); // Rejected: Opening balance cannot be negative: -5.0

        // The history view is read-only:
        tryIt(() -> account.getHistory().add(1_000_000.0)); // Rejected: null (UnsupportedOperationException)

        // These do not even compile:
        // account.balance = 999999;      // balance has private access
        // account.setBalance(999999);    // no such method - by design

        System.out.println("Final: " + account);  // Final: ACC-1 [Rahul] balance=1300.0
    }

    private static void tryIt(Runnable action) {
        try {
            action.run();
            System.out.println("Accepted");
        } catch (RuntimeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
