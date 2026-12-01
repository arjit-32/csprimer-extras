import java.util.*;

/**
 * Find Peak Element                                     [Medium]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Binary search on slope: always walk toward the larger neighbour
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A peak is an element strictly greater than both of its neighbours.
 * Treat the positions before index 0 and after the last index as negative
 * infinity. Return the index of ANY peak. Adjacent elements are never
 * equal. It must run in O(log n).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 3, 1]
 *   Output: 2
 *   Why   : 3 is greater than 2 and 1.
 *
 * Example 2
 *   Input : nums = [1, 2, 1, 3, 5, 6, 4]
 *   Output: 1 or 5
 *   Why   : both index 1 (value 2) and index 5 (value 6) are peaks.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 1000
 * -2^31 <= nums[i] <= 2^31 - 1
 * nums[i] != nums[i + 1]
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A linear scan finds a peak in O(n).
 * 2. If nums[mid] < nums[mid + 1], a peak must exist to the right (the array keeps climbing or eventually falls).
 * 3. Otherwise a peak exists at mid or to the left. Shrink the range accordingly.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log n)    Space: O(1)
 *
 * Run: java FindPeakElement.java
 */
public class FindPeakElement {

    // ================= YOUR SOLUTION =================
    static int findPeakElement(int[] nums) {
        // TODO: write your solution here
        return -1;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        // Several answers are valid, so the tests verify the returned index is a peak.
        int[][] cases = {
            {1, 2, 3, 1}, {1, 2, 1, 3, 5, 6, 4}, {1}, {2, 1}, {1, 2},
            {1, 2, 3, 4, 5}, {5, 4, 3, 2, 1}
        };
        for (int[] nums : cases) {
            int idx = findPeakElement(nums);
            check("Peak in " + Arrays.toString(nums) + " (got " + idx + ")", isPeak(nums, idx), true);
        }
        summary();
    }

    static boolean isPeak(int[] a, int i) {
        if (i < 0 || i >= a.length) return false;
        return (i == 0 || a[i] > a[i - 1]) && (i == a.length - 1 || a[i] > a[i + 1]);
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
