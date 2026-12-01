import java.util.*;

/**
 * Palindrome Partitioning II                            [Hard]
 * Category : Interval / Partition & Two-Player DP
 * Pattern  : Partition DP with a precomputed palindrome table
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Split a string into pieces so that every piece is a palindrome. Return
 * the minimum number of cuts needed.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "aab"
 *   Output: 1
 *   Why   : Cut once: "aa" | "b".
 *
 * Example 2
 *   Input : s = "a"
 *   Output: 0
 *
 * Example 3
 *   Input : s = "ab"
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 2000
 * Lowercase English letters only.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Try every first piece s[i..j] that is a palindrome and recurse on the rest: exponential.
 * 2. Precompute isPal[i][j] (or expand around centres) so palindrome checks are O(1).
 * 3. cuts[j] = 0 if s[0..j] is a palindrome, else min over i of cuts[i-1] + 1 where s[i..j] is a palindrome.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2)    Space: O(n^2) (O(n) with expand-around-centre)
 *
 * Run: java PalindromePartitioningII.java
 */
public class PalindromePartitioningII {

    // ================= YOUR SOLUTION =================
    static int minCut(String s) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minCut("aab"), 1);
        check("Example 2", minCut("a"), 0);
        check("Example 3", minCut("ab"), 1);
        check("Already palindrome", minCut("racecar"), 0);
        check("All distinct", minCut("abcd"), 3);
        check("Mixed", minCut("abccbc"), 2);
        check("Longer", minCut("ababbbabbaba"), 3);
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
