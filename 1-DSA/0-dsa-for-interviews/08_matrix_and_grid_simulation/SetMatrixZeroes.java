import java.util.*;

/**
 * Set Matrix Zeroes                                     [Medium]
 * Category : Matrix & Grid Simulation
 * Pattern  : Use the matrix's first row / column as in-place markers
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * If any cell of an m x n matrix is 0, set its entire row and its
 * entire column to 0. Modify the matrix in place.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : matrix = [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
 *   Output: [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
 *
 * Example 2
 *   Input : matrix = [[0, 1, 2, 0], [3, 4, 5, 2], [1, 3, 1, 5]]
 *   Output: [[0, 0, 0, 0], [0, 4, 5, 0], [0, 3, 1, 0]]
 *
 * Example 3
 *   Input : matrix = [[1]]
 *   Output: [[1]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * m == matrix.length, n == matrix[0].length
 * 1 <= m, n <= 200
 * -2^31 <= matrix[i][j] <= 2^31 - 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Simple: record zero rows and columns in two sets, then zero them: O(m
 *    + n) space.
 * 2. Reuse the first row and first column as the marker arrays.
 * 3. Remember separately whether the first row / first column themselves
 *    originally contained a zero, and zero them last.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m * n)    Space: O(1)
 *
 * Run: java SetMatrixZeroes.java
 */
public class SetMatrixZeroes {

    // ================= YOUR SOLUTION =================
    static void setZeroes(int[][] matrix) {
        // TODO: write your solution here
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        { int[][] a = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}}; setZeroes(a); check("Example 1", a, new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}); }
        { int[][] a = new int[][]{{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}}; setZeroes(a); check("Example 2", a, new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}); }
        { int[][] a = new int[][]{{1}}; setZeroes(a); check("Example 3", a, new int[][]{{1}}); }
        { int[][] a = new int[][]{{0}}; setZeroes(a); check("Edge 1", a, new int[][]{{0}}); }
        { int[][] a = new int[][]{{1, 2, 3}, {4, 5, 6}}; setZeroes(a); check("Edge 2", a, new int[][]{{1, 2, 3}, {4, 5, 6}}); }
        { int[][] a = new int[][]{{1, 0}, {3, 4}}; setZeroes(a); check("Edge 3", a, new int[][]{{0, 0}, {3, 0}}); }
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
