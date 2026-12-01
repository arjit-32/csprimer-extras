import java.util.*;

/**
 * Longest Increasing Path in a Matrix                   [Hard]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : DFS with memoisation on a DAG (move to a strictly larger neighbour)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * In an integer matrix you may move up, down, left or right (no diagonals,
 * no leaving the grid) from a cell to a neighbour with a strictly larger
 * value. Return the length (in cells) of the longest such path.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : matrix = [[9,9,4],[6,6,8],[2,1,1]]
 *   Output: 4
 *   Why   : 1 -> 2 -> 6 -> 9.
 *
 * Example 2
 *   Input : matrix = [[3,4,5],[3,2,6],[2,2,1]]
 *   Output: 4
 *   Why   : 3 -> 4 -> 5 -> 6.
 *
 * Example 3
 *   Input : matrix = [[1]]
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 200
 * 0 <= matrix[i][j] <= 2^31 - 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Run a DFS from every cell: without caching this is exponential.
 * 2. Since values strictly increase along a path there are no cycles, so the longest path from a cell is fixed; cache it.
 * 3. memo[i][j] = 1 + max(memo of larger neighbours). Alternatively, process cells in topological (Kahn) order.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(rows * cols)    Space: O(rows * cols)
 *
 * Run: java LongestIncreasingPathInAMatrix.java
 */
public class LongestIncreasingPathInAMatrix {

    // ================= YOUR SOLUTION =================
    static int longestIncreasingPath(int[][] matrix) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", longestIncreasingPath(new int[][]{{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}), 4);
        check("Example 2", longestIncreasingPath(new int[][]{{3, 4, 5}, {3, 2, 6}, {2, 2, 1}}), 4);
        check("Example 3", longestIncreasingPath(new int[][]{{1}}), 1);
        check("All equal", longestIncreasingPath(new int[][]{{5, 5}, {5, 5}}), 1);
        check("Spiral", longestIncreasingPath(new int[][]{{1, 2, 3}, {8, 9, 4}, {7, 6, 5}}), 9);
        check("Single row", longestIncreasingPath(new int[][]{{1, 2, 3, 4}}), 4);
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
