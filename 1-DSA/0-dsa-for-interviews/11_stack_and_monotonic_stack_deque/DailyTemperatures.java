import java.util.*;

/**
 * Daily Temperatures                                    [Medium]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Monotonic decreasing stack of indices (next greater element)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given daily temperatures, return an array answer where answer[i] is the
 * number of days you must wait after day i for a warmer temperature. If no
 * warmer day exists, answer[i] is 0.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
 *   Output: [1, 1, 4, 2, 1, 1, 0, 0]
 *
 * Example 2
 *   Input : temperatures = [30, 40, 50, 60]
 *   Output: [1, 1, 1, 0]
 *
 * Example 3
 *   Input : temperatures = [30, 60, 90]
 *   Output: [1, 1, 0]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= temperatures.length <= 10^5
 * 30 <= temperatures[i] <= 100
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. For each day, scanning forward for a warmer day is O(n^2) in the worst case.
 * 2. Days still waiting for a warmer one form a decreasing sequence of temperatures.
 * 3. Keep a stack of indices; when today is warmer than the top, pop it and record today - top. Then push today.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java DailyTemperatures.java
 */
public class DailyTemperatures {

    // ================= YOUR SOLUTION =================
    static int[] dailyTemperatures(int[] temperatures) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73}), new int[]{1, 1, 4, 2, 1, 1, 0, 0});
        check("Example 2", dailyTemperatures(new int[]{30, 40, 50, 60}), new int[]{1, 1, 1, 0});
        check("Example 3", dailyTemperatures(new int[]{30, 60, 90}), new int[]{1, 1, 0});
        check("Single day", dailyTemperatures(new int[]{50}), new int[]{0});
        check("Strictly decreasing", dailyTemperatures(new int[]{90, 80, 70}), new int[]{0, 0, 0});
        check("Equal is not warmer", dailyTemperatures(new int[]{70, 70, 71}), new int[]{2, 1, 0});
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
