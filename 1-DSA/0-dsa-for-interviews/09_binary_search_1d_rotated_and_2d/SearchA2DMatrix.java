import java.util.*;

/**
 * Search a 2D Matrix                                    [Medium]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Treat a row-sorted 2D matrix as one flattened sorted array
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You are given an m x n integer matrix where every row is sorted in
 * ascending order and the first value of each row is greater than the last
 * value of the previous row. Return true if target is in the matrix,
 * otherwise false. Aim for O(log(m * n)) time.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
 *   Output: true
 *
 * Example 2
 *   Input : matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
 *   Output: false
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * m == matrix.length, n == matrix[i].length
 * 1 <= m, n <= 100
 * -10^4 <= matrix[i][j], target <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Scanning every cell is O(m * n). Rows and columns are both ordered, use that.
 * 2. Concatenated row by row, the matrix is one sorted sequence of m * n values.
 * 3. Binary search on index k in [0, m*n); map it back with row = k / n, col = k % n.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log(m * n))    Space: O(1)
 *
 * Run: java SearchA2DMatrix.java
 */
public class SearchA2DMatrix {

    // ================= YOUR SOLUTION =================
    static boolean searchMatrix(int[][] matrix, int target) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        int[][] m = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        check("Example 1", searchMatrix(m, 3), true);
        check("Example 2", searchMatrix(m, 13), false);
        check("Last cell", searchMatrix(m, 60), true);
        check("Row start", searchMatrix(m, 23), true);
        check("Single cell hit", searchMatrix(new int[][]{{1}}, 1), true);
        check("Single cell miss", searchMatrix(new int[][]{{1}}, 2), false);
        check("Single row", searchMatrix(new int[][]{{1, 3}}, 3), true);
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
