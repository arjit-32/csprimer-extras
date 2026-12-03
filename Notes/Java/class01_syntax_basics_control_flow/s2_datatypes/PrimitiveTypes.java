package class01_syntax_basics_control_flow.s2_datatypes;

import java.math.BigDecimal;

/**
 * PrimitiveTypes — the 8 primitives plus the failure modes you must know.
 */
public class PrimitiveTypes {

    public static void main(String[] args) {

        // --- The eight primitives ---
        byte  smallNum  = 100;
        short mediumNum = 30000;
        int   age       = 25;
        long  bigNum    = 9_999_999_999L;   // L suffix: otherwise the literal is an int
        float  price    = 9.99f;            // f suffix: otherwise the literal is a double
        double precise  = 3.14159;
        char   grade    = 'A';
        boolean isJavaFun = true;
        System.out.println(smallNum + " " + mediumNum + " " + age + " " + bigNum);
        System.out.println(price + " " + precise + " " + grade + " " + isJavaFun);

        // --- Ranges are constants on the wrapper classes ---
        System.out.println("int range: " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);

        // --- Overflow wraps around silently ---
        int max = Integer.MAX_VALUE;
        System.out.println("MAX + 1 = " + (max + 1));            // -2147483648
        try {
            Math.addExact(max, 1);
        } catch (ArithmeticException e) {
            System.out.println("addExact caught: " + e.getMessage()); // integer overflow
        }

        // --- Floating point is approximate ---
        System.out.println("0.1 + 0.2        = " + (0.1 + 0.2));         // 0.30000000000000004
        System.out.println("0.1 + 0.2 == 0.3 = " + (0.1 + 0.2 == 0.3));  // false
        System.out.println("close enough?      " + (Math.abs((0.1 + 0.2) - 0.3) < 1e-9)); // true

        // --- Money: BigDecimal from a String, never from a double ---
        BigDecimal a = new BigDecimal("0.10");
        BigDecimal b = new BigDecimal("0.20");
        System.out.println("BigDecimal 0.10 + 0.20 = " + a.add(b));      // 0.30

        // --- char is a number (UTF-16 code unit) ---
        char c = 'A';
        System.out.println("'A' + 1 = " + (c + 1));          // 66  (char promoted to int)
        System.out.println("(char)('A' + 1) = " + (char) (c + 1)); // B
        System.out.println("emoji length: " + "\uD83D\uDE00".length()); // 2 — one code point, two chars

        // --- Defaults apply to fields, NOT locals (see s3) ---
    }
}
