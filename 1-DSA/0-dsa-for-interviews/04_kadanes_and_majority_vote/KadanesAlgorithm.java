import java.util.*;

/**
 * Kadane's Algorithm (Maximum Subarray)                 [Medium]
 * Category : Kadane's & Majority Vote
 * Pattern  : Kadane's: best subarray ending here
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums, return the largest sum of any non-empty
 * contiguous subarray.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 *   Output: 6
 *   Why   : [4, -1, 2, 1] sums to 6.
 *
 * Example 2
 *   Input : nums = [1]
 *   Output: 1
 *
 * Example 3
 *   Input : nums = [5, 4, -1, 7, 8]
 *   Output: 23
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * -10^4 <= nums[i] <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Checking every subarray with a running sum is O(n^2).
 * 2. At each index, either extend the best subarray ending at the previous index or start fresh here.
 * 3. cur = max(x, cur + x); answer = max(answer, cur). Initialise carefully for all-negative arrays.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java KadanesAlgorithm.java
 */
public class KadanesAlgorithm {

    // ================= YOUR SOLUTION =================
    static int maxSubArray(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}), 6);
        check("Example 2", maxSubArray(new int[]{1}), 1);
        check("Example 3", maxSubArray(new int[]{5, 4, -1, 7, 8}), 23);
        check("All negative", maxSubArray(new int[]{-3, -1, -2}), -1);
        check("Single negative", maxSubArray(new int[]{-7}), -7);
        check("Zeros and negatives", maxSubArray(new int[]{0, -1, 0}), 0);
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
