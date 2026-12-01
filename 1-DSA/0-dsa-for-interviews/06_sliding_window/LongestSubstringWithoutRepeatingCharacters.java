import java.util.*;

/**
 * Longest Substring Without Repeating Characters        [Medium]
 * Category : Sliding Window
 * Pattern  : Variable-size sliding window with a set / last-seen map
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the length of the longest contiguous substring of s in
 * which no character occurs more than once.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "abcabcbb"
 *   Output: 3
 *   Why   : "abc" has length 3.
 *
 * Example 2
 *   Input : s = "bbbbb"
 *   Output: 1
 *   Why   : "b" has length 1.
 *
 * Example 3
 *   Input : s = "pwwkew"
 *   Output: 3
 *   Why   : "wke" has length 3 ("pwke" is not contiguous).
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= s.length() <= 5 * 10^4
 * s consists of English letters, digits, symbols and spaces
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: check every substring for duplicates, O(n^2) or worse.
 * 2. Grow a window on the right; when a repeat enters, shrink from the left
 *    until it is valid again.
 * 3. Store each character's last index so the left edge can jump directly
 *    past the previous occurrence.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(min(n, alphabet))
 *
 * Run: java LongestSubstringWithoutRepeatingCharacters.java
 */
public class LongestSubstringWithoutRepeatingCharacters {

    // ================= YOUR SOLUTION =================
    static int lengthOfLongestSubstring(String s) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", lengthOfLongestSubstring("abcabcbb"), 3);
        check("Example 2", lengthOfLongestSubstring("bbbbb"), 1);
        check("Example 3", lengthOfLongestSubstring("pwwkew"), 3);
        check("Edge 1", lengthOfLongestSubstring(""), 0);
        check("Edge 2", lengthOfLongestSubstring("abba"), 2);
        check("Edge 3", lengthOfLongestSubstring(" "), 1);
        check("Edge 4", lengthOfLongestSubstring("dvdf"), 3);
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
