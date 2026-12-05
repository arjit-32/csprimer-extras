package class06_exception_handling.s1_exception_handling;

import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

/**
 * ExceptionBasicsDemo — unchecked vs checked exceptions, catch order, and multi-catch.
 */
public class ExceptionBasicsDemo {

    public static void main(String[] args) {
        // 1. Common unchecked exceptions (usually programming bugs)
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("1. ArithmeticException: " + e.getMessage());
        }

        try {
            String coupon = null;
            System.out.println(coupon.length());
        } catch (NullPointerException e) {
            System.out.println("2. NullPointerException: " + e.getMessage());
        }

        // 2. Catch order: specific exception MUST come before general exception
        try {
            Integer.parseInt("twelve");
        } catch (NumberFormatException e) {          // subclass of IllegalArgumentException
            System.out.println("3. Specific catch (NumberFormatException): " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("3. General RuntimeException");
        }

        // 3. Multi-catch: handle multiple unrelated exceptions the same way
        try {
            validateQuantity(-2);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("4. Multi-catch (" + e.getClass().getSimpleName() + "): " + e.getMessage());
        }

        // 4. Fail fast: reject null inputs immediately at method entry
        try {
            applyCoupon(null);
        } catch (NullPointerException e) {
            System.out.println("5. Fail fast: " + e.getMessage());
        }

        // 5. Checked exception: compiler forces try-catch or 'throws'
        try {
            readSettings("missing-file.txt");
        } catch (IOException e) {
            System.out.println("6. Checked IOException handled by caller: " + e.getMessage());
        }
    }

    static void validateQuantity(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("quantity must be positive: " + qty);
        }
    }

    static void applyCoupon(String code) {
        Objects.requireNonNull(code, "coupon code must not be null");
    }

    static void readSettings(String path) throws IOException {
        try (FileReader reader = new FileReader(path)) {
            System.out.println("Opened " + path + " (" + reader.read() + ")");
        }
    }
}
