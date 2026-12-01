import java.util.*;

/**
 * Longest Common Subsequence                            [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : 2-D string DP over prefixes (match: diagonal + 1, else max of neighbours)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given two strings, return the length of their longest common subsequence
 * (characters in the same relative order, not necessarily contiguous).
 * Return 0 if there is none.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : text1 = "abcde", text2 = "ace"
 *   Output: 3
 *   Why   : The LCS is "ace".
 *
 * Example 2
 *   Input : text1 = "abc", text2 = "abc"
 *   Output: 3
 *
 * Example 3
 *   Input : text1 = "abc", text2 = "def"
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= text1.length, text2.length <= 1000
 * Lowercase English letters only.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Recursion on (i, j): if the characters match take both, otherwise drop one of them.
 * 2. Many (i, j) states repeat, so memoise or tabulate dp[i][j] = LCS of the first i and first j characters.
 * 3. Rolling two rows reduces the space to O(min(m, n)).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(m * n), or O(min(m, n)) with rolling rows
 *
 * Run: java LongestCommonSubsequence.java
 */
public class LongestCommonSubsequence {

    // ================= YOUR SOLUTION =================
    static int longestCommonSubsequence(String text1, String text2) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", longestCommonSubsequence("abcde", "ace"), 3);
        check("Example 2", longestCommonSubsequence("abc", "abc"), 3);
        check("Example 3", longestCommonSubsequence("abc", "def"), 0);
        check("Single overlap", longestCommonSubsequence("bl", "yby"), 1);
        check("Interleaved", longestCommonSubsequence("oxcpqrsvwf", "shmtulqrypy"), 2);
        check("Repeats", longestCommonSubsequence("aaaa", "aa"), 2);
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
