import java.util.*;

/**
 * Longest Palindromic Substring                         [Medium]
 * Category : 1-D & State-Machine DP
 * Pattern  : Expand around each centre (or interval DP)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a string s, return its longest palindromic substring (a
 * contiguous piece that reads the same forwards and backwards). If
 * several have the maximum length, any one of them is accepted.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "babad"
 *   Output: "bab" (or "aba")
 *
 * Example 2
 *   Input : s = "cbbd"
 *   Output: "bb"
 *
 * Example 3
 *   Input : s = "a"
 *   Output: "a"
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 1000
 * s consists of digits and English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force checks every substring: O(n^3).
 * 2. Every palindrome mirrors around a centre: a character (odd length) or a gap between two characters (even length).
 * 3. Expand outwards from each of the 2n-1 centres while the ends match, tracking the best range.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2)    Space: O(1)
 *
 * Run: java LongestPalindromicSubstring.java
 */
public class LongestPalindromicSubstring {

    // ================= YOUR SOLUTION =================
    static String longestPalindrome(String s) {
        // TODO: write your solution here
        return "";
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        // Ties are allowed, so verify: substring of s, palindrome, and the expected length.
        check("Example 1", isBest("babad", longestPalindrome("babad"), 3), true);
        check("Example 2", isBest("cbbd", longestPalindrome("cbbd"), 2), true);
        check("Example 3", isBest("a", longestPalindrome("a"), 1), true);
        check("No repeats", isBest("abcd", longestPalindrome("abcd"), 1), true);
        check("Whole string", isBest("aaaa", longestPalindrome("aaaa"), 4), true);
        check("Long inside", isBest("forgeeksskeegfor", longestPalindrome("forgeeksskeegfor"), 10), true);
        summary();
    }

    // ---- helper: is r a palindromic substring of s with the expected maximum length? ----
    static boolean isBest(String s, String r, int expectedLen) {
        if (r == null || r.length() != expectedLen || !s.contains(r)) return false;
        return new StringBuilder(r).reverse().toString().equals(r);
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
