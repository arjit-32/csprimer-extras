import java.util.*;

/**
 * N-Queens                                              [Hard]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking row by row with column / diagonal conflict sets
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Place n queens on an n x n chessboard so that no two attack each
 * other (no shared row, column or diagonal). Return every distinct
 * solution as a list of board layouts, where each layout is a list of
 * n strings: "Q" is a queen and "." is an empty square. Any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 4
 *   Output: [[".Q..","...Q","Q...","..Q."], ["..Q.","Q...","...Q",".Q.."]]
 *
 * Example 2
 *   Input : n = 1
 *   Output: [["Q"]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= n <= 9
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Exactly one queen per row, so recurse row by row choosing a column.
 * 2. A square is unsafe if its column, "/" diagonal (row + col) or "\" diagonal (row - col) is taken.
 * 3. Keep three boolean sets/arrays for those, place, recurse, and undo.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n!)    Space: O(n) for the sets (excluding output)
 *
 * Run: java NQueens.java
 */
public class NQueens {

    // ================= YOUR SOLUTION =================
    static List<List<String>> solveNQueens(int n) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1 (n = 4)", normalize(solveNQueens(4)), normalize(List.of(List.of(".Q..", "...Q", "Q...", "..Q."), List.of("..Q.", "Q...", "...Q", ".Q.."))));
        check("Example 2 (n = 1)", normalize(solveNQueens(1)), normalize(List.of(List.of("Q"))));
        check("n = 2 has no solution", normalize(solveNQueens(2)), normalize(List.of()));
        check("n = 3 has no solution", solveNQueens(3).size(), 0);
        check("n = 5 has 10 solutions", solveNQueens(5).size(), 10);
        check("n = 6 has 4 solutions", solveNQueens(6).size(), 4);
        check("n = 8 has 92 solutions", solveNQueens(8).size(), 92);
        summary();
    }

    // ---- helper: the order of the partitions is unspecified, so sort the outer list ----
    // (the order of the pieces inside one partition matters, so inner lists are kept as they are)
    static List<List<String>> normalize(List<List<String>> lists) {
        List<List<String>> res = new ArrayList<>(lists);
        res.sort(Comparator.comparing(l -> String.join("|", l)));
        return res;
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
