package class03_encapsulation_and_packages.e_static_and_final;

/**
 * StaticAndFinalDemo — Demonstrates static fields, static methods, static initialization,
 * and final variables, methods, and classes.
 */
public class StaticAndFinalDemo {

    static class Counter {
        // Shared class-level variable
        public static int instanceCount = 0;

        // Instance variable
        private final int id; // Final instance field: must be initialized in constructor

        // Constant: static + final
        public static final String PREFIX = "OBJ-";

        // Static initialization block
        static {
            System.out.println("[Static Block] Counter class loaded into JVM.");
        }

        public Counter() {
            instanceCount++;
            this.id = instanceCount;
        }

        public static void printTotalInstances() {
            // Cannot use 'this' or instance fields here
            System.out.println("Total Counter instances created: " + instanceCount);
        }

        // Final method: subclasses cannot override
        public final void printIdentifier() {
            System.out.println("Identifier: " + PREFIX + id);
        }
    }

    // Final class: cannot be extended
    public static final class SecurityToken {
        private final String token;

        public SecurityToken(String token) {
            this.token = token;
        }

        public String getToken() { return token; }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Static Members & Count Tracking ===");
        Counter.printTotalInstances();

        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        c1.printIdentifier();
        c2.printIdentifier();
        c3.printIdentifier();

        Counter.printTotalInstances();

        System.out.println("\n=== 2. Final Security Token ===");
        SecurityToken tok = new SecurityToken("auth_sec_89410");
        System.out.println("Immutable token: " + tok.getToken());
    }
}
