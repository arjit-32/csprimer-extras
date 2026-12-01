import java.util.*;

/**
 * Single Element in a Sorted Array                      [Medium]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Binary search on index parity: pairs shift alignment after the single element
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A sorted array contains integers where every value appears exactly
 * twice, except one value that appears once. Return that single value in
 * O(log n) time and O(1) space.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 1, 2, 3, 3, 4, 4, 8, 8]
 *   Output: 2
 *
 * Example 2
 *   Input : nums = [3, 3, 7, 7, 10, 11, 11]
 *   Output: 10
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5   (length is always odd)
 * 0 <= nums[i] <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. XOR of everything gives the answer in O(n); the sorted order should let you do O(log n).
 * 2. Before the single element, the first copy of each pair sits at an even index; after it, at an odd index.
 * 3. Pick mid, align it to the start of a pair (mid -= mid % 2 or mid ^ 1), compare with its neighbour, and discard a half.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log n)    Space: O(1)
 *
 * Run: java SingleElementInASortedArray.java
 */
public class SingleElementInASortedArray {

    // ================= YOUR SOLUTION =================
    static int singleNonDuplicate(int[] nums) {
        // TODO: write your solution here
        return -1;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", singleNonDuplicate(new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8}), 2);
        check("Example 2", singleNonDuplicate(new int[]{3, 3, 7, 7, 10, 11, 11}), 10);
        check("Single element", singleNonDuplicate(new int[]{1}), 1);
        check("At the end", singleNonDuplicate(new int[]{1, 1, 2}), 2);
        check("At the start", singleNonDuplicate(new int[]{1, 2, 2}), 1);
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
