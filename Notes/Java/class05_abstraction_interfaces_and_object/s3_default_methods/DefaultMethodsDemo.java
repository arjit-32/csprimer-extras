package class05_abstraction_interfaces_and_object.s3_default_methods;

/**
 * DefaultMethodsDemo — default methods and resolving conflicts between interfaces.
 */
public class DefaultMethodsDemo {

    interface Vehicle {
        String name();
        default void start() { System.out.println(name() + " starting (default)"); }
    }

    static class Bike implements Vehicle {
        public String name() { return "Bike"; }
    }

    static class Car implements Vehicle {
        public String name() { return "Car"; }
        @Override public void start() { System.out.println(name() + " starting with a key"); }
    }

    // Diamond conflict: two interfaces define the same default method
    interface Camera {
        default void turnOn() { System.out.println("Camera on"); }
    }

    interface Phone {
        default void turnOn() { System.out.println("Phone on"); }
    }

    static class SmartPhone implements Camera, Phone {
        @Override
        public void turnOn() {
            Camera.super.turnOn();   // explicitly pick or combine parent defaults
            Phone.super.turnOn();
        }
    }

    // Resolution Rule 1: Class method beats any interface default
    interface Walker {
        default String move() { return "walking (interface)"; }
    }
    static class Animal {
        public String move() { return "moving (superclass wins)"; }
    }
    static class Dog extends Animal implements Walker {}

    // Resolution Rule 2: More specific sub-interface wins
    interface Greeter {
        default String greet() { return "Hello"; }
    }
    interface FriendlyGreeter extends Greeter {
        @Override default String greet() { return "Hey there!"; }
    }
    static class Person implements Greeter, FriendlyGreeter {}

    public static void main(String[] args) {
        new Bike().start();
        new Car().start();
        new SmartPhone().turnOn();
        System.out.println(new Dog().move());
        System.out.println(new Person().greet());
    }
}
