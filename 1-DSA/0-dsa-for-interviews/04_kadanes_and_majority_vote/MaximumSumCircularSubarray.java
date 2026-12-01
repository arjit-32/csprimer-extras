import java.util.*;

/**
 * Maximum Sum Circular Subarray                         [Medium]
 * Category : Kadane's & Majority Vote
 * Pattern  : Kadane twice: max subarray vs total - min subarray
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * The array nums is circular: the last element is followed by the first.
 * Return the largest sum of a non-empty subarray that may wrap around the
 * end (each element used at most once).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, -2, 3, -2]
 *   Output: 3
 *   Why   : [3] gives 3.
 *
 * Example 2
 *   Input : nums = [5, -3, 5]
 *   Output: 10
 *   Why   : Wrap: [5, 5] gives 10.
 *
 * Example 3
 *   Input : nums = [-3, -2, -3]
 *   Output: -2
 *   Why   : All negative: best single element is -2.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 3 * 10^4
 * -3 * 10^4 <= nums[i] <= 3 * 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Try every start and every length on the doubled array: O(n^2).
 * 2. The best subarray is either a normal one, or a wrapping one = total - (a middle subarray).
 * 3. Answer = max(maxKadane, total - minKadane), but if every element is negative the wrap case would be empty, so return maxKadane.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MaximumSumCircularSubarray.java
 */
public class MaximumSumCircularSubarray {

    // ================= YOUR SOLUTION =================
    static int maxSubarraySumCircular(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxSubarraySumCircular(new int[]{1, -2, 3, -2}), 3);
        check("Example 2", maxSubarraySumCircular(new int[]{5, -3, 5}), 10);
        check("Example 3", maxSubarraySumCircular(new int[]{-3, -2, -3}), -2);
        check("All positive", maxSubarraySumCircular(new int[]{3, 1, 2}), 6);
        check("Wrap with negative middle", maxSubarraySumCircular(new int[]{8, -1, -3, 8, -6, 4}), 16);
        check("Single", maxSubarraySumCircular(new int[]{-5}), -5);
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
