package class03_encapsulation_and_packages.s2_encapsulation;

/**
 * Three designs for the same account, from worst to best.
 * The point: private + getter + setter is NOT automatically encapsulation.
 */
public class BadVsFakeEncapsulationDemo {

    // 1) NO encapsulation: anyone can put the object into an invalid state.
    static class PublicFieldAccount {
        public double balance;
    }

    // 2) FAKE encapsulation: private field, but the setter is just a public field in disguise.
    //    Callers still decide the balance; the class enforces nothing and has no behaviour.
    static class GetterSetterAccount {
        private double balance;
        public double getBalance() { return balance; }
        public void setBalance(double balance) { this.balance = balance; }
    }

    // 3) REAL encapsulation: see BankAccount. Callers say WHAT they want (deposit/withdraw),
    //    the class decides HOW and protects its rules ("Tell, don't ask").

    public static void main(String[] args) {
        PublicFieldAccount a = new PublicFieldAccount();
        a.balance = -1_000_000;                      // nothing stops this
        System.out.println("Public field:     " + a.balance);   // Public field:     -1000000.0

        GetterSetterAccount b = new GetterSetterAccount();
        b.setBalance(-1_000_000);                    // same bug, with extra typing
        // Worse: a read-modify-write done by the CALLER means the rule lives in every caller:
        b.setBalance(b.getBalance() - 50);           // withdraw logic duplicated, no overdraft check
        System.out.println("Getter/setter:    " + b.getBalance()); // Getter/setter:    -1000050.0

        BankAccount c = new BankAccount("ACC-3", "Asha", 100);
        try {
            c.withdraw(1_000_000);
        } catch (IllegalStateException e) {
            System.out.println("Real encapsulation: " + e.getMessage());
            // Real encapsulation: Insufficient funds: balance=100.0, requested=1000000.0
        }
    }
}
