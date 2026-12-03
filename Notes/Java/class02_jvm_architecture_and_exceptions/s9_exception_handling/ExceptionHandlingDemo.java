package class02_jvm_architecture_and_exceptions.s9_exception_handling;

import java.util.Objects;

/**
 * ExceptionHandlingDemo — common unchecked exceptions and how to handle (or better, avoid) them.
 *
 * Expected output:
 *   1. ArithmeticException: / by zero
 *   2. NPE: Cannot invoke "String.length()" because "couponCode" is null
 *   3. AIOOBE: Index 5 out of bounds for length 3
 *   4. NumberFormatException: For input string: "twelve"
 *   5. Multi-catch: IllegalArgumentException — quantity must be positive: -2
 *   6. Fail fast: coupon must not be null
 *   7. Control flow done right: 12 is a number? true / twelve? false
 */
public class ExceptionHandlingDemo {

    public static void main(String[] args) {
        // 1. ArithmeticException — integer divide by zero (bug in the caller's logic)
        try {
            int items = 5, people = 0;
            System.out.println(items / people);
        } catch (ArithmeticException e) {
            System.out.println("1. ArithmeticException: " + e.getMessage());     // / by zero
        }

        // 2. NullPointerException — helpful NPE messages since Java 14 tell you WHICH variable
        try {
            String couponCode = null;
            couponCode.length();
        } catch (NullPointerException e) {
            System.out.println("2. NPE: " + e.getMessage());
        }

        // 3. ArrayIndexOutOfBoundsException
        try {
            int[] scores = {80, 90, 70};
            int x = scores[5];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("3. AIOOBE: " + e.getMessage());
        }

        // 4. NumberFormatException — catch order: most specific first, general last
        try {
            Integer.parseInt("twelve");
        } catch (NumberFormatException e) {            // subclass of IllegalArgumentException
            System.out.println("4. NumberFormatException: " + e.getMessage());
        } catch (RuntimeException e) {                 // reversing these two would not compile
            System.out.println("4. other runtime problem");
        }

        // 5. Multi-catch — for DIFFERENT, unrelated handling-identical types
        try {
            placeOrder(-2);
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("5. Multi-catch: " + e.getClass().getSimpleName() + " — " + e.getMessage());
        }

        // 6. Fail fast — reject bad input at the boundary with a clear message
        try {
            applyCoupon(null);
        } catch (NullPointerException e) {
            System.out.println("6. Fail fast: " + e.getMessage());
        }

        // 7. Don't use exceptions for control flow when a cheap check exists
        System.out.println("7. Control flow done right: 12 is a number? " + isNumber("12")
                + " / twelve? " + isNumber("twelve"));
    }

    static void placeOrder(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive: " + quantity);
        }
    }

    static void applyCoupon(String code) {
        Objects.requireNonNull(code, "coupon must not be null");   // throws NPE with our message
    }

    static boolean isNumber(String s) {
        if (s == null || s.isEmpty()) return false;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }
}
