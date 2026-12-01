import java.util.*;

/**
 * Edit Distance                                         [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : 2-D string DP (Levenshtein): insert / delete / replace
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the minimum number of single-character operations needed to turn
 * word1 into word2. Allowed operations: insert a character, delete a
 * character, replace a character.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : word1 = "horse", word2 = "ros"
 *   Output: 3
 *   Why   : horse -> rorse -> rose -> ros.
 *
 * Example 2
 *   Input : word1 = "intention", word2 = "execution"
 *   Output: 5
 *
 * Example 3
 *   Input : word1 = "", word2 = ""
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= word1.length, word2.length <= 500
 * Lowercase English letters only.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Compare the last characters: if equal, no cost; otherwise one of three operations is used.
 * 2. dp[i][j] = edit distance between the first i characters of word1 and the first j of word2. Base cases: dp[i][0] = i, dp[0][j] = j.
 * 3. Mismatch: 1 + min(dp[i-1][j-1] (replace), dp[i-1][j] (delete), dp[i][j-1] (insert)).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(n) with rolling rows
 *
 * Run: java EditDistance.java
 */
public class EditDistance {

    // ================= YOUR SOLUTION =================
    static int minDistance(String word1, String word2) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minDistance("horse", "ros"), 3);
        check("Example 2", minDistance("intention", "execution"), 5);
        check("Example 3 (both empty)", minDistance("", ""), 0);
        check("Empty to word", minDistance("", "abc"), 3);
        check("Word to empty", minDistance("abc", ""), 3);
        check("Identical", minDistance("abc", "abc"), 0);
        check("Disjoint", minDistance("abc", "xyz"), 3);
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
