import java.util.*;

/**
 * Regular Expression Matching                           [Hard]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : 2-D DP over (i, j) with a '*' rule: zero occurrences or one more
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Implement matching of string s against pattern p, where '.' matches any
 * single character and 'c*' matches zero or more copies of the character c
 * (or of any character when written '.*'). The pattern must cover the
 * ENTIRE string, not just part of it.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "aa", p = "a"
 *   Output: false
 *   Why   : Pattern "a" covers only one character.
 *
 * Example 2
 *   Input : s = "aa", p = "a*"
 *   Output: true
 *   Why   : 'a*' repeats 'a' twice.
 *
 * Example 3
 *   Input : s = "ab", p = ".*"
 *   Output: true
 *   Why   : '.*' matches any sequence.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 20
 * 1 <= p.length <= 20
 * s: lowercase letters only; p: lowercase letters, '.' and '*'.
 * Every '*' is preceded by a valid character.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Without '*' it is a simple char-by-char comparison where '.' matches anything.
 * 2. When p[j+1] is '*' you have two choices: skip the 'x*' pair (zero copies), or consume one matching char of s and stay on the same pair.
 * 3. Memoise on (i, j), or tabulate dp[i][j] from the end of both strings.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(m * n)
 *
 * Run: java RegularExpressionMatching.java
 */
public class RegularExpressionMatching {

    // ================= YOUR SOLUTION =================
    static boolean isMatch(String s, String p) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isMatch("aa", "a"), false);
        check("Example 2", isMatch("aa", "a*"), true);
        check("Example 3", isMatch("ab", ".*"), true);
        check("Star before char", isMatch("aab", "c*a*b"), true);
        check("Needs backtracking", isMatch("mississippi", "mis*is*p*."), false);
        check("Empty string", isMatch("", "a*"), true);
        check("Empty vs dot", isMatch("", "."), false);
        check("Dot star mid", isMatch("abcd", "a.*d"), true);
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
