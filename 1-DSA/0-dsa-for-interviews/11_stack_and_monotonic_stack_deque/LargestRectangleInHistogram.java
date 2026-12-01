import java.util.*;

/**
 * Largest Rectangle in Histogram                        [Hard]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Monotonic increasing stack of bar indices
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the heights of adjacent histogram bars (each of width 1), return
 * the area of the largest rectangle that fits entirely inside the
 * histogram.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : heights = [2, 1, 5, 6, 2, 3]
 *   Output: 10
 *   Why   : bars of height 5 and 6 form a 5 x 2 rectangle.
 *
 * Example 2
 *   Input : heights = [2, 4]
 *   Output: 4
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= heights.length <= 10^5
 * 0 <= heights[i] <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. For each bar, extend left and right while neighbours are not shorter: O(n^2).
 * 2. The widest rectangle using bar i spans from the previous smaller bar to the next smaller bar.
 * 3. Keep a stack of increasing heights; when a shorter bar arrives, pop and compute areas. A sentinel height 0 at the end flushes the stack.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java LargestRectangleInHistogram.java
 */
public class LargestRectangleInHistogram {

    // ================= YOUR SOLUTION =================
    static int largestRectangleArea(int[] heights) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}), 10);
        check("Example 2", largestRectangleArea(new int[]{2, 4}), 4);
        check("Single bar", largestRectangleArea(new int[]{1}), 1);
        check("Flat", largestRectangleArea(new int[]{2, 2, 2}), 6);
        check("Valley", largestRectangleArea(new int[]{6, 2, 5, 4, 5, 1, 6}), 12);
        check("Zeros", largestRectangleArea(new int[]{0, 0}), 0);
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
