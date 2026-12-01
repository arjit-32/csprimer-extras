import java.util.*;

/**
 * Number of Islands                                     [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Flood fill (DFS/BFS) over a grid, one fill per component
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a 2D grid of characters where '1' is land and '0' is water,
 * return the number of islands. An island is a group of land cells
 * connected horizontally or vertically (not diagonally). Cells outside
 * the grid count as water.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : grid = ["11110",
 *                   "11010",
 *                   "11000",
 *                   "00000"]
 *   Output: 1
 *
 * Example 2
 *   Input : grid = ["11000",
 *                   "11000",
 *                   "00100",
 *                   "00011"]
 *   Output: 3
 *   Why   : top-left block, the single middle cell, bottom-right pair.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 300
 * grid[i][j] is '0' or '1'
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Every land cell belongs to exactly one island; you need to count them.
 * 2. When you find an unvisited land cell, start a traversal that marks the whole island.
 * 3. DFS/BFS (or Union-Find). Mark visited by overwriting the grid or a visited[][] array.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(rows * cols)    Space: O(rows * cols) worst case (recursion/queue)
 *
 * Run: java NumberOfIslands.java
 */
public class NumberOfIslands {

    // ================= YOUR SOLUTION =================
    static int numIslands(char[][] grid) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", numIslands(g("11110", "11010", "11000", "00000")), 1);
        check("Example 2", numIslands(g("11000", "11000", "00100", "00011")), 3);
        check("Single land", numIslands(g("1")), 1);
        check("Single water", numIslands(g("0")), 0);
        check("Checkerboard", numIslands(g("101", "010", "101")), 5);
        summary();
    }

    // ---- helper: build a char grid from row strings ----
    static char[][] g(String... rows) {
        char[][] out = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) out[i] = rows[i].toCharArray();
        return out;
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
