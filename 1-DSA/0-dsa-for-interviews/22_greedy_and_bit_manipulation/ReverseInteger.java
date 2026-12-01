import java.util.*;

/**
 * Reverse Integer                                       [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Digit extraction with % and / plus overflow guard
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Reverse the decimal digits of a signed 32-bit integer, keeping its sign.
 * If the reversed value does not fit in a 32-bit signed integer, return 0.
 * Do not use a 64-bit type to hold the result.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : x = 123
 *   Output: 321
 *
 * Example 2
 *   Input : x = -123
 *   Output: -321
 *
 * Example 3
 *   Input : x = 120
 *   Output: 21
 *   Why   : Leading zeros disappear.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * -2^31 <= x <= 2^31 - 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Peel digits with x % 10 and x / 10 (Java keeps the sign, so negatives work too).
 * 2. Build rev = rev * 10 + digit.
 * 3. Before multiplying, check rev against Integer.MAX_VALUE / 10 and Integer.MIN_VALUE / 10 (and the last digit) to detect overflow.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log10 |x|)    Space: O(1)
 *
 * Run: java ReverseInteger.java
 */
public class ReverseInteger {

    // ================= YOUR SOLUTION =================
    static int reverse(int x) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", reverse(123), 321);
        check("Example 2", reverse(-123), -321);
        check("Example 3", reverse(120), 21);
        check("Zero", reverse(0), 0);
        check("Overflow positive", reverse(1534236469), 0);
        check("Min int overflows", reverse(-2147483648), 0);
        check("Fits exactly", reverse(1463847412), 2147483641);
        check("Overflow negative", reverse(-1563847412), 0);
        summary();
    }

    // ---- tiny test helper (no libraries needed) ----
    static int passed = 0, failed = 0;

    static void check(String name, Object actual, Object expected) {
        boolean ok = Objects.deepEquals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name
                + (ok ? "" : "  expected=" + show(expected) + "  actual=" + show(actual)));
    }

    static String show(Object o) {
        return o instanceof Object[] ? Arrays.deepToString((Object[]) o)
                : o instanceof int[] ? Arrays.toString((int[]) o)
                : o instanceof long[] ? Arrays.toString((long[]) o)
                : o instanceof char[] ? Arrays.toString((char[]) o)
                : o instanceof boolean[] ? Arrays.toString((boolean[]) o)
                : String.valueOf(o);
    }

    static void summary() {
        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }
}
