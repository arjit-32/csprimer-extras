package class02_jvm_architecture_and_exceptions.s9_exception_handling;

/**
 * FinallyAndResourcesDemo — finally semantics, the return-in-finally trap,
 * try-with-resources ordering, and suppressed exceptions.
 *
 * Expected output:
 *   --- finally runs on every path ---
 *   try -> finally (normal)
 *   try threw -> catch -> finally
 *   --- return-in-finally trap ---
 *   withTrap()    = 2   (the 'return 1' was overwritten)
 *   withoutTrap() = 1
 *   swallowed? bug() returned normally: 99
 *   --- try-with-resources: reverse close order ---
 *   open Connection / open Statement
 *   using resources
 *   close Statement / close Connection
 *   --- suppressed ---
 *   open Statement / close Statement
 *   primary: IllegalStateException: query failed
 *   suppressed: IllegalStateException: close failed (Statement)
 */
public class FinallyAndResourcesDemo {

    @SuppressWarnings("finally")
    static int withTrap() {
        try {
            return 1;
        } finally {
            return 2;                // overrides! Never do this.
        }
    }

    static int withoutTrap() {
        int value = 1;
        try {
            return value;            // value is captured (1) before finally runs
        } finally {
            value = 2;               // cleanup only; does not change the returned value
        }
    }

    @SuppressWarnings("finally")
    static int bug() {
        try {
            throw new IllegalStateException("payment failed");
        } finally {
            return 99;               // the exception is silently discarded!
        }
    }

    static class Res implements AutoCloseable {
        private final String name;
        private final boolean failOnClose;
        Res(String name, boolean failOnClose) {
            this.name = name;
            this.failOnClose = failOnClose;
            System.out.println("open " + name);
        }
        @Override public void close() {
            System.out.println("close " + name);
            if (failOnClose) throw new IllegalStateException("close failed (" + name + ")");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- finally runs on every path ---");
        try {
            System.out.println("try -> finally (normal)");
        } finally {
            // runs
        }
        try {
            throw new RuntimeException("boom");
        } catch (RuntimeException e) {
            System.out.print("try threw -> catch -> ");
        } finally {
            System.out.println("finally");
        }
        // Not run: System.exit(0) inside try, or a JVM crash.

        System.out.println("--- return-in-finally trap ---");
        System.out.println("withTrap()    = " + withTrap());        // 2
        System.out.println("withoutTrap() = " + withoutTrap());     // 1
        System.out.println("swallowed? bug() returned normally: " + bug());   // 99

        System.out.println("--- try-with-resources: reverse close order ---");
        try (Res connection = new Res("Connection", false);
             Res statement = new Res("Statement", false)) {
            System.out.println("using resources");
        }
        // -> open Connection, open Statement, using resources, close Statement, close Connection

        System.out.println("--- suppressed ---");
        try (Res statement = new Res("Statement", true)) {
            throw new IllegalStateException("query failed");       // primary
        } catch (IllegalStateException e) {
            System.out.println("primary: " + e);
            for (Throwable s : e.getSuppressed()) {                // close() failure kept here
                System.out.println("suppressed: " + s);
            }
        }
    }
}
