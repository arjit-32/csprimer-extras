import java.util.*;

/**
 * Maximum Product Subarray                              [Medium]
 * Category : Kadane's & Majority Vote
 * Pattern  : Track both running max and running min (Kadane variant)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums, return the largest product of any
 * non-empty contiguous subarray. The result fits in a 32-bit integer.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [2, 3, -2, 4]
 *   Output: 6
 *   Why   : [2, 3] has product 6.
 *
 * Example 2
 *   Input : nums = [-2, 0, -1]
 *   Output: 0
 *   Why   : Subarrays cannot span the zero profitably; the best is 0.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 2 * 10^4
 * -10 <= nums[i] <= 10
 * The product of any subarray fits in a 32-bit integer
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Multiplying out every subarray is O(n^2).
 * 2. A negative number can turn the smallest product into the largest, so a running max alone is not enough.
 * 3. Keep both max and min product ending at the current index; swap them when the number is negative; reset on zero.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MaximumProductSubarray.java
 */
public class MaximumProductSubarray {

    // ================= YOUR SOLUTION =================
    static int maxProduct(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxProduct(new int[]{2, 3, -2, 4}), 6);
        check("Example 2", maxProduct(new int[]{-2, 0, -1}), 0);
        check("Two negatives", maxProduct(new int[]{-2, 3, -4}), 24);
        check("Single negative", maxProduct(new int[]{-3}), -3);
        check("Zero splits", maxProduct(new int[]{0, 2, 0, 3, 4}), 12);
        check("Many negatives", maxProduct(new int[]{-1, -2, -3, 0, 5}), 6);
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
