import java.util.*;

/**
 * Unique Paths                                          [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : Grid DP: paths[i][j] = paths[i-1][j] + paths[i][j-1]
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A robot sits at the top-left of an m x n grid and wants to reach the
 * bottom-right, moving only right or down. Count the distinct paths.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : m = 3, n = 7
 *   Output: 28
 *
 * Example 2
 *   Input : m = 3, n = 2
 *   Output: 3
 *   Why   : R-D-D, D-R-D, D-D-R.
 *
 * Example 3
 *   Input : m = 1, n = 1
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= m, n <= 100
 * The answer fits in a 32-bit signed integer.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute-force recursion explores the same cells repeatedly.
 * 2. A cell can only be entered from above or from the left, so add those two counts.
 * 3. Fill a table row by row (a single row suffices); or use the closed form C(m+n-2, m-1).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(n)
 *
 * Run: java UniquePaths.java
 */
public class UniquePaths {

    // ================= YOUR SOLUTION =================
    static int uniquePaths(int m, int n) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", uniquePaths(3, 7), 28);
        check("Example 2", uniquePaths(3, 2), 3);
        check("Example 3", uniquePaths(1, 1), 1);
        check("Single row", uniquePaths(1, 5), 1);
        check("Single column", uniquePaths(6, 1), 1);
        check("Large", uniquePaths(23, 12), 193536720);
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
