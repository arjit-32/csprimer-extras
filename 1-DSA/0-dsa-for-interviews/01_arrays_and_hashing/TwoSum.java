import java.util.*;

/**
 * Two Sum                                               [Easy]
 * Category : Arrays & Hashing
 * Pattern  : HashMap of value -> index (complement lookup)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums and an integer target, return the indices
 * of the two different elements whose values add up to target. Exactly
 * one valid pair exists. The indices may be returned in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [2, 7, 11, 15], target = 9
 *   Output: [0, 1]
 *   Why   : nums[0] + nums[1] == 9.
 *
 * Example 2
 *   Input : nums = [3, 2, 4], target = 6
 *   Output: [1, 2]
 *
 * Example 3
 *   Input : nums = [3, 3], target = 6
 *   Output: [0, 1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 2 <= nums.length <= 10^4
 * -10^9 <= nums[i], target <= 10^9
 * Exactly one valid answer exists; the same element cannot be used twice
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Trying every pair is O(n^2).
 * 2. For each x you need target - x. Can you find out whether it was seen earlier in O(1)?
 * 3. One pass with a HashMap from value to index.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java TwoSum.java
 */
public class TwoSum {

    // ================= YOUR SOLUTION =================
    static int[] twoSum(int[] nums, int target) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", sorted(twoSum(new int[]{2, 7, 11, 15}, 9)), new int[]{0, 1});
        check("Example 2", sorted(twoSum(new int[]{3, 2, 4}, 6)), new int[]{1, 2});
        check("Example 3", sorted(twoSum(new int[]{3, 3}, 6)), new int[]{0, 1});
        check("Negatives", sorted(twoSum(new int[]{-1, -2, -3, -4, -5}, -8)), new int[]{2, 4});
        check("Zero target", sorted(twoSum(new int[]{0, 4, 3, 0}, 0)), new int[]{0, 3});
        check("Pair at the end", sorted(twoSum(new int[]{1, 5, 9, 14, 20}, 34)), new int[]{3, 4});
        summary();
    }

    // answer indices may come back in any order, so sort before comparing
    static int[] sorted(int[] a) {
        int[] c = a.clone();
        Arrays.sort(c);
        return c;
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
