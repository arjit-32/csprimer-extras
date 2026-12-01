import java.util.*;

/**
 * Subarray Sum Equals K                                 [Medium]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Prefix sum + HashMap of prefix-sum counts
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums and an integer k, return how many
 * contiguous, non-empty subarrays have a sum equal to k. Values can be
 * negative, so sliding window does not apply.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 1, 1], k = 2
 *   Output: 2
 *   Why   : [1,1] at indices 0-1 and 1-2.
 *
 * Example 2
 *   Input : nums = [1, 2, 3], k = 3
 *   Output: 2
 *   Why   : [1,2] and [3].
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 2 * 10^4
 * -1000 <= nums[i] <= 1000
 * -10^7 <= k <= 10^7
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Checking every (i, j) with a running sum is O(n^2).
 * 2. sum(i..j) = prefix[j] - prefix[i-1]; you need earlier prefixes equal to prefix[j] - k.
 * 3. Keep a HashMap of prefix-sum -> count, seeded with {0: 1}.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java SubarraySumEqualsK.java
 */
public class SubarraySumEqualsK {

    // ================= YOUR SOLUTION =================
    static int subarraySum(int[] nums, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", subarraySum(new int[]{1, 1, 1}, 2), 2);
        check("Example 2", subarraySum(new int[]{1, 2, 3}, 3), 2);
        check("Negatives", subarraySum(new int[]{1, -1, 0}, 0), 3);
        check("Zeros", subarraySum(new int[]{0, 0, 0}, 0), 6);
        check("No match", subarraySum(new int[]{5}, 3), 0);
        check("Mixed", subarraySum(new int[]{3, 4, 7, 2, -3, 1, 4, 2}, 7), 4);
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
