import java.util.*;

/**
 * Median of Two Sorted Arrays                           [Hard]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Binary search the partition point on the shorter array
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given two sorted integer arrays, return the median of the combined
 * sorted data (the average of the two middle values when the total count
 * is even). The overall run time should be O(log(min(m, n))).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums1 = [1, 3], nums2 = [2]
 *   Output: 2.0
 *
 * Example 2
 *   Input : nums1 = [1, 2], nums2 = [3, 4]
 *   Output: 2.5
 *   Why   : merged = [1,2,3,4], median = (2 + 3) / 2.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= m, n <= 1000, 1 <= m + n <= 2000
 * -10^6 <= nums1[i], nums2[i] <= 10^6
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Merging both arrays is O(m + n). Can you avoid building the merged array?
 * 2. The median splits the merged data into equal left and right halves; choosing i elements from nums1 fixes j = half - i from nums2.
 * 3. Binary search i on the shorter array until maxLeft1 <= minRight2 and maxLeft2 <= minRight1; use sentinels at the edges.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log(min(m, n)))    Space: O(1)
 *
 * Run: java MedianOfTwoSortedArrays.java
 */
public class MedianOfTwoSortedArrays {

    // ================= YOUR SOLUTION =================
    static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // TODO: write your solution here
        return -1.0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findMedianSortedArrays(new int[]{1, 3}, new int[]{2}), 2.0);
        check("Example 2", findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}), 2.5);
        check("First empty", findMedianSortedArrays(new int[]{}, new int[]{1}), 1.0);
        check("Second empty", findMedianSortedArrays(new int[]{2}, new int[]{}), 2.0);
        check("First empty, even", findMedianSortedArrays(new int[]{}, new int[]{2, 3}), 2.5);
        check("Uneven sizes", findMedianSortedArrays(new int[]{1, 2, 3, 4, 5}, new int[]{6, 7, 8}), 4.5);
        check("All zeros", findMedianSortedArrays(new int[]{0, 0}, new int[]{0, 0}), 0.0);
        check("Negatives", findMedianSortedArrays(new int[]{-5, 3, 6}, new int[]{-2, 4}), 3.0);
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
