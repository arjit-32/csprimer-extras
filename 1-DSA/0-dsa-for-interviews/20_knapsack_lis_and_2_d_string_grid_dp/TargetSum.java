import java.util.*;

/**
 * Target Sum                                            [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : Subset-sum counting (reduce +/- assignment to a subset sum)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Put either '+' or '-' in front of every number in the array and combine
 * them into an expression. Count how many sign assignments evaluate
 * exactly to the target.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 1, 1, 1, 1], target = 3
 *   Output: 5
 *   Why   : Choose which one of the five 1s gets the minus sign.
 *
 * Example 2
 *   Input : nums = [1], target = 1
 *   Output: 1
 *
 * Example 3
 *   Input : nums = [0, 0, 0], target = 0
 *   Output: 8
 *   Why   : Zeros can take either sign: 2^3 assignments.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 20
 * 0 <= nums[i] <= 1000
 * 0 <= sum(nums) <= 1000
 * -1000 <= target <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force tries 2^n sign patterns. Can overlapping states be cached (index, running sum)?
 * 2. If P is the set with '+' and N the set with '-': sum(P) - sum(N) = target and sum(P) + sum(N) = total, so sum(P) = (total + target) / 2.
 * 3. Count subsets with a given sum (0/1 knapsack counting). Watch the cases where (total + target) is odd or negative.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * sum)    Space: O(sum)
 *
 * Run: java TargetSum.java
 */
public class TargetSum {

    // ================= YOUR SOLUTION =================
    static int findTargetSumWays(int[] nums, int target) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3), 5);
        check("Example 2", findTargetSumWays(new int[]{1}, 1), 1);
        check("All zeros", findTargetSumWays(new int[]{0, 0, 0}, 0), 8);
        check("Unreachable target", findTargetSumWays(new int[]{1}, 2), 0);
        check("Out of range", findTargetSumWays(new int[]{100}, -200), 0);
        check("Zeros plus one", findTargetSumWays(new int[]{0, 0, 1}, 1), 4);
        check("Mixed", findTargetSumWays(new int[]{1, 2, 3, 4, 5}, 3), 3);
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
