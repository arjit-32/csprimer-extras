package class09_lambdas_and_streams_api.s1_functional_interfaces_lambdas;

import java.util.function.*;

/**
 * FunctionalInterfacesDemo — Demonstrates Predicate, Function, Consumer, Supplier,
 * and Method References.
 */
public class FunctionalInterfacesDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Standard Functional Interfaces ===");

        // Predicate: evaluates condition
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("isEven.test(4)  : " + isEven.test(4));
        System.out.println("isEven.test(7)  : " + isEven.test(7));

        // Function: transforms input
        Function<String, Integer> stringLength = String::length; // Method reference
        System.out.println("Length of 'Antigravity': " + stringLength.apply("Antigravity"));

        // Consumer: performs side effect
        Consumer<String> logger = msg -> System.out.println("[AUDIT LOG] " + msg);
        logger.accept("User logged in successfully");

        // Supplier: lazy factory
        Supplier<Double> randomPercent = () -> Math.random() * 100;
        System.out.printf("Random percent: %.2f%%%n", randomPercent.get());

        System.out.println("\n=== 2. Method References (4 Flavors) ===");

        // Static method reference
        Function<Double, Double> squareRoot = Math::sqrt;
        System.out.println("Math::sqrt(49.0): " + squareRoot.apply(49.0));

        // Instance method on arbitrary object
        Function<String, String> upper = String::toUpperCase;
        System.out.println("String::toUpperCase('hello'): " + upper.apply("hello"));

        // Instance method on specific object
        Consumer<String> printer = System.out::println;
        printer.accept("Printed via System.out::println");

        // Constructor reference
        Supplier<StringBuilder> sbSupplier = StringBuilder::new;
        StringBuilder sb = sbSupplier.get();
        sb.append("Built from constructor reference!");
        System.out.println(sb);
    }
}
