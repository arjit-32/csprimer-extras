package class06_generics_and_type_erasure.s2_bounded_types_wildcards;

import java.util.ArrayList;
import java.util.List;

/**
 * BoundedTypesWildcardsDemo — Demonstrates upper bounds, lower bounds,
 * invariance, and the PECS (Producer Extends, Consumer Super) principle.
 */
public class BoundedTypesWildcardsDemo {

    // 1. Upper Bounded Type Parameter
    public static <T extends Number> double calculateSum(List<T> numbers) {
        double total = 0.0;
        for (T n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    // 2. PECS: Producer Extends (Reading from list)
    public static double sumOfList(List<? extends Number> list) {
        double s = 0.0;
        for (Number n : list) {
            s += n.doubleValue(); // Safe read: every item is guaranteed to be at least a Number
        }
        // list.add(10); // COMPILE ERROR: Cannot add to <? extends Number>!
        return s;
    }

    // 3. PECS: Consumer Super (Writing into list)
    public static void addIntegers(List<? super Integer> list) {
        // Safe write: list accepts Integer and any of its superclasses (Number, Object)
        for (int i = 1; i <= 3; i++) {
            list.add(i);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Generic Invariance ===");
        List<Integer> intList = List.of(10, 20, 30);
        List<Double> doubleList = List.of(1.5, 2.5, 3.5);

        // List<Number> numList = intList; // COMPILE ERROR: Invariant!

        System.out.println("Int list sum    : " + calculateSum(intList));
        System.out.println("Double list sum : " + calculateSum(doubleList));

        System.out.println("\n=== 2. Producer Extends (? extends Number) ===");
        System.out.println("Sum of integers via wildcard: " + sumOfList(intList));
        System.out.println("Sum of doubles via wildcard : " + sumOfList(doubleList));

        System.out.println("\n=== 3. Consumer Super (? super Integer) ===");
        List<Number> numList = new ArrayList<>();
        addIntegers(numList); // Works on List<Number>
        System.out.println("Numbers list after addIntegers: " + numList);

        List<Object> objList = new ArrayList<>();
        addIntegers(objList); // Works on List<Object>
        System.out.println("Objects list after addIntegers: " + objList);
    }
}
