import java.util.*;

/**
 * Next Greater Element II                               [Medium]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Monotonic stack over a circular array (iterate twice)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a circular integer array (after the last element comes the first
 * again), return for every element the first strictly greater value you
 * meet when moving forward around the circle, or -1 if there is none.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 1]
 *   Output: [2, -1, 2]
 *   Why   : the last 1 wraps around and finds 2.
 *
 * Example 2
 *   Input : nums = [1, 2, 3, 4, 3]
 *   Output: [2, 3, 4, -1, 4]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^4
 * -10^9 <= nums[i] <= 10^9
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force walks up to n steps around the circle per element: O(n^2).
 * 2. A stack of indices still waiting for a greater value works on a straight array.
 * 3. Simulate the circle by looping i from 0 to 2n - 1 and using i % n; only push indices during the first pass.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java NextGreaterElementII.java
 */
public class NextGreaterElementII {

    // ================= YOUR SOLUTION =================
    static int[] nextGreaterElements(int[] nums) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", nextGreaterElements(new int[]{1, 2, 1}), new int[]{2, -1, 2});
        check("Example 2", nextGreaterElements(new int[]{1, 2, 3, 4, 3}), new int[]{2, 3, 4, -1, 4});
        check("Single element", nextGreaterElements(new int[]{5}), new int[]{-1});
        check("Decreasing", nextGreaterElements(new int[]{5, 4, 3, 2, 1}), new int[]{-1, 5, 5, 5, 5});
        check("All equal", nextGreaterElements(new int[]{2, 2, 2}), new int[]{-1, -1, -1});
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
