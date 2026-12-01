import java.util.*;

/**
 * Range Sum Query - Immutable                           [Easy]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Prefix sum array (build once, answer in O(1))
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design a class NumArray that is built from an integer array nums and
 * answers many queries sumRange(left, right): the sum of nums[left..right]
 * inclusive. The array never changes between queries.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : NumArray([-2, 0, 3, -5, 2, -1])
 *   Output: sumRange(0, 2) = 1, sumRange(2, 5) = -1, sumRange(0, 5) = -3
 *   Why   : -2 + 0 + 3 = 1;  3 - 5 + 2 - 1 = -1.
 *
 * Example 2
 *   Input : NumArray([7])
 *   Output: sumRange(0, 0) = 7
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^4
 * -10^5 <= nums[i] <= 10^5
 * 0 <= left <= right < nums.length
 * At most 10^4 calls to sumRange
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Looping from left to right on every query is O(n) per query.
 * 2. Precompute something once in the constructor so each query takes O(1).
 * 3. prefix[i] = sum of the first i elements, so sumRange(l, r) = prefix[r + 1] - prefix[l].
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Constructor: O(n)    sumRange: O(1)    Space: O(n)
 *
 * Run: java RangeSumQueryImmutable.java
 */
public class RangeSumQueryImmutable {

    // ================= YOUR SOLUTION =================
    static class NumArray {
        NumArray(int[] nums) {
            // TODO: write your solution here
        }

        int sumRange(int left, int right) {
            // TODO: write your solution here
            return 0;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        NumArray a = new NumArray(new int[]{-2, 0, 3, -5, 2, -1});
        check("sumRange(0, 2)", a.sumRange(0, 2), 1);
        check("sumRange(2, 5)", a.sumRange(2, 5), -1);
        check("sumRange(0, 5)", a.sumRange(0, 5), -3);
        check("sumRange(3, 3)", a.sumRange(3, 3), -5);
        check("sumRange(1, 1)", a.sumRange(1, 1), 0);
        NumArray b = new NumArray(new int[]{7});
        check("Single element", b.sumRange(0, 0), 7);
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
