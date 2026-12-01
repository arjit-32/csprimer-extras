import java.util.*;

/**
 * Two Sum II - Input Array Is Sorted                    [Medium]
 * Category : Two Pointers
 * Pattern  : Two pointers on a sorted array (converge from both ends)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * numbers is sorted in non-decreasing order. Find the two elements
 * that add up to target and return their 1-based positions
 * [index1, index2] with index1 < index2. Exactly one valid pair
 * exists and you may not use the same element twice. Use only
 * constant extra space.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : numbers = [2, 7, 11, 15], target = 9
 *   Output: [1, 2]
 *   Why   : 2 + 7 = 9, positions 1 and 2.
 *
 * Example 2
 *   Input : numbers = [2, 3, 4], target = 6
 *   Output: [1, 3]
 *   Why   : 2 + 4 = 6, positions 1 and 3.
 *
 * Example 3
 *   Input : numbers = [-1, 0], target = -1
 *   Output: [1, 2]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 2 <= numbers.length <= 3 * 10^4
 * -1000 <= numbers[i] <= 1000
 * numbers is sorted in non-decreasing order
 * -1000 <= target <= 1000
 * Exactly one solution exists
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: check every pair in O(n^2), or use a HashMap (O(n) extra
 *    space).
 * 2. The array is sorted: what does the sum tell you about which end to
 *    move?
 * 3. Put one pointer at each end. If the sum is too small move the left one
 *    right; if too big move the right one left.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java TwoSumIIInputArrayIsSorted.java
 */
public class TwoSumIIInputArrayIsSorted {

    // ================= YOUR SOLUTION =================
    static int[] twoSum(int[] numbers, int target) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{1, 2});
        check("Example 2", twoSum(new int[]{2, 3, 4}, 6), new int[]{1, 3});
        check("Example 3", twoSum(new int[]{-1, 0}, -1), new int[]{1, 2});
        check("Edge 1", twoSum(new int[]{1, 2, 3, 4, 4, 9, 56, 90}, 8), new int[]{4, 5});
        check("Edge 2", twoSum(new int[]{-5, -3, 0, 3, 8}, -8), new int[]{1, 2});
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
