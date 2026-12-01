import java.util.*;

/**
 * Sum of Two Integers                                   [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Bit manipulation: XOR is the sum without carry, AND << 1 is the carry
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return a + b WITHOUT using the + or - operators (you may use bitwise
 * operators and loops). Negative numbers must work.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : a = 1, b = 2
 *   Output: 3
 *
 * Example 2
 *   Input : a = 2, b = 3
 *   Output: 5
 *
 * Example 3
 *   Input : a = -1, b = 1
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * -1000 <= a, b <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Add two bits by hand: the sum bit is XOR, the carry bit is AND shifted left by one.
 * 2. Repeat: (a, b) = (a ^ b, (a & b) << 1) until the carry is 0.
 * 3. Java ints are 32-bit two's complement, so the loop terminates for negatives as well.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(1) (at most 32 iterations)    Space: O(1)
 *
 * Run: java SumOfTwoIntegers.java
 */
public class SumOfTwoIntegers {

    // ================= YOUR SOLUTION =================
    static int getSum(int a, int b) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", getSum(1, 2), 3);
        check("Example 2", getSum(2, 3), 5);
        check("Example 3", getSum(-1, 1), 0);
        check("Both negative", getSum(-5, -7), -12);
        check("Zeros", getSum(0, 0), 0);
        check("Mixed signs", getSum(1000, -999), 1);
        check("Carry chain", getSum(127, 1), 128);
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
