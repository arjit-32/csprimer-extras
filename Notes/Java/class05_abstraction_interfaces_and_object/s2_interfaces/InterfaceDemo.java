package class05_abstraction_interfaces_and_object.s2_interfaces;

/**
 * InterfaceDemo — contracts, multiple interface implementation, default/static methods, and constants.
 */
public class InterfaceDemo {

    interface Flyable {
        void fly();
    }

    interface Swimmable {
        void swim();
    }

    // A class can implement multiple interfaces
    static class Duck implements Flyable, Swimmable {
        private final String name;

        Duck(String name) {
            this.name = name;
        }

        @Override
        public void fly()  { System.out.println(name + " is flying!"); }

        @Override
        public void swim() { System.out.println(name + " is swimming!"); }
    }

    interface Logger {
        String APP_NAME = "MyApp";          // implicitly public static final

        void log(String message);           // abstract

        default void logInfo(String msg) {  // inherited for free (Java 8+)
            System.out.println("[INFO] " + msg);
        }

        static void logError(String msg) {  // called on Logger itself
            System.out.println("[ERROR] " + msg);
        }
    }

    static class ConsoleLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println("[LOG] " + message);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Multiple Interfaces ===");
        Duck duck = new Duck("Donald");
        duck.fly();
        duck.swim();

        System.out.println("\n=== Default & Static Methods ===");
        ConsoleLogger logger = new ConsoleLogger();
        logger.log("App started: " + Logger.APP_NAME);
        logger.logInfo("User logged in");
        Logger.logError("Something went wrong");
    }
}
