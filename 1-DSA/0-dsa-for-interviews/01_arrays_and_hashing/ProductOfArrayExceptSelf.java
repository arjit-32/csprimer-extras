import java.util.*;

/**
 * Product of Array Except Self                          [Medium]
 * Category : Arrays & Hashing
 * Pattern  : Prefix and suffix products (no division)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums, return an array answer where answer[i] is
 * the product of every element of nums except nums[i]. Do not use the
 * division operator. All prefix/suffix products fit in a 32-bit integer.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 3, 4]
 *   Output: [24, 12, 8, 6]
 *
 * Example 2
 *   Input : nums = [-1, 1, 0, -3, 3]
 *   Output: [0, 0, 9, 0, 0]
 *   Why   : The single zero kills every product except its own.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 2 <= nums.length <= 10^5
 * -30 <= nums[i] <= 30
 * Every prefix or suffix product fits in a 32-bit integer
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Multiplying everything except index i for each i is O(n^2).
 * 2. answer[i] = (product of everything left of i) * (product of everything right of i).
 * 3. Build left products in the output array, then sweep right to left with a running suffix product.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1) extra (output array not counted)
 *
 * Run: java ProductOfArrayExceptSelf.java
 */
public class ProductOfArrayExceptSelf {

    // ================= YOUR SOLUTION =================
    static int[] productExceptSelf(int[] nums) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", productExceptSelf(new int[]{1, 2, 3, 4}), new int[]{24, 12, 8, 6});
        check("Example 2", productExceptSelf(new int[]{-1, 1, 0, -3, 3}), new int[]{0, 0, 9, 0, 0});
        check("Two elements", productExceptSelf(new int[]{5, 6}), new int[]{6, 5});
        check("Two zeros", productExceptSelf(new int[]{0, 0, 3}), new int[]{0, 0, 0});
        check("Negatives", productExceptSelf(new int[]{-2, -3, 4}), new int[]{-12, -8, 6});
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
