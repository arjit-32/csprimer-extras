import java.util.*;

/**
 * Pacific Atlantic Water Flow                           [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Multi-source BFS/DFS from the borders, then intersect
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A rectangular island is given as a grid of heights. The Pacific ocean
 * touches the top and left edges; the Atlantic touches the bottom and
 * right edges. Water moves from a cell to a neighbouring cell (up, down,
 * left, right) only if the neighbour's height is less than or equal to
 * the current height. Return every cell [row, col] from which water can
 * reach BOTH oceans (any order).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : heights = [[1,2,2,3,5],
 *                      [3,2,3,4,4],
 *                      [2,4,5,3,1],
 *                      [6,7,1,4,5],
 *                      [5,1,1,2,4]]
 *   Output: [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
 *
 * Example 2
 *   Input : heights = [[1]]
 *   Output: [[0,0]]
 *   Why   : the single cell touches both oceans.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 200
 * 0 <= heights[i][j] <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: from every cell, search to see which oceans it reaches. Very slow.
 * 2. Reverse the question: which cells can an ocean reach by going UPHILL (or flat)?
 * 3. Run DFS/BFS from all Pacific border cells and from all Atlantic border cells; answer = intersection.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(rows * cols)    Space: O(rows * cols)
 *
 * Run: java PacificAtlanticWaterFlow.java
 */
public class PacificAtlanticWaterFlow {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> pacificAtlantic(int[][] heights) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(pacificAtlantic(new int[][]{
                {1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4}})),
                List.of(List.of(0, 4), List.of(1, 3), List.of(1, 4), List.of(2, 2),
                        List.of(3, 0), List.of(3, 1), List.of(4, 0)));
        check("Example 2", normalize(pacificAtlantic(new int[][]{{1}})), List.of(List.of(0, 0)));
        check("Flat 2x2", normalize(pacificAtlantic(new int[][]{{1, 1}, {1, 1}})),
                List.of(List.of(0, 0), List.of(0, 1), List.of(1, 0), List.of(1, 1)));
        check("Slope", normalize(pacificAtlantic(new int[][]{{3, 2, 1}, {2, 1, 0}, {1, 0, 0}})),
                List.of(List.of(0, 0), List.of(0, 1), List.of(0, 2), List.of(1, 0), List.of(2, 0)));
        summary();
    }

    // ---- helper: result order is unspecified, so sort the cells before comparing ----
    static List<List<Integer>> normalize(List<List<Integer>> cells) {
        List<List<Integer>> out = new ArrayList<>(cells);
        out.sort((a, b) -> a.get(0).equals(b.get(0)) ? a.get(1) - b.get(1) : a.get(0) - b.get(0));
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
