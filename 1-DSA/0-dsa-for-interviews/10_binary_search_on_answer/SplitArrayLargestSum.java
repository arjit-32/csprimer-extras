import java.util.*;

/**
 * Split Array Largest Sum (a.k.a. Book Allocation)      [Hard]
 * Category : Binary Search on Answer
 * Pattern  : Binary search the answer (largest subarray sum) with a greedy split count
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Split an array of non-negative integers into exactly m non-empty
 * CONTIGUOUS subarrays so that the largest subarray sum is as small as
 * possible. Return that minimised largest sum.
 *
 * (Same problem as "Book Allocation": allocate books, in order, to m
 * students so the maximum pages read by one student is minimal.)
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [7, 2, 5, 10, 8], m = 2
 *   Output: 18
 *   Why   : [7,2,5] and [10,8] give sums 14 and 18.
 *
 * Example 2
 *   Input : nums = [1, 2, 3, 4, 5], m = 2
 *   Output: 9
 *   Why   : [1,2,3] and [4,5] give sums 6 and 9.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 1000
 * 0 <= nums[i] <= 10^6
 * 1 <= m <= min(50, nums.length)
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Dynamic programming over (index, parts) works but is heavy. Think about the answer's range instead.
 * 2. The answer lies in [max(nums), sum(nums)]; if limit L is achievable with <= m parts, so is any larger L.
 * 3. Binary search L; greedily extend the current part until adding the next element would exceed L, then start a new part.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log(sum))    Space: O(1)
 *
 * Run: java SplitArrayLargestSum.java
 */
public class SplitArrayLargestSum {

    // ================= YOUR SOLUTION =================
    static int splitArray(int[] nums, int m) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", splitArray(new int[]{7, 2, 5, 10, 8}, 2), 18);
        check("Example 2", splitArray(new int[]{1, 2, 3, 4, 5}, 2), 9);
        check("Each element alone", splitArray(new int[]{1, 4, 4}, 3), 4);
        check("Single element", splitArray(new int[]{10}, 1), 10);
        check("One part", splitArray(new int[]{1, 2, 3, 4, 5}, 1), 15);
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
