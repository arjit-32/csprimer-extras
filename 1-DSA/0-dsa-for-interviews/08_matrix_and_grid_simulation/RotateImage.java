import java.util.*;

/**
 * Rotate Image                                          [Medium]
 * Category : Matrix & Grid Simulation
 * Pattern  : In-place matrix transform (transpose + reverse rows, or 4-way swap)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * matrix is an n x n grid. Rotate it 90 degrees clockwise IN
 * PLACE. Do not allocate another 2D matrix.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
 *   Output: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
 *
 * Example 2
 *   Input : matrix = [[5, 1, 9, 11], [2, 4, 8, 10], [13, 3, 6, 7], [15, 14, 12, 16]]
 *   Output: [[15, 13, 2, 5], [14, 3, 4, 1], [12, 6, 8, 9], [16, 7, 10, 11]]
 *
 * Example 3
 *   Input : matrix = [[1]]
 *   Output: [[1]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == matrix.length == matrix[i].length
 * 1 <= n <= 20
 * -1000 <= matrix[i][j] <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Easy with extra space: newMatrix[j][n-1-i] = matrix[i][j].
 * 2. Clockwise rotation = transpose the matrix, then reverse every row.
 * 3. Or rotate four cells at a time, layer by layer, from the outside in.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2)    Space: O(1)
 *
 * Run: java RotateImage.java
 */
public class RotateImage {

    // ================= YOUR SOLUTION =================
    static void rotate(int[][] matrix) {
        // TODO: write your solution here
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        { int[][] a = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}; rotate(a); check("Example 1", a, new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}); }
        { int[][] a = new int[][]{{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}}; rotate(a); check("Example 2", a, new int[][]{{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}}); }
        { int[][] a = new int[][]{{1}}; rotate(a); check("Example 3", a, new int[][]{{1}}); }
        { int[][] a = new int[][]{{1, 2}, {3, 4}}; rotate(a); check("Edge 1", a, new int[][]{{3, 1}, {4, 2}}); }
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
