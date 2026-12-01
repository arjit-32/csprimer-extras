import java.util.*;

/**
 * Min Cost Climbing Stairs                              [Easy]
 * Category : 1-D & State-Machine DP
 * Pattern  : 1-D DP: min cost to reach each step from the previous two
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * cost[i] is the price of stepping ON stair i; after paying you may climb
 * 1 or 2 stairs. You may start from stair 0 or stair 1. The top is one
 * position past the last stair. Return the minimum total cost to reach
 * the top.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : cost = [10, 15, 20]
 *   Output: 15
 *   Why   : start at index 1, pay 15, jump 2 steps to the top.
 *
 * Example 2
 *   Input : cost = [1, 100, 1, 1, 1, 100, 1, 1, 100, 1]
 *   Output: 6
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 2 <= cost.length <= 1000
 * 0 <= cost[i] <= 999
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Let best(i) = min cost to be standing at position i (before paying cost[i]).
 * 2. best(i) = min(best(i-1) + cost[i-1], best(i-2) + cost[i-2]), with best(0) = best(1) = 0.
 * 3. The answer is best(n); keep only two rolling variables.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MinCostClimbingStairs.java
 */
public class MinCostClimbingStairs {

    // ================= YOUR SOLUTION =================
    static int minCostClimbingStairs(int[] cost) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minCostClimbingStairs(new int[]{10, 15, 20}), 15);
        check("Example 2", minCostClimbingStairs(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}), 6);
        check("All zero", minCostClimbingStairs(new int[]{0, 0}), 0);
        check("Two stairs", minCostClimbingStairs(new int[]{5, 10}), 5);
        check("Ascending", minCostClimbingStairs(new int[]{1, 2, 3, 4}), 4);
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
