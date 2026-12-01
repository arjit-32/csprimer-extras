import java.util.*;

/**
 * Minimum Window Substring                              [Hard]
 * Category : Sliding Window
 * Pattern  : Expand/contract window with need-vs-have counters
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the shortest substring of s that contains every character
 * of t, counting duplicates (if t has two As, the window needs at
 * least two As). If no such substring exists return the empty
 * string. Tests only use inputs where the shortest window is
 * unique.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "ADOBECODEBANC", t = "ABC"
 *   Output: "BANC"
 *   Why   : "BANC" is the shortest window containing A, B and C.
 *
 * Example 2
 *   Input : s = "a", t = "a"
 *   Output: "a"
 *
 * Example 3
 *   Input : s = "a", t = "aa"
 *   Output: ""
 *   Why   : t needs two a's but s has only one.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length(), t.length() <= 10^5
 * s and t consist of English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: check every substring against t's letter counts, O(n^2)
 *    or more.
 * 2. Slide a window: expand right until it covers t, then shrink left as
 *    far as it stays valid.
 * 3. Keep a need[] count array and a "formed" counter so each validity
 *    check is O(1).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n + m)    Space: O(alphabet)
 *
 * Run: java MinimumWindowSubstring.java
 */
public class MinimumWindowSubstring {

    // ================= YOUR SOLUTION =================
    static String minWindow(String s, String t) {
        // TODO: write your solution here
        return "";
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minWindow("ADOBECODEBANC", "ABC"), "BANC");
        check("Example 2", minWindow("a", "a"), "a");
        check("Example 3", minWindow("a", "aa"), "");
        check("Edge 1", minWindow("aa", "aa"), "aa");
        check("Edge 2", minWindow("ab", "b"), "b");
        check("Edge 3", minWindow("cabwefgewcwaefgcf", "cae"), "cwae");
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
