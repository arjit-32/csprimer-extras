import java.util.*;

/**
 * Max Area of Island                                    [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : DFS/BFS flood fill that returns the size of each component
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a binary grid where 1 is land and 0 is water, return the area
 * (number of cells) of the largest island, where islands connect
 * horizontally or vertically. If there is no land, return 0.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : grid = [[1,1,0],
 *                   [1,0,0],
 *                   [0,0,1]]
 *   Output: 3
 *   Why   : the top-left L-shape has 3 cells.
 *
 * Example 2
 *   Input : grid = [[0,0,0,0,0,0,0,0]]
 *   Output: 0
 *
 * Example 3
 *   Input : grid = [[1,1],[1,1]]
 *   Output: 4
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 50
 * grid[i][j] is 0 or 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Same idea as counting islands, but now you need each island's size.
 * 2. Make the traversal return 1 + the sizes of the neighbouring land cells it visits.
 * 3. DFS/BFS, mark visited cells, keep the maximum over all starting cells.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(rows * cols)    Space: O(rows * cols) worst case
 *
 * Run: java MaxAreaOfIsland.java
 */
public class MaxAreaOfIsland {

    // ================= YOUR SOLUTION =================
    static int maxAreaOfIsland(int[][] grid) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxAreaOfIsland(new int[][]{{1, 1, 0}, {1, 0, 0}, {0, 0, 1}}), 3);
        check("Example 2", maxAreaOfIsland(new int[][]{{0, 0, 0, 0, 0, 0, 0, 0}}), 0);
        check("Example 3", maxAreaOfIsland(new int[][]{{1, 1}, {1, 1}}), 4);
        check("Single cell", maxAreaOfIsland(new int[][]{{1}}), 1);
        check("Diagonal only", maxAreaOfIsland(new int[][]{{1, 0}, {0, 1}}), 1);
        check("Larger grid", maxAreaOfIsland(new int[][]{
                {0,0,1,0,0,0,0,1,0,0,0,0,0},
                {0,0,0,0,0,0,0,1,1,1,0,0,0},
                {0,1,1,0,1,0,0,0,0,0,0,0,0},
                {0,1,0,0,1,1,0,0,1,0,1,0,0},
                {0,1,0,0,1,1,0,0,1,1,1,0,0},
                {0,0,0,0,0,0,0,0,0,0,1,0,0},
                {0,0,0,0,0,0,0,1,1,1,0,0,0},
                {0,0,0,0,0,0,0,1,1,0,0,0,0}}), 6);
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
