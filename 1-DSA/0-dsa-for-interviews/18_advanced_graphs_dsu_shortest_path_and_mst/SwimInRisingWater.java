import java.util.*;

/**
 * Swim in Rising Water                                  [Hard]
 * Category : Advanced Graphs (DSU, Shortest Path & MST)
 * Pattern  : Minimise the maximum cell on a path (Dijkstra / binary search + BFS / Union-Find)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * An n x n grid holds distinct elevations. At time t the water level is
 * t, and you can stand on or move into a cell only if its elevation is at
 * most t. You start at the top-left and want to reach the bottom-right,
 * moving 4-directionally; swimming is instant. Return the least time t at
 * which that is possible.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : grid = [[0,2],[1,3]]
 *   Output: 3
 *   Why   : the end cell itself has elevation 3, so you must wait until t = 3.
 *
 * Example 2
 *   Input : grid = [[0,1,2,3,4],
 *                   [24,23,22,21,5],
 *                   [12,13,14,15,16],
 *                   [11,17,18,19,20],
 *                   [10,9,8,7,6]]
 *   Output: 16
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == grid.length == grid[i].length
 * 1 <= n <= 50
 * 0 <= grid[i][j] < n^2; all values are unique
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The cost of a path is the maximum elevation along it; minimise that over all paths.
 * 2. Dijkstra works if the "distance" to a cell is max(distance so far, cell elevation).
 * 3. Use a min-heap on that value; alternatively binary-search the time and BFS, or add cells in elevation order with Union-Find.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2 log n)    Space: O(n^2)
 *
 * Run: java SwimInRisingWater.java
 */
public class SwimInRisingWater {

    // ================= YOUR SOLUTION =================
    static int swimInWater(int[][] grid) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", swimInWater(new int[][]{{0, 2}, {1, 3}}), 3);
        check("Example 2", swimInWater(new int[][]{
                {0, 1, 2, 3, 4}, {24, 23, 22, 21, 5}, {12, 13, 14, 15, 16}, {11, 17, 18, 19, 20}, {10, 9, 8, 7, 6}}), 16);
        check("Single cell", swimInWater(new int[][]{{0}}), 0);
        check("Start is highest", swimInWater(new int[][]{{3, 2}, {0, 1}}), 3);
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
