import java.util.*;

/**
 * Subarray Sums Divisible by K                          [Medium]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Prefix sum modulo K + counting equal remainders
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums and an integer k, return the number of
 * non-empty contiguous subarrays whose sum is divisible by k.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [4, 5, 0, -2, -3, 1], k = 5
 *   Output: 7
 *   Why   : There are 7 such subarrays.
 *
 * Example 2
 *   Input : nums = [5], k = 9
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 3 * 10^4
 * -10^4 <= nums[i] <= 10^4
 * 2 <= k <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Testing every subarray's sum is O(n^2).
 * 2. A subarray sum is divisible by k when its two bounding prefix sums have the same remainder mod k.
 * 3. Count remainders in an array or map (seed remainder 0 with count 1) and beware negative remainders in Java.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(k)
 *
 * Run: java SubarraySumsDivisibleByK.java
 */
public class SubarraySumsDivisibleByK {

    // ================= YOUR SOLUTION =================
    static int subarraysDivByK(int[] nums, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1}, 5), 7);
        check("Example 2", subarraysDivByK(new int[]{5}, 9), 0);
        check("All multiples", subarraysDivByK(new int[]{5, 10, 15}, 5), 6);
        check("Negative values", subarraysDivByK(new int[]{-1, 2, 9}, 2), 2);
        check("Zeros", subarraysDivByK(new int[]{0, 0}, 3), 3);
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
