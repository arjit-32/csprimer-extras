import java.util.*;

/**
 * Counting Bits                                         [Easy]
 * Category : Greedy & Bit Manipulation
 * Pattern  : DP on bits: bits[i] = bits[i >> 1] + (i & 1)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * For every i from 0 to n inclusive, compute the number of 1 bits in the
 * binary form of i. Return the results as an array of length n + 1.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 2
 *   Output: [0, 1, 1]
 *   Why   : 0 -> 0, 1 -> 1, 10 -> 1.
 *
 * Example 2
 *   Input : n = 5
 *   Output: [0, 1, 1, 2, 1, 2]
 *
 * Example 3
 *   Input : n = 0
 *   Output: [0]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= n <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Counting bits of each number separately costs O(n log n). Can earlier answers be reused?
 * 2. i and i >> 1 differ only in the last bit.
 * 3. bits[i] = bits[i >> 1] + (i & 1), or bits[i] = bits[i & (i - 1)] + 1.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n) for the output
 *
 * Run: java CountingBits.java
 */
public class CountingBits {

    // ================= YOUR SOLUTION =================
    static int[] countBits(int n) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", countBits(2), new int[]{0, 1, 1});
        check("Example 2", countBits(5), new int[]{0, 1, 1, 2, 1, 2});
        check("Example 3 (zero)", countBits(0), new int[]{0});
        check("One", countBits(1), new int[]{0, 1});
        check("Power of two", countBits(8), new int[]{0, 1, 1, 2, 1, 2, 2, 3, 1});
        check("Sixteen", countBits(16), new int[]{0, 1, 1, 2, 1, 2, 2, 3, 1, 2, 2, 3, 2, 3, 3, 4, 1});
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
