import java.util.*;

/**
 * Longest Increasing Subsequence                        [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : dp[i] over previous smaller elements, or patience sorting with binary search
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the length of the longest strictly increasing subsequence of the
 * array. A subsequence keeps relative order but need not be contiguous.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [10, 9, 2, 5, 3, 7, 101, 18]
 *   Output: 4
 *   Why   : [2, 3, 7, 101] is one such subsequence.
 *
 * Example 2
 *   Input : nums = [0, 1, 0, 3, 2, 3]
 *   Output: 4
 *
 * Example 3
 *   Input : nums = [7, 7, 7, 7]
 *   Output: 1
 *   Why   : Strictly increasing: equal values do not extend a run.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 2500
 * -10^4 <= nums[i] <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Try every subsequence: 2^n. Instead, let dp[i] be the best length ending at i.
 * 2. dp[i] = 1 + max(dp[j]) for j < i with nums[j] < nums[i]  -> O(n^2).
 * 3. Keep an array 'tails' where tails[k] is the smallest tail of an increasing run of length k+1; binary-search it.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(n)   (O(n^2) dp is acceptable)
 *
 * Run: java LongestIncreasingSubsequence.java
 */
public class LongestIncreasingSubsequence {

    // ================= YOUR SOLUTION =================
    static int lengthOfLIS(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}), 4);
        check("Example 2", lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}), 4);
        check("Example 3 (all equal)", lengthOfLIS(new int[]{7, 7, 7, 7}), 1);
        check("Single", lengthOfLIS(new int[]{5}), 1);
        check("Duplicates inside", lengthOfLIS(new int[]{4, 10, 4, 3, 8, 9}), 3);
        check("Descending", lengthOfLIS(new int[]{5, 4, 3, 2, 1}), 1);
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
