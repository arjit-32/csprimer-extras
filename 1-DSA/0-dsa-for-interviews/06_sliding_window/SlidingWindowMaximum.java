import java.util.*;

/**
 * Sliding Window Maximum                                [Hard]
 * Category : Sliding Window
 * Pattern  : Monotonic decreasing deque of indices
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A window of size k slides from the left end of nums to the right
 * end, one position at a time. Return an array holding the maximum
 * value inside the window at each position.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 *   Output: [3, 3, 5, 5, 6, 7]
 *   Why   : Windows: [1,3,-1] -> 3, [3,-1,-3] -> 3, [-1,-3,5] -> 5, ...
 *
 * Example 2
 *   Input : nums = [1], k = 1
 *   Output: [1]
 *
 * Example 3
 *   Input : nums = [9, 11], k = 2
 *   Output: [11]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * -10^4 <= nums[i] <= 10^4
 * 1 <= k <= nums.length
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: scan each window for its max, O(n*k).
 * 2. You only need candidates that could still become a max: smaller
 *    elements to the left of a bigger newcomer are useless.
 * 3. Keep a deque of indices with decreasing values; pop the back while
 *    smaller than the new value, pop the front when it leaves the window.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(k)
 *
 * Run: java SlidingWindowMaximum.java
 */
public class SlidingWindowMaximum {

    // ================= YOUR SOLUTION =================
    static int[] maxSlidingWindow(int[] nums, int k) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3), new int[]{3, 3, 5, 5, 6, 7});
        check("Example 2", maxSlidingWindow(new int[]{1}, 1), new int[]{1});
        check("Example 3", maxSlidingWindow(new int[]{9, 11}, 2), new int[]{11});
        check("Edge 1", maxSlidingWindow(new int[]{4, 3, 2, 1}, 2), new int[]{4, 3, 2});
        check("Edge 2", maxSlidingWindow(new int[]{1, -1}, 1), new int[]{1, -1});
        check("Edge 3", maxSlidingWindow(new int[]{1, 3, 1, 2, 0, 5}, 3), new int[]{3, 3, 2, 5});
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
