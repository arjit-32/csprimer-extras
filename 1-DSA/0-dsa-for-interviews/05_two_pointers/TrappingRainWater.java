import java.util.*;

/**
 * Trapping Rain Water                                   [Hard]
 * Category : Two Pointers
 * Pattern  : Two pointers tracking left-max / right-max (or prefix/suffix max)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Each element of height is the height of a unit-width bar. After
 * rain, water settles between the bars. Return the total units of
 * water trapped.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 *   Output: 6
 *   Why   : 6 units of water are trapped in the pits.
 *
 * Example 2
 *   Input : height = [4, 2, 0, 3, 2, 5]
 *   Output: 9
 *   Why   : Pits hold 2 + 4 + 1 + 2 = 9 units in total.
 *
 * Example 3
 *   Input : height = [3]
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == height.length
 * 1 <= n <= 2 * 10^4
 * 0 <= height[i] <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Water above bar i = min(tallest bar to its left, tallest to its right)
 *    - height[i].
 * 2. Precompute prefix-max and suffix-max arrays: O(n) time, O(n) space.
 * 3. Drop the arrays: walk two pointers inward, always processing the side
 *    with the smaller current max.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java TrappingRainWater.java
 */
public class TrappingRainWater {

    // ================= YOUR SOLUTION =================
    static int trap(int[] height) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}), 6);
        check("Example 2", trap(new int[]{4, 2, 0, 3, 2, 5}), 9);
        check("Example 3", trap(new int[]{3}), 0);
        check("Edge 1", trap(new int[]{1, 2, 3, 4}), 0);
        check("Edge 2", trap(new int[]{5, 4, 1, 2}), 1);
        check("Edge 3", trap(new int[]{3, 0, 0, 2, 0, 4}), 10);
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
