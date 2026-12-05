package class05_abstraction_interfaces_and_object.s11_wrapper_classes;

import java.util.ArrayList;
import java.util.List;

/**
 * WrapperClassesDemo — Demonstrates autoboxing, unboxing, utility parsing,
 * and the infamous IntegerCache [-128 to 127] trap.
 */
public class WrapperClassesDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Autoboxing & Unboxing in Collections ===");
        List<Integer> numbers = new ArrayList<>();
        // Autoboxing: int primitive 10 converted to Integer.valueOf(10)
        numbers.add(10);
        numbers.add(20);

        // Unboxing: Integer object retrieved and unboxed to primitive int
        int first = numbers.get(0);
        System.out.println("Unboxed first value: " + first);

        System.out.println("\n=== 2. The Integer Cache Trap (-128 to 127) ===");
        Integer num1 = 127;
        Integer num2 = 127;
        System.out.println("num1 = 127, num2 = 127");
        System.out.println("num1 == num2 (cached in [-128, 127]) : " + (num1 == num2)); // TRUE

        Integer num3 = 128;
        Integer num4 = 128;
        System.out.println("\nnum3 = 128, num4 = 128");
        System.out.println("num3 == num4 (exceeds cache boundary) : " + (num3 == num4)); // FALSE!
        System.out.println("num3.equals(num4) (content equality) : " + num3.equals(num4)); // TRUE!

        System.out.println("\n=== 3. Unboxing NullPointerException Pitfall ===");
        Integer nullableCount = null;
        try {
            // Attempting arithmetic unboxes nullableCount -> throws NullPointerException!
            int result = nullableCount + 1;
            System.out.println("Result: " + result);
        } catch (NullPointerException e) {
            System.out.println("CAUGHT EXPECTED NPE: Auto-unboxing a null wrapper throws NullPointerException!");
        }

        System.out.println("\n=== 4. Useful Static Wrapper Utility Methods ===");
        String rawScore = "98";
        int parsedScore = Integer.parseInt(rawScore);
        System.out.println("Integer.parseInt(\"98\") : " + parsedScore);
        System.out.println("Integer.toBinaryString(42): " + Integer.toBinaryString(42));
        System.out.println("Integer.MAX_VALUE          : " + String.format("%,d", Integer.MAX_VALUE));
        System.out.println("Double.isNaN(0.0 / 0.0)    : " + Double.isNaN(0.0 / 0.0));
    }
}
