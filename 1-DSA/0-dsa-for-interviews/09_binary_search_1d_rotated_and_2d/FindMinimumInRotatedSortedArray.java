import java.util.*;

/**
 * Find Minimum in Rotated Sorted Array                  [Medium]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Binary search on the pivot: compare mid with the right end
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A sorted array of distinct integers was rotated some number of times
 * (for example [0,1,2,4,5,6,7] becomes [4,5,6,7,0,1,2]). Return the
 * smallest element. It must run in O(log n).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [3, 4, 5, 1, 2]
 *   Output: 1
 *
 * Example 2
 *   Input : nums = [4, 5, 6, 7, 0, 1, 2]
 *   Output: 0
 *
 * Example 3
 *   Input : nums = [11, 13, 15, 17]
 *   Output: 11
 *   Why   : rotated n times, i.e. unchanged.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == nums.length, 1 <= n <= 5000
 * -5000 <= nums[i] <= 5000
 * All values are unique.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Scanning for the minimum is O(n); the sorted structure should give O(log n).
 * 2. The minimum is the only element whose predecessor is larger (the pivot).
 * 3. Compare nums[mid] with nums[hi]: if bigger, the pivot is to the right, otherwise it is at mid or to the left.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log n)    Space: O(1)
 *
 * Run: java FindMinimumInRotatedSortedArray.java
 */
public class FindMinimumInRotatedSortedArray {

    // ================= YOUR SOLUTION =================
    static int findMin(int[] nums) {
        // TODO: write your solution here
        return Integer.MIN_VALUE;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findMin(new int[]{3, 4, 5, 1, 2}), 1);
        check("Example 2", findMin(new int[]{4, 5, 6, 7, 0, 1, 2}), 0);
        check("Example 3 (not rotated)", findMin(new int[]{11, 13, 15, 17}), 11);
        check("Single element", findMin(new int[]{1}), 1);
        check("Two elements", findMin(new int[]{2, 1}), 1);
        check("Pivot at index 1", findMin(new int[]{5, 1, 2, 3, 4}), 1);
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
