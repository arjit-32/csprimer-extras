import java.util.*;

/**
 * Multiply Strings                                      [Medium]
 * Category : Matrix & Grid Simulation
 * Pattern  : Grade-school multiplication into a digit array
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * num1 and num2 are non-negative integers written as strings.
 * Return their product as a string. You must not use BigInteger or
 * convert the whole strings directly to integers.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : num1 = "2", num2 = "3"
 *   Output: "6"
 *
 * Example 2
 *   Input : num1 = "123", num2 = "456"
 *   Output: "56088"
 *   Why   : 123 * 456 = 56088.
 *
 * Example 3
 *   Input : num1 = "0", num2 = "12345"
 *   Output: "0"
 *   Why   : Anything times 0 is "0".
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= num1.length, num2.length <= 200
 * num1 and num2 contain only digits 0-9
 * No leading zeros, except the number 0 itself
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Simulate long multiplication, adding partial products row by row.
 * 2. The product of lengths m and n has at most m + n digits: use an int[m
 *    + n] result.
 * 3. digit i of num1 times digit j of num2 contributes to positions i + j
 *    and i + j + 1; carry as you go and strip leading zeros.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(m + n)
 *
 * Run: java MultiplyStrings.java
 */
public class MultiplyStrings {

    // ================= YOUR SOLUTION =================
    static String multiply(String num1, String num2) {
        // TODO: write your solution here
        return "";
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", multiply("2", "3"), "6");
        check("Example 2", multiply("123", "456"), "56088");
        check("Example 3", multiply("0", "12345"), "0");
        check("Edge 1", multiply("999", "999"), "998001");
        check("Edge 2", multiply("9133", "0"), "0");
        check("Edge 3", multiply("123456789", "987654321"), "121932631112635269");
        check("Edge 4", multiply("99", "9"), "891");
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
