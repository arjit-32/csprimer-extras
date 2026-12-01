import java.util.*;

/**
 * Valid Sudoku                                          [Medium]
 * Category : Arrays & Hashing
 * Pattern  : HashSet per row / column / 3x3 box
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Decide whether a partially filled 9x9 Sudoku board is valid. Only the
 * filled cells are checked: no digit 1-9 may repeat within a row, within a
 * column, or within any of the nine 3x3 boxes. Empty cells are '.'. The
 * board does not need to be solvable.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : board = 53..7.... / 6..195... / .98....6. / 8...6...3 / 4..8.3..1 / 7...2...6 / .6....28. / ...419..5 / ....8..79
 *   Output: true
 *   Why   : No repeats in any row, column or box.
 *
 * Example 2
 *   Input : same board with the first cell changed from 5 to 8
 *   Output: false
 *   Why   : Two 8s in column 0, and two 8s in the top-left box.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * board.length == 9 and board[i].length == 9
 * board[i][j] is a digit '1'-'9' or '.'
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Check each row, then each column, then each box separately.
 * 2. Box index of cell (r, c) is (r / 3) * 3 + c / 3.
 * 3. Use one pass with 27 sets (9 rows, 9 columns, 9 boxes), or a set of strings like "5@row0".
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(81) = O(1)    Space: O(81) = O(1)
 *
 * Run: java ValidSudoku.java
 */
public class ValidSudoku {

    // ================= YOUR SOLUTION =================
    static boolean isValidSudoku(char[][] board) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1 (valid)", isValidSudoku(board("53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1", "7...2...6", ".6....28.", "...419..5", "....8..79")), true);
        check("Example 2 (8 twice in column 0)", isValidSudoku(board("83..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1", "7...2...6", ".6....28.", "...419..5", "....8..79")), false);
        check("Empty board", isValidSudoku(board(".........", ".........", ".........", ".........", ".........", ".........", ".........", ".........", ".........")), true);
        check("Row duplicate", isValidSudoku(board("11.......", ".........", ".........", ".........", ".........", ".........", ".........", ".........", ".........")), false);
        check("Box duplicate", isValidSudoku(board("5........", ".5.......", ".........", ".........", ".........", ".........", ".........", ".........", ".........")), false);
        check("Box duplicate, other box", isValidSudoku(board(".........", ".........", ".........", ".........", ".........", ".........", "........9", ".......9.", ".........")), false);
        check("Diagonal fill", isValidSudoku(board("1........", ".2.......", "..3......", "...4.....", "....5....", ".....6...", "......7..", ".......8.", "........9")), true);
        summary();
    }

    // builds a char[9][9] board from 9 row strings
    static char[][] board(String... rows) {
        char[][] b = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) b[i] = rows[i].toCharArray();
        return b;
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
