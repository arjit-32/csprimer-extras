import java.util.*;

/**
 * Count Number of Nice Subarrays                        [Medium]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Map odd to 1 and even to 0, then prefix sum counts (or atMost(k) - atMost(k-1))
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A subarray is nice if it contains exactly k odd numbers. Given an
 * integer array nums and k, return the number of nice contiguous subarrays.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 1, 2, 1, 1], k = 3
 *   Output: 2
 *   Why   : [1,1,2,1] and [1,2,1,1].
 *
 * Example 2
 *   Input : nums = [2, 4, 6], k = 1
 *   Output: 0
 *   Why   : No odd numbers at all.
 *
 * Example 3
 *   Input : nums = [2, 2, 2, 1, 2, 2, 1, 2, 2, 2], k = 2
 *   Output: 16
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 5 * 10^4
 * 1 <= nums[i] <= 10^5
 * 1 <= k <= nums.length
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Counting odd numbers for every subarray is O(n^2).
 * 2. Replace each number by (x % 2); the task becomes Subarray Sum Equals K.
 * 3. Alternative: sliding window, answer = atMost(k) - atMost(k - 1).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java CountNumberOfNiceSubarrays.java
 */
public class CountNumberOfNiceSubarrays {

    // ================= YOUR SOLUTION =================
    static int numberOfSubarrays(int[] nums, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", numberOfSubarrays(new int[]{1, 1, 2, 1, 1}, 3), 2);
        check("Example 2", numberOfSubarrays(new int[]{2, 4, 6}, 1), 0);
        check("Example 3", numberOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2}, 2), 16);
        check("All odd", numberOfSubarrays(new int[]{1, 3, 5}, 2), 2);
        check("Single match", numberOfSubarrays(new int[]{1}, 1), 1);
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
