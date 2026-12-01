import java.util.*;

/**
 * Find the Duplicate Number                             [Medium]
 * Category : Linked List
 * Pattern  : Treat the array as a linked list: Floyd's cycle detection
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * An array nums has n + 1 integers, each in the range [1, n], and exactly
 * one value that occurs two or more times. Return that repeated value
 * WITHOUT modifying the array and using only O(1) extra space.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 3, 4, 2, 2]
 *   Output: 2
 *
 * Example 2
 *   Input : nums = [3, 1, 3, 4, 2]
 *   Output: 3
 *
 * Example 3
 *   Input : nums = [3, 3, 3, 3, 3]
 *   Output: 3
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= n <= 10^5, nums.length == n + 1
 * 1 <= nums[i] <= n
 * Only one value is repeated (possibly many times).
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A set or sorting is easy but breaks the O(1) space / no-modification rule.
 * 2. Think of i -> nums[i] as a next pointer: since values are in [1, n], index 0 is never pointed to, and the duplicate creates a cycle.
 * 3. Run Floyd's algorithm: find the meeting point, then restart one pointer from the start; they meet at the cycle entrance, the duplicate.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java FindTheDuplicateNumber.java
 */
public class FindTheDuplicateNumber {

    // ================= YOUR SOLUTION =================
    static int findDuplicate(int[] nums) {
        // TODO: write your solution here
        return -1;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findDuplicate(new int[]{1, 3, 4, 2, 2}), 2);
        check("Example 2", findDuplicate(new int[]{3, 1, 3, 4, 2}), 3);
        check("Example 3", findDuplicate(new int[]{3, 3, 3, 3, 3}), 3);
        check("Smallest case", findDuplicate(new int[]{1, 1}), 1);
        check("Repeated three times", findDuplicate(new int[]{1, 4, 4, 2, 4}), 4);
        check("n = 2", findDuplicate(new int[]{2, 2, 2}), 2);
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
