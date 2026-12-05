package class04_inheritance_and_polymorphism.s3_this_and_super;

/** Constructor chaining, construction order, super.method(), field hiding and the constructor/override trap. */
public class ThisSuperDemo {

    // ---- this(...) chaining + super(...) ----
    static class Account {
        protected final String owner;
        protected double balance;

        Account() { this("Unknown", 0); }                 // delegates to the master constructor
        Account(String owner) { this(owner, 0); }
        Account(String owner, double balance) {           // master: single place for validation
            if (balance < 0) throw new IllegalArgumentException("negative opening balance");
            this.owner = owner;
            this.balance = balance;
            System.out.println("Account ctor: " + owner);
        }
        String describe() { return owner + " has " + balance; }
    }

    static class SavingsAccount extends Account {
        private final double rate;
        SavingsAccount(String owner, double balance, double rate) {
            super(owner, balance);                        // must be first; otherwise compiler inserts super()
            this.rate = rate;
            System.out.println("SavingsAccount ctor");
        }
        @Override String describe() { return super.describe() + " @ " + rate + "%"; }  // extend, not replace
    }

    // ---- No no-arg parent constructor => child must call super(args) ----
    static class Parent { Parent(int x) { } }
    static class Child extends Parent {
        Child() { super(42); }                            // delete this line => compile error
    }

    // ---- Field hiding vs overriding ----
    static class P { String name = "P-field"; String hello() { return "P-method"; } }
    static class C extends P { String name = "C-field"; @Override String hello() { return "C-method"; } }

    // ---- The trap ----
    static class Report {
        Report() { print(); }                             // BAD: calls an overridable method
        void print() { System.out.println("report"); }
    }
    static class Invoice extends Report {
        private String customer = "ACME";                 // initialised AFTER Report() has run
        @Override void print() { System.out.println("invoice for " + customer); }
    }

    public static void main(String[] args) {
        System.out.println(new SavingsAccount("Asha", 1000, 4).describe());
        // Account ctor: Asha
        // SavingsAccount ctor
        // Asha has 1000.0 @ 4.0%

        new Account();                                    // Account ctor: Unknown
        new Child();

        P p = new C();
        System.out.println(p.name);                       // P-field   (fields: declared type)
        System.out.println(p.hello());                    // C-method  (methods: actual type)

        new Invoice();                                    // invoice for null   <-- the trap
    }
}
