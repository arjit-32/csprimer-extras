import java.util.*;

/**
 * Kth Largest Element in an Array                       [Medium]
 * Category : Heap / Priority Queue
 * Pattern  : Min-heap of size k, or quickselect
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the k-th largest element of an unsorted integer array.
 * It is the k-th element in sorted (descending) order, so duplicates
 * count separately.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [3, 2, 1, 5, 6, 4], k = 2
 *   Output: 5
 *
 * Example 2
 *   Input : nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4
 *   Output: 4
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= k <= nums.length <= 10^5
 * -10^4 <= nums[i] <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Sorting solves it in O(n log n). Try to beat that.
 * 2. A min-heap holding only the k largest values has the answer at its root.
 * 3. Quickselect (partition like quicksort, recurse into one side) averages O(n).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log k) heap, O(n) average quickselect    Space: O(k)
 *
 * Run: java KthLargestElementInAnArray.java
 */
public class KthLargestElementInAnArray {

    // ================= YOUR SOLUTION =================
    static int findKthLargest(int[] nums, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2), 5);
        check("Example 2", findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), 4);
        check("Single element", findKthLargest(new int[]{1}, 1), 1);
        check("Negatives and duplicates", findKthLargest(new int[]{-1, -1}, 2), -1);
        check("k = n (minimum)", findKthLargest(new int[]{7, 6, 5, 4}, 4), 4);
        check("k = 1 (maximum)", findKthLargest(new int[]{7, 6, 5, 4}, 1), 7);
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
