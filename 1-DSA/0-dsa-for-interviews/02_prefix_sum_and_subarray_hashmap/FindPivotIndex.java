import java.util.*;

/**
 * Find Pivot Index                                      [Easy]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Prefix sum vs. total sum
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the leftmost index where the sum of the elements strictly to its
 * left equals the sum of the elements strictly to its right (an empty side
 * sums to 0). Return -1 if no such index exists.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 7, 3, 6, 5, 6]
 *   Output: 3
 *   Why   : Left 1+7+3=11, right 5+6=11.
 *
 * Example 2
 *   Input : nums = [1, 2, 3]
 *   Output: -1
 *   Why   : No index balances.
 *
 * Example 3
 *   Input : nums = [2, 1, -1]
 *   Output: 0
 *   Why   : Index 0: left is empty (0), right is 1 + -1 = 0.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^4
 * -1000 <= nums[i] <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Recomputing the left and right sums for each index is O(n^2).
 * 2. Right sum = total - left - nums[i].
 * 3. Compute the total once, then scan while keeping a running left sum.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java FindPivotIndex.java
 */
public class FindPivotIndex {

    // ================= YOUR SOLUTION =================
    static int pivotIndex(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", pivotIndex(new int[]{1, 7, 3, 6, 5, 6}), 3);
        check("Example 2", pivotIndex(new int[]{1, 2, 3}), -1);
        check("Example 3", pivotIndex(new int[]{2, 1, -1}), 0);
        check("Single element", pivotIndex(new int[]{5}), 0);
        check("Leftmost wins", pivotIndex(new int[]{0, 0, 0}), 0);
        check("Negatives", pivotIndex(new int[]{-1, -1, 0, 1, 1, 0}), 5);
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
