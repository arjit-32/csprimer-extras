import java.util.*;

/**
 * Partition Equal Subset Sum                            [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : 0/1 knapsack: can a subset reach exactly sum/2?
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an array of positive integers, decide whether it can be split into
 * two subsets whose sums are equal.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 5, 11, 5]
 *   Output: true
 *   Why   : [1, 5, 5] and [11].
 *
 * Example 2
 *   Input : nums = [1, 2, 3, 5]
 *   Output: false
 *
 * Example 3
 *   Input : nums = [1, 1]
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 200
 * 1 <= nums[i] <= 100
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. If the total is odd the answer is immediately false.
 * 2. Otherwise the question becomes: is there a subset with sum total/2?
 * 3. 0/1 knapsack feasibility; a boolean 1-D dp iterated downwards (or a bitset) works.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * sum)    Space: O(sum)
 *
 * Run: java PartitionEqualSubsetSum.java
 */
public class PartitionEqualSubsetSum {

    // ================= YOUR SOLUTION =================
    static boolean canPartition(int[] nums) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", canPartition(new int[]{1, 5, 11, 5}), true);
        check("Example 2", canPartition(new int[]{1, 2, 3, 5}), false);
        check("Example 3", canPartition(new int[]{1, 1}), true);
        check("Single element", canPartition(new int[]{100}), false);
        check("Even sum, no split", canPartition(new int[]{2, 2, 3, 5}), false);
        check("Many equal", canPartition(new int[]{3, 3, 3, 3, 3, 3}), true);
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
