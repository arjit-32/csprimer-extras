package class02_jvm_architecture_and_exceptions.s6_initialization;

/**
 * InitializationDemo — order of static and instance initialisation, laziness, and failure.
 *
 * Expected output (abridged, in order):
 *   --- 1. Textual order ---
 *   [Ledger] static block 1: entries=10
 *   [Ledger] static block 2: total=25
 *   --- 2. Constant does not trigger init ---
 *   Ledger.CURRENCY = INR
 *   Rates.BASE = USD                 (no "[Rates] static block" line: constants are inlined)
 *   --- 3. new SavingsAccount() ---
 *   [Account] static block
 *   [SavingsAccount] static block
 *   [Account] instance field
 *   [Account] initializer block
 *   [Account] constructor
 *   [SavingsAccount] initializer block, rate=0.04
 *   [SavingsAccount] constructor
 *   --- 4. second new: no static blocks, only instance steps ---
 *   --- 5. Failed static init ---
 *   ExceptionInInitializerError, then NoClassDefFoundError
 */
public class InitializationDemo {

    // ---------------- 1. static fields and blocks run in TEXTUAL order ----------------
    static class Ledger {
        static int entries = 10;                                     // step 1
        static {                                                     // step 2
            System.out.println("[Ledger] static block 1: entries=" + entries);   // 10
            entries = 20;
        }
        static int total = entries + 5;                              // step 3 -> 25
        static {                                                     // step 4
            System.out.println("[Ledger] static block 2: total=" + total);       // 25
        }
        static final String CURRENCY = "INR";                        // compile-time constant
    }

    // Isolated so that merely reading CURRENCY can be shown NOT to initialise the class.
    static class Rates {
        static final String BASE = "USD";    // constant expression -> inlined by javac
        static { System.out.println("[Rates] static block (should NOT print)"); }
    }

    // ---------------- 3. instance initialisation order ----------------
    static class Account {
        static { System.out.println("[Account] static block"); }
        protected String id = describe("[Account] instance field");
        { System.out.println("[Account] initializer block"); }
        Account() { System.out.println("[Account] constructor"); }
    }

    static class SavingsAccount extends Account {
        static { System.out.println("[SavingsAccount] static block"); }
        private double rate = 0.04;
        { System.out.println("[SavingsAccount] initializer block, rate=" + rate); }
        SavingsAccount() {
            super();
            System.out.println("[SavingsAccount] constructor");
        }
    }

    static String describe(String s) {
        System.out.println(s);
        return s;
    }

    // ---------------- 5. a failing static initialiser ----------------
    static class Config {
        static final int TIMEOUT = Integer.parseInt("not-a-number");   // throws at init
    }

    public static void main(String[] args) {
        System.out.println("--- 1. Textual order ---");
        System.out.println("total = " + Ledger.total);      // first active use triggers init -> 25

        System.out.println("\n--- 2. Constant does not trigger init ---");
        System.out.println("Ledger.CURRENCY = " + Ledger.CURRENCY);
        System.out.println("Rates.BASE = " + Rates.BASE);    // no '[Rates] static block' line!

        System.out.println("\n--- 3. new SavingsAccount() ---");
        new SavingsAccount();

        System.out.println("\n--- 4. second new: no static blocks, only instance steps ---");
        new SavingsAccount();

        System.out.println("\n--- 5. Failed static init ---");
        try {
            System.out.println(Config.TIMEOUT);
        } catch (ExceptionInInitializerError e) {
            System.out.println("First use : " + e + "\n  cause   : " + e.getCause());
        }
        try {
            System.out.println(Config.TIMEOUT);
        } catch (NoClassDefFoundError e) {
            System.out.println("Second use: " + e);     // Could not initialize class ...Config
        }
    }
}
