import java.util.*;

/**
 * Container With Most Water                             [Medium]
 * Category : Two Pointers
 * Pattern  : Two pointers from the ends; move the shorter wall
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * height[i] is the height of a vertical line drawn at x = i. Pick
 * two lines that, together with the x-axis, form a container
 * holding the most water, and return that maximum area. The
 * container cannot be tilted.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
 *   Output: 49
 *   Why   : Lines at x=1 (8) and x=8 (7): min(8,7) * 7 = 49.
 *
 * Example 2
 *   Input : height = [1, 1]
 *   Output: 1
 *
 * Example 3
 *   Input : height = [4, 3, 2, 1, 4]
 *   Output: 16
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == height.length
 * 2 <= n <= 10^5
 * 0 <= height[i] <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: try every pair of lines, O(n^2).
 * 2. Area = min(height[l], height[r]) * (r - l). Starting with the widest
 *    container, what can you safely discard?
 * 3. Move the pointer at the shorter line inward: keeping it can only give
 *    a smaller area.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java ContainerWithMostWater.java
 */
public class ContainerWithMostWater {

    // ================= YOUR SOLUTION =================
    static int maxArea(int[] height) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}), 49);
        check("Example 2", maxArea(new int[]{1, 1}), 1);
        check("Example 3", maxArea(new int[]{4, 3, 2, 1, 4}), 16);
        check("Edge 1", maxArea(new int[]{1, 2, 1}), 2);
        check("Edge 2", maxArea(new int[]{2, 3, 10, 5, 7, 8, 9}), 36);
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
