import java.util.*;

/**
 * Longest Repeating Character Replacement               [Medium]
 * Category : Sliding Window
 * Pattern  : Window valid while (length - max frequency) <= k
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You may change at most k characters of s to any uppercase
 * letter. Return the length of the longest substring that can be
 * made of one repeated letter using at most k changes.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "ABAB", k = 2
 *   Output: 4
 *   Why   : Replace two characters to get "AAAA" or "BBBB".
 *
 * Example 2
 *   Input : s = "AABABBA", k = 1
 *   Output: 4
 *   Why   : Replace one B in "AABA" to get "AAAA" (length 4).
 *
 * Example 3
 *   Input : s = "AAAA", k = 0
 *   Output: 4
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length() <= 10^5
 * s consists of uppercase English letters
 * 0 <= k <= s.length()
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: for each substring count the most common letter; changes
 *    needed = length - that count.
 * 2. A window is valid if length - maxFreq <= k. Expand right always;
 *    shrink left when invalid.
 * 3. Keep a 26-slot count array; maxFreq never needs to decrease for the
 *    answer to stay correct.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java LongestRepeatingCharacterReplacement.java
 */
public class LongestRepeatingCharacterReplacement {

    // ================= YOUR SOLUTION =================
    static int characterReplacement(String s, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", characterReplacement("ABAB", 2), 4);
        check("Example 2", characterReplacement("AABABBA", 1), 4);
        check("Example 3", characterReplacement("AAAA", 0), 4);
        check("Edge 1", characterReplacement("ABCDE", 1), 2);
        check("Edge 2", characterReplacement("ABBB", 2), 4);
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
