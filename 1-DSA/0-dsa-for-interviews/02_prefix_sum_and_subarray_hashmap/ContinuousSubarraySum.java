import java.util.*;

/**
 * Continuous Subarray Sum                               [Medium]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Prefix sum modulo K + first-seen index map
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums and an integer k, return true if some
 * contiguous subarray of length at least 2 has a sum that is a multiple
 * of k (0 counts as a multiple), otherwise false.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [23, 2, 4, 6, 7], k = 6
 *   Output: true
 *   Why   : [2, 4] sums to 6.
 *
 * Example 2
 *   Input : nums = [23, 2, 6, 4, 7], k = 6
 *   Output: true
 *   Why   : [23, 2, 6, 4, 7] sums to 42 = 6 * 7.
 *
 * Example 3
 *   Input : nums = [23, 2, 6, 4, 7], k = 13
 *   Output: false
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * 0 <= nums[i] <= 10^9
 * 1 <= k <= 2^31 - 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Check all subarrays of length >= 2 with a running sum: O(n^2).
 * 2. Equal prefix sums mod k at positions i < j mean the elements between sum to a multiple of k.
 * 3. Store the first index of each remainder (seed remainder 0 at index -1) and require j - i >= 2.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(min(n, k))
 *
 * Run: java ContinuousSubarraySum.java
 */
public class ContinuousSubarraySum {

    // ================= YOUR SOLUTION =================
    static boolean checkSubarraySum(int[] nums, int k) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", checkSubarraySum(new int[]{23, 2, 4, 6, 7}, 6), true);
        check("Example 2", checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 6), true);
        check("Example 3", checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 13), false);
        check("Length 1 is not enough", checkSubarraySum(new int[]{6}, 6), false);
        check("Two zeros", checkSubarraySum(new int[]{0, 0}, 5), true);
        check("Single zero then element", checkSubarraySum(new int[]{0, 1}, 2), false);
        check("Whole array", checkSubarraySum(new int[]{5, 0, 0, 0}, 3), true);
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
