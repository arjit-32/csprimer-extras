package class03_encapsulation_and_packages.s5_static_and_final;

import java.util.ArrayList;
import java.util.List;

/**
 * StaticAndFinalDemo — static (class-level) and final (single-assignment / non-overridable).
 */
public class StaticAndFinalDemo {

    static class Order {
        private static int nextId = 1;                 // shared by all Order instances
        public static final String PREFIX = "ORD-";    // constant

        private final int id;                          // assigned once per instance
        private final List<String> items = new ArrayList<>();

        Order() {
            this.id = nextId++;
        }

        static int ordersCreated() { return nextId - 1; }
        void add(String item)      { items.add(item); }
        String label()             { return PREFIX + id; }
        List<String> items()       { return items; }
    }

    // Utility class: private constructor + static methods only
    static final class Strings {
        private Strings() {}
        static String initials(String fullName) {
            StringBuilder sb = new StringBuilder();
            for (String part : fullName.trim().split("\\s+")) {
                sb.append(Character.toUpperCase(part.charAt(0)));
            }
            return sb.toString();
        }
    }

    static class Account {
        final String audit() { return "audit-v1"; }   // subclasses cannot override
    }

    public static void main(String[] args) {
        System.out.println("=== 1. static counter ===");
        Order a = new Order();
        Order b = new Order();
        System.out.println(a.label() + ", " + b.label());            // ORD-1, ORD-2
        System.out.println("Total created: " + Order.ordersCreated());

        System.out.println("\n=== 2. final reference vs mutable object ===");
        a.add("keyboard");
        a.items().add("mouse");   // allowed: 'items' reference is final, list contents can change
        System.out.println(a.items());
        // a.items = new ArrayList<>();   // compile error: cannot reassign final field

        System.out.println("\n=== 3. utility class & final method ===");
        System.out.println("Initials: " + Strings.initials("  rahul kumar sharma "));
        System.out.println("Audit   : " + new Account().audit());
    }
}
