import java.util.*;

/**
 * Search in Rotated Sorted Array                        [Medium]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Binary search: decide which half is sorted, then test the target against it
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A sorted array of distinct integers has been rotated at an unknown
 * pivot. Given the rotated array and a target, return the index of target
 * or -1 when it is absent. It must run in O(log n).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [4, 5, 6, 7, 0, 1, 2], target = 0
 *   Output: 4
 *
 * Example 2
 *   Input : nums = [4, 5, 6, 7, 0, 1, 2], target = 3
 *   Output: -1
 *
 * Example 3
 *   Input : nums = [1], target = 0
 *   Output: -1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 5000
 * -10^4 <= nums[i], target <= 10^4
 * All values are unique.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Find the pivot first, then binary search the proper side: works but takes two passes.
 * 2. At any mid, at least one of [lo..mid] or [mid..hi] is sorted.
 * 3. Identify the sorted half, check whether target lies inside its range, and narrow to that half or the other one.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log n)    Space: O(1)
 *
 * Run: java SearchInRotatedSortedArray.java
 */
public class SearchInRotatedSortedArray {

    // ================= YOUR SOLUTION =================
    static int search(int[] nums, int target) {
        // TODO: write your solution here
        return -2;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        int[] a = {4, 5, 6, 7, 0, 1, 2};
        check("Example 1", search(a, 0), 4);
        check("Example 2", search(a, 3), -1);
        check("Example 3", search(new int[]{1}, 0), -1);
        check("Single hit", search(new int[]{1}, 1), 0);
        check("Two elements", search(new int[]{3, 1}, 1), 1);
        check("Target in left part", search(a, 6), 2);
        check("Rotated 3 values, first", search(new int[]{5, 1, 3}, 5), 0);
        check("Rotated 3 values, last", search(new int[]{5, 1, 3}, 3), 2);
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
