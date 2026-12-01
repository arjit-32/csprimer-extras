import java.util.*;

/**
 * Climbing Stairs                                       [Easy]
 * Category : 1-D & State-Machine DP
 * Pattern  : 1-D DP where each state depends on the previous two (Fibonacci)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You are climbing a staircase with n steps. Each move you may climb 1
 * or 2 steps. Return the number of distinct ways to reach the top.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 2
 *   Output: 2
 *   Why   : 1+1 or 2.
 *
 * Example 2
 *   Input : n = 3
 *   Output: 3
 *   Why   : 1+1+1, 1+2, 2+1.
 *
 * Example 3
 *   Input : n = 5
 *   Output: 8
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= n <= 45
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. To land on step i, your last move came from step i-1 or step i-2.
 * 2. So ways(i) = ways(i-1) + ways(i-2). Plain recursion repeats work - memoise it.
 * 3. Bottom-up DP; you only need the last two values, so O(1) space is possible.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java ClimbingStairs.java
 */
public class ClimbingStairs {

    // ================= YOUR SOLUTION =================
    static int climbStairs(int n) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", climbStairs(2), 2);
        check("Example 2", climbStairs(3), 3);
        check("Example 3", climbStairs(5), 8);
        check("n = 1", climbStairs(1), 1);
        check("n = 10", climbStairs(10), 89);
        check("n = 45", climbStairs(45), 1836311903);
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
