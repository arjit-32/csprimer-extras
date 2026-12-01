import java.util.*;

/**
 * Palindromic Substrings                                [Medium]
 * Category : 1-D & State-Machine DP
 * Pattern  : Expand around each centre and count every successful expansion
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a string s, return how many of its substrings are palindromes.
 * Substrings at different positions count separately even if their text
 * is identical.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "abc"
 *   Output: 3
 *   Why   : "a", "b", "c".
 *
 * Example 2
 *   Input : s = "aaa"
 *   Output: 6
 *   Why   : "a" x3, "aa" x2, "aaa" x1.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 1000
 * s consists of lowercase English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force checks all O(n^2) substrings at O(n) each.
 * 2. Palindromes grow outward from a centre; each valid expansion step is one more palindrome.
 * 3. Try 2n-1 centres (odd and even), or DP with dp[i][j] = s[i]==s[j] && dp[i+1][j-1].
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2)    Space: O(1)
 *
 * Run: java PalindromicSubstrings.java
 */
public class PalindromicSubstrings {

    // ================= YOUR SOLUTION =================
    static int countSubstrings(String s) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", countSubstrings("abc"), 3);
        check("Example 2", countSubstrings("aaa"), 6);
        check("Single char", countSubstrings("a"), 1);
        check("Even palindrome", countSubstrings("abba"), 6);
        check("Mixed", countSubstrings("aabaa"), 9);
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
