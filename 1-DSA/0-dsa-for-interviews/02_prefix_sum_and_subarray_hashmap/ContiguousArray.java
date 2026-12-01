import java.util.*;

/**
 * Contiguous Array                                      [Medium]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Map 0 -> -1, then first-seen index of each prefix sum
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a binary array nums, return the length of the longest contiguous
 * subarray that contains an equal number of 0s and 1s (0 if none).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [0, 1]
 *   Output: 2
 *
 * Example 2
 *   Input : nums = [0, 1, 0]
 *   Output: 2
 *   Why   : [0,1] or [1,0], length 2.
 *
 * Example 3
 *   Input : nums = [0, 1, 1, 1, 1, 1, 0, 0, 0]
 *   Output: 6
 *   Why   : [1,1,1,0,0,0] has length 6.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * nums[i] is 0 or 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Checking every subarray's counts is O(n^2).
 * 2. Treat each 0 as -1. Equal counts means the subarray sum is 0.
 * 3. Subarray sum 0 means two equal prefix sums: store the first index of each prefix sum in a HashMap (seed 0 at index -1).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java ContiguousArray.java
 */
public class ContiguousArray {

    // ================= YOUR SOLUTION =================
    static int findMaxLength(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findMaxLength(new int[]{0, 1}), 2);
        check("Example 2", findMaxLength(new int[]{0, 1, 0}), 2);
        check("Example 3", findMaxLength(new int[]{0, 1, 1, 1, 1, 1, 0, 0, 0}), 6);
        check("All zeros", findMaxLength(new int[]{0, 0, 0}), 0);
        check("Whole array", findMaxLength(new int[]{1, 1, 0, 0}), 4);
        check("Single", findMaxLength(new int[]{1}), 0);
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
