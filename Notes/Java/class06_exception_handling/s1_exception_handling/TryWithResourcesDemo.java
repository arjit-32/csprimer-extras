package class06_exception_handling.s1_exception_handling;

/**
 * TryWithResourcesDemo — finally cleanup vs automatic closing with try-with-resources.
 */
public class TryWithResourcesDemo {

    static class MockResource implements AutoCloseable {
        private final String name;

        MockResource(String name) {
            this.name = name;
            System.out.println("Opened: " + name);
        }

        void use() {
            System.out.println("Using: " + name);
        }

        @Override
        public void close() {
            System.out.println("Closed: " + name);
        }
    }

    public static void main(String[] args) {
        // 1. try / catch / finally: finally runs whether an exception occurs or not
        System.out.println("--- 1. try / catch / finally ---");
        try {
            System.out.println("Doing work...");
            throw new IllegalStateException("Something went wrong");
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes for cleanup");
        }

        // 2. try-with-resources: closes resources automatically in REVERSE order
        System.out.println("\n--- 2. try-with-resources (normal) ---");
        try (MockResource db = new MockResource("Database");
             MockResource stmt = new MockResource("Statement")) {
            db.use();
            stmt.use();
        }
        // Output: Closed Statement, then Closed Database

        // 3. Even if an exception is thrown inside, resources still close safely
        System.out.println("\n--- 3. try-with-resources (with exception) ---");
        try (MockResource file = new MockResource("FileReader")) {
            file.use();
            throw new RuntimeException("Read error");
        } catch (RuntimeException e) {
            System.out.println("Caught after auto-close: " + e.getMessage());
        }
    }
}
