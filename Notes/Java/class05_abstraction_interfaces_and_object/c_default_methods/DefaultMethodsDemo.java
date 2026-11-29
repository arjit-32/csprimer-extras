package class05_abstraction_interfaces_and_object.c_default_methods;

public class DefaultMethodsDemo {

    // ==================== 1. WHY DEFAULT METHODS EXIST ====================
    // Before Java 8, adding a method to an interface broke EVERY implementing class.
    // A default method lets an interface evolve without breaking existing code.
    // (That is how List.sort(), Iterable.forEach(), Collection.stream() were added.)

    interface Vehicle {
        String name();                      // abstract — must implement

        default void start() {              // default — inherited for free
            System.out.println(name() + " starting with a generic engine");
        }
    }

    static class Bike implements Vehicle {
        public String name() { return "Bike"; }
        // start() inherited as-is
    }

    static class Car implements Vehicle {
        public String name() { return "Car"; }

        @Override
        public void start() {               // may override a default
            System.out.println(name() + " starting with a key");
        }
    }

    // ==================== 2. THE DIAMOND PROBLEM ====================
    // Two interfaces give the SAME default method to one class. Which one wins?
    // Java refuses to guess: the class MUST resolve it explicitly (compile error otherwise).

    interface Camera {
        default void turnOn() { System.out.println("Camera on"); }
    }

    interface Phone {
        default void turnOn() { System.out.println("Phone on"); }
    }

    static class SmartPhone implements Camera, Phone {
        // Without this override: "inherits unrelated defaults for turnOn() from types Camera and Phone"
        @Override
        public void turnOn() {
            Camera.super.turnOn();          // InterfaceName.super.method() picks a parent's version
            Phone.super.turnOn();           // call one, both, or neither
            System.out.println("SmartPhone ready");
        }
    }

    // ==================== 3. RESOLUTION RULES (in order) ====================

    // Rule 1: CLASS WINS — a method from a class (or superclass) beats any interface default.
    interface Walker {
        default String move() { return "walking (interface default)"; }
    }

    static class Animal {
        public String move() { return "moving (superclass method)"; }
    }

    static class Dog extends Animal implements Walker { }   // Animal.move() wins

    // Rule 2: MOST SPECIFIC INTERFACE WINS — a sub-interface's override beats its parent's.
    interface Greeter {
        default String greet() { return "Hello"; }
    }

    interface FriendlyGreeter extends Greeter {
        @Override
        default String greet() { return "Hey there!"; }
    }

    static class Person implements Greeter, FriendlyGreeter { }  // FriendlyGreeter wins, no conflict

    // Rule 3: Still ambiguous? The class must override (as in SmartPhone above).
    //         It can also re-declare the method abstract to force subclasses to decide:
    interface Printer {
        default void print() { System.out.println("Printer.print"); }
    }

    interface Scanner {
        default void print() { System.out.println("Scanner.print"); }
    }

    static abstract class Machine implements Printer, Scanner {
        @Override
        public abstract void print();       // forces concrete subclasses to implement
    }

    static class Copier extends Machine {
        @Override
        public void print() {
            // Printer.super.print() is NOT allowed here — Copier doesn't directly implement Printer
            System.out.println("Copier.print (own implementation)");
        }
    }

    // ==================== 4. STATIC METHODS ARE NOT INHERITED ====================
    // Unlike defaults, static interface methods never conflict — call them on the interface.

    interface Validator {
        static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {

        System.out.println("=== 1. Default methods: inherit or override ===");
        new Bike().start();
        new Car().start();

        System.out.println("\n=== 2. Diamond problem: resolved with X.super.method() ===");
        new SmartPhone().turnOn();

        System.out.println("\n=== 3a. Class wins over interface ===");
        System.out.println(new Dog().move());

        System.out.println("\n=== 3b. Most specific interface wins ===");
        System.out.println(new Person().greet());

        System.out.println("\n=== 3c. Re-declared abstract forces subclass to choose ===");
        new Copier().print();

        System.out.println("\n=== 4. Static interface method ===");
        System.out.println("isBlank(\"  \") = " + Validator.isBlank("  "));
    }
}
