import java.util.*;

/**
 * Decode Ways                                           [Medium]
 * Category : 1-D & State-Machine DP
 * Pattern  : 1-D DP over prefixes: one-digit and two-digit decodes
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A message of digits is decoded using the mapping 'A'=1, 'B'=2, ...,
 * 'Z'=26. Given a digit string s, return the number of different ways to
 * decode it. Codes with a leading zero (like "06") are not valid, and "0"
 * alone cannot be decoded. Return 0 if there is no valid decoding.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "12"
 *   Output: 2
 *   Why   : "AB" (1,2) or "L" (12).
 *
 * Example 2
 *   Input : s = "226"
 *   Output: 3
 *   Why   : "BZ", "VF", "BBF".
 *
 * Example 3
 *   Input : s = "06"
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 100
 * s contains only digits and may have leading zeros
 * The answer fits in a 32-bit integer
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. At each position the next code is either one digit (1-9) or two digits (10-26).
 * 2. ways(i) = (s[i-1] != '0' ? ways(i-1) : 0) + (s[i-2..i] in 10..26 ? ways(i-2) : 0).
 * 3. Bottom-up DP with two rolling values; handle zeros carefully.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java DecodeWays.java
 */
public class DecodeWays {

    // ================= YOUR SOLUTION =================
    static int numDecodings(String s) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", numDecodings("12"), 2);
        check("Example 2", numDecodings("226"), 3);
        check("Example 3", numDecodings("06"), 0);
        check("Lone zero", numDecodings("0"), 0);
        check("Ten", numDecodings("10"), 1);
        check("Twenty-seven", numDecodings("27"), 1);
        check("Zero in the middle", numDecodings("2101"), 1);
        check("Mixed", numDecodings("11106"), 2);
        check("Double zero", numDecodings("100"), 0);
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
