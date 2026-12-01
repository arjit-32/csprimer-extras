import java.util.*;

/**
 * Contains Duplicate                                    [Easy]
 * Category : Arrays & Hashing
 * Pattern  : HashSet for O(1) membership checks
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums, return true if any value appears at
 * least twice in the array, and false if every element is distinct.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 3, 1]
 *   Output: true
 *   Why   : 1 appears twice.
 *
 * Example 2
 *   Input : nums = [1, 2, 3, 4]
 *   Output: false
 *
 * Example 3
 *   Input : nums = [1, 1, 1, 3, 3, 4, 3, 2, 4, 2]
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * -10^9 <= nums[i] <= 10^9
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force compares every pair: O(n^2). Can you do better?
 * 2. What data structure answers "have I seen this before?" in O(1)?
 * 3. Sorting first makes duplicates adjacent: O(n log n), O(1) extra space.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java ContainsDuplicate.java
 */
public class ContainsDuplicate {

    // ================= YOUR SOLUTION =================
    static boolean containsDuplicate(int[] nums) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", containsDuplicate(new int[]{1, 2, 3, 1}), true);
        check("Example 2", containsDuplicate(new int[]{1, 2, 3, 4}), false);
        check("Example 3", containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}), true);
        check("Single element", containsDuplicate(new int[]{7}), false);
        check("Negatives", containsDuplicate(new int[]{-1, -2, -1}), true);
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
