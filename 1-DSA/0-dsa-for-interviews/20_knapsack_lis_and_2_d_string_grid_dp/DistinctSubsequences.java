import java.util.*;

/**
 * Distinct Subsequences                                 [Hard]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : 2-D DP counting ways: dp[i][j] = ways s[0..i) contains t[0..j) as a subsequence
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given strings s and t, count the number of distinct subsequences of s
 * that equal t. Two subsequences are different if they use different
 * index positions in s.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "rabbbit", t = "rabbit"
 *   Output: 3
 *   Why   : Pick any two of the three 'b' positions.
 *
 * Example 2
 *   Input : s = "babgbag", t = "bag"
 *   Output: 5
 *
 * Example 3
 *   Input : s = "abc", t = ""
 *   Output: 1
 *   Why   : The empty subsequence appears exactly once.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length, t.length <= 1000
 * English letters only.
 * The answer fits in a 32-bit signed integer.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force enumerates all 2^n subsequences of s.
 * 2. At s[i], if s[i] == t[j] you may use it (move both) or skip it (move s only); otherwise you must skip.
 * 3. dp[i][j] = dp[i-1][j] + (s[i-1]==t[j-1] ? dp[i-1][j-1] : 0); dp[i][0] = 1. Iterate j downwards to use a 1-D array.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(n)
 *
 * Run: java DistinctSubsequences.java
 */
public class DistinctSubsequences {

    // ================= YOUR SOLUTION =================
    static int numDistinct(String s, String t) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", numDistinct("rabbbit", "rabbit"), 3);
        check("Example 2", numDistinct("babgbag", "bag"), 5);
        check("Example 3 (empty t)", numDistinct("abc", ""), 1);
        check("No match", numDistinct("a", "b"), 0);
        check("Overlapping", numDistinct("aaa", "aa"), 3);
        check("t longer than s", numDistinct("ab", "abc"), 0);
        check("Repeats", numDistinct("aaaaa", "aa"), 10);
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
