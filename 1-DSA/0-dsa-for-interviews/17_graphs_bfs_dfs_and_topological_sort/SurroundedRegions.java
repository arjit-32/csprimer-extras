import java.util.*;

/**
 * Surrounded Regions                                    [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Mark border-connected cells first (reverse thinking), then flip the rest
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A board contains only 'X' and 'O'. Capture every region of 'O' cells
 * that is completely surrounded by 'X' (4-directional) by flipping all of
 * its cells to 'X'. An 'O' region touching the border, directly or through
 * other 'O' cells, is NOT surrounded and stays. Modify the board in place.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : board = ["XXXX",
 *                    "XOOX",
 *                    "XXOX",
 *                    "XOXX"]
 *   Output: ["XXXX",
 *            "XXXX",
 *            "XXXX",
 *            "XOXX"]
 *   Why   : the bottom 'O' sits on the border so it survives.
 *
 * Example 2
 *   Input : board = ["X"]
 *   Output: ["X"]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 200
 * board[i][j] is 'X' or 'O'
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Deciding if a region is surrounded means checking it never touches the border.
 * 2. Flip the question: start from border 'O's and find everything that is safe.
 * 3. DFS/BFS from border 'O's marking them temporarily, then flip unmarked 'O' to 'X' and restore the marks.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(rows * cols)    Space: O(rows * cols) worst case
 *
 * Run: java SurroundedRegions.java
 */
public class SurroundedRegions {

    // ================= YOUR SOLUTION =================
    static void solve(char[][] board) {
        // TODO: write your solution here (modify board in place)
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", run("XXXX", "XOOX", "XXOX", "XOXX"), List.of("XXXX", "XXXX", "XXXX", "XOXX"));
        check("Example 2", run("X"), List.of("X"));
        check("Fully surrounded", run("XXX", "XOX", "XXX"), List.of("XXX", "XXX", "XXX"));
        check("Border ring stays", run("OOO", "OXO", "OOO"), List.of("OOO", "OXO", "OOO"));
        summary();
    }

    // ---- helper: run solve on a board built from rows, return the rows as strings ----
    static List<String> run(String... rows) {
        char[][] b = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) b[i] = rows[i].toCharArray();
        solve(b);
        List<String> out = new ArrayList<>();
        for (char[] r : b) out.add(new String(r));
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
