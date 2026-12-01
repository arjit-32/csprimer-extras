import java.util.*;

/**
 * Rotting Oranges                                       [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Multi-source BFS, counting levels as minutes
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A grid holds 0 (empty), 1 (fresh orange) or 2 (rotten orange). Each
 * minute, every fresh orange that is 4-directionally adjacent to a rotten
 * one becomes rotten. Return the minimum number of minutes until no fresh
 * orange remains, or -1 if that is impossible.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : grid = [[2,1,1],[1,1,0],[0,1,1]]
 *   Output: 4
 *
 * Example 2
 *   Input : grid = [[2,1,1],[0,1,1],[1,0,1]]
 *   Output: -1
 *   Why   : the bottom-left orange is never adjacent to a rotten one.
 *
 * Example 3
 *   Input : grid = [[0,2]]
 *   Output: 0
 *   Why   : there is nothing fresh to rot.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 10
 * grid[i][j] is 0, 1 or 2
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Rotting spreads simultaneously from every rotten orange - think waves.
 * 2. Put ALL initial rotten oranges in a queue and process level by level (one level = one minute).
 * 3. Multi-source BFS; afterwards, if any fresh orange is left, return -1.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(rows * cols)    Space: O(rows * cols)
 *
 * Run: java RottingOranges.java
 */
public class RottingOranges {

    // ================= YOUR SOLUTION =================
    static int orangesRotting(int[][] grid) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}), 4);
        check("Example 2", orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}), -1);
        check("Example 3", orangesRotting(new int[][]{{0, 2}}), 0);
        check("Empty cell only", orangesRotting(new int[][]{{0}}), 0);
        check("Lone fresh", orangesRotting(new int[][]{{1}}), -1);
        check("Row", orangesRotting(new int[][]{{2, 1, 1, 1, 1}}), 4);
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
