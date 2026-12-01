import java.util.*;

/**
 * Binary Search                                         [Easy]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Halve a sorted search range each step
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an array of distinct integers sorted in ascending order and a
 * target value, return the index of target, or -1 if it is not present.
 * Your algorithm must run in O(log n).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [-1, 0, 3, 5, 9, 12], target = 9
 *   Output: 4
 *   Why   : nums[4] == 9.
 *
 * Example 2
 *   Input : nums = [-1, 0, 3, 5, 9, 12], target = 2
 *   Output: -1
 *   Why   : 2 is not in the array.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^4
 * -10^4 < nums[i], target < 10^4
 * All values in nums are unique and sorted ascending.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A linear scan works but ignores that the array is sorted.
 * 2. Compare the middle element with target: one half can be discarded.
 * 3. Keep lo/hi bounds; watch the loop condition and use mid = lo + (hi - lo) / 2.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log n)    Space: O(1)
 *
 * Run: java BinarySearch.java
 */
public class BinarySearch {

    // ================= YOUR SOLUTION =================
    static int search(int[] nums, int target) {
        // TODO: write your solution here
        return -2;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", search(new int[]{-1, 0, 3, 5, 9, 12}, 9), 4);
        check("Example 2", search(new int[]{-1, 0, 3, 5, 9, 12}, 2), -1);
        check("Single hit", search(new int[]{5}, 5), 0);
        check("Single miss", search(new int[]{5}, -5), -1);
        check("First element", search(new int[]{1, 3, 5, 7}, 1), 0);
        check("Last element", search(new int[]{1, 3, 5, 7}, 7), 3);
        check("Between values", search(new int[]{1, 3, 5, 7}, 4), -1);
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
