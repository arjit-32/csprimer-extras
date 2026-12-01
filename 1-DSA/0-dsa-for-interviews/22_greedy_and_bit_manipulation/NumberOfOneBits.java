import java.util.*;

/**
 * Number of 1 Bits                                      [Easy]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Bit counting: n & (n - 1) clears the lowest set bit
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the number of '1' bits in the 32-bit binary representation of an
 * integer (its Hamming weight). The Java int is treated as an UNSIGNED
 * 32-bit value, so negative numbers use their two's complement bits.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 11 (binary 1011)
 *   Output: 3
 *
 * Example 2
 *   Input : n = 128 (binary 10000000)
 *   Output: 1
 *
 * Example 3
 *   Input : n = -3 (binary 11111111111111111111111111111101)
 *   Output: 31
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * The input is a 32-bit pattern (any Java int).
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Check each of the 32 bits with (n >> i) & 1.
 * 2. n & (n - 1) removes the lowest set bit, so loop until n becomes 0.
 * 3. Beware of sign extension: use the unsigned shift >>> if you shift.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(number of set bits) (at most 32)    Space: O(1)
 *
 * Run: java NumberOfOneBits.java
 */
public class NumberOfOneBits {

    // ================= YOUR SOLUTION =================
    static int hammingWeight(int n) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", hammingWeight(11), 3);
        check("Example 2", hammingWeight(128), 1);
        check("Example 3 (negative)", hammingWeight(-3), 31);
        check("Zero", hammingWeight(0), 0);
        check("All ones", hammingWeight(-1), 32);
        check("Min int", hammingWeight(-2147483648), 1);
        check("Max int", hammingWeight(2147483647), 31);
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
