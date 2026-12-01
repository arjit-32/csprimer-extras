import java.util.*;

/**
 * Interleaving String                                   [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : 2-D DP on (i, j): prefixes of s1 and s2 forming the prefix of s3
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Decide whether s3 can be formed by interleaving s1 and s2: split each
 * into pieces and alternate pieces from s1 and s2, keeping the order
 * inside each string unchanged.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
 *   Output: true
 *
 * Example 2
 *   Input : s1 = "aabcc", s2 = "dbbca", s3 = "aadbbbaccc"
 *   Output: false
 *
 * Example 3
 *   Input : s1 = "", s2 = "", s3 = ""
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= s1.length, s2.length <= 100
 * 0 <= s3.length <= 200
 * Lowercase English letters only.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. If the lengths do not add up, return false immediately.
 * 2. State (i, j) means s1[0..i) and s2[0..j) were used to build s3[0..i+j). Greedy matching fails when both strings offer the same letter.
 * 3. dp[i][j] is true if (dp[i-1][j] and s1[i-1]==s3[i+j-1]) or (dp[i][j-1] and s2[j-1]==s3[i+j-1]).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(n)
 *
 * Run: java InterleavingString.java
 */
public class InterleavingString {

    // ================= YOUR SOLUTION =================
    static boolean isInterleave(String s1, String s2, String s3) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isInterleave("aabcc", "dbbca", "aadbbcbcac"), true);
        check("Example 2", isInterleave("aabcc", "dbbca", "aadbbbaccc"), false);
        check("Example 3 (empty)", isInterleave("", "", ""), true);
        check("Length mismatch", isInterleave("a", "", "c"), false);
        check("One empty", isInterleave("ab", "", "ab"), true);
        check("Ambiguous letters", isInterleave("aa", "ab", "aaba"), true);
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
