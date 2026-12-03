package class03_encapsulation_and_packages.e_static_and_final;

import java.util.ArrayList;
import java.util.List;

/** static (class-level state/behaviour) and final (single assignment / no override / no subclass). */
public class StaticAndFinalDemo {

    // ---------- 1. static field: ONE copy shared by all instances ----------
    static class Order {
        private static int nextId = 1;                 // class-level state; lives with the class
        public static final String PREFIX = "ORD-";    // constant: static + final + UPPER_SNAKE

        static {                                       // runs once, when the class is initialised
            System.out.println("[static block] Order class initialised");
        }

        private final int id;                          // blank final: assigned exactly once in the constructor
        private final List<String> items = new ArrayList<>();

        Order() {
            this.id = nextId++;                        // NOT thread-safe: two threads can read the same nextId.
        }                                              // (use AtomicInteger - class09)

        static int ordersCreated() { return nextId - 1; }   // static: no 'this', no instance fields

        void add(String item) { items.add(item); }          // final REFERENCE, mutable OBJECT
        String label() { return PREFIX + id; }
        List<String> items() { return items; }
    }

    // ---------- 2. static methods are hidden, not overridden ----------
    static class Notifier {
        static String channel() { return "generic"; }
        String describe()       { return "Notifier via " + channel(); }
    }
    static class EmailNotifier extends Notifier {
        static String channel() { return "email"; }        // HIDES Notifier.channel(); no polymorphism
    }

    // ---------- 3. utility class + static factory ----------
    static final class Strings {
        private Strings() { }                              // nobody should instantiate a bag of helpers
        static String initials(String fullName) {
            StringBuilder sb = new StringBuilder();
            for (String part : fullName.trim().split("\\s+")) sb.append(Character.toUpperCase(part.charAt(0)));
            return sb.toString();
        }
    }

    static final class Temperature {                       // static factory: named, validated creation
        private final double celsius;
        private Temperature(double celsius) { this.celsius = celsius; }
        static Temperature ofCelsius(double c)    { return new Temperature(c); }
        static Temperature ofFahrenheit(double f) { return new Temperature((f - 32) * 5 / 9); }
        double celsius() { return celsius; }
    }

    // ---------- 4. final: method and class ----------
    static class Account {
        final String audit() { return "audit-v1"; }        // subclasses cannot override
    }
    static final class SecurityToken {                     // cannot be subclassed (like String)
        private final String value;
        SecurityToken(String value) { this.value = value; }
        String value() { return value; }
    }

    // ---------- 5. compile-time constant inlining ----------
    static final int MAX_RETRIES = 3;                      // constant expression: inlined into callers' bytecode
    static final int TIMEOUT_MS = Integer.parseInt("500"); // NOT a constant expression: read at runtime

    public static void main(String[] args) {
        System.out.println("=== 1. static counter ===");
        System.out.println("Before: " + Order.ordersCreated());   // (static block prints first) Before: 0
        Order a = new Order();
        Order b = new Order();
        System.out.println(a.label() + ", " + b.label());          // ORD-1, ORD-2
        System.out.println("Created: " + Order.ordersCreated());   // Created: 2

        System.out.println("\n=== 2. final reference vs immutable object ===");
        a.add("keyboard");
        a.items().add("mouse");                        // allowed: 'items' is final but the list is mutable
        System.out.println(a.items());                 // [keyboard, mouse]
        // a.items = new ArrayList<>();                // would not compile: cannot reassign a final field

        System.out.println("\n=== 3. static hiding ===");
        Notifier n = new EmailNotifier();
        System.out.println(n.describe());              // Notifier via generic   (describe() is in Notifier -> its channel())
        System.out.println(EmailNotifier.channel());   // email

        System.out.println("\n=== 4. utility + factory ===");
        System.out.println(Strings.initials("  rahul kumar sharma ")); // RKS
        System.out.printf("%.1f%n", Temperature.ofFahrenheit(212).celsius()); // 100.0

        System.out.println("\n=== 5. final locals / parameters ===");
        final int limit;                               // blank final local: assign once on any path
        if (args.length > 0) limit = 10; else limit = 5;
        System.out.println("limit = " + limit);        // limit = 5
        // limit = 6;                                  // compile error

        System.out.println(new Account().audit() + " " + new SecurityToken("t-89410").value()); // audit-v1 t-89410
        System.out.println(MAX_RETRIES + " " + TIMEOUT_MS);                                      // 3 500
    }
}
