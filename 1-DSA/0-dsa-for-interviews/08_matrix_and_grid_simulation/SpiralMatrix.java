import java.util.*;

/**
 * Spiral Matrix                                         [Medium]
 * Category : Matrix & Grid Simulation
 * Pattern  : Boundary simulation with shrinking top / bottom / left / right
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return all elements of an m x n matrix in clockwise spiral
 * order, starting at the top-left cell.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
 *   Output: [1, 2, 3, 6, 9, 8, 7, 4, 5]
 *
 * Example 2
 *   Input : matrix = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]]
 *   Output: [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
 *
 * Example 3
 *   Input : matrix = [[1]]
 *   Output: [1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * m == matrix.length, n == matrix[i].length
 * 1 <= m, n <= 10
 * -100 <= matrix[i][j] <= 100
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Simulate the walk: go right, down, left, up, turning when you hit an
 *    edge or a visited cell.
 * 2. Alternative: keep four boundaries (top, bottom, left, right) and peel
 *    one layer per loop.
 * 3. Guard against a single remaining row or column so you do not add cells
 *    twice.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(1) extra (besides output)
 *
 * Run: java SpiralMatrix.java
 */
public class SpiralMatrix {

    // ================= YOUR SOLUTION =================
    static List<Integer> spiralOrder(int[][] matrix) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}), List.of(1, 2, 3, 6, 9, 8, 7, 4, 5));
        check("Example 2", spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}), List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7));
        check("Example 3", spiralOrder(new int[][]{{1}}), List.of(1));
        check("Edge 1", spiralOrder(new int[][]{{1, 2, 3}}), List.of(1, 2, 3));
        check("Edge 2", spiralOrder(new int[][]{{1}, {2}, {3}}), List.of(1, 2, 3));
        check("Edge 3", spiralOrder(new int[][]{{1, 2}, {3, 4}, {5, 6}}), List.of(1, 2, 4, 6, 5, 3));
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
