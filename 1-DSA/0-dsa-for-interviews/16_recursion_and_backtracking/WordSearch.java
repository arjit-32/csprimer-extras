import java.util.*;

/**
 * Word Search                                           [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Grid DFS + backtracking (mark visited, then unmark)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a grid of letters and a word, return true if the word can
 * be traced through horizontally or vertically adjacent cells.
 * Each cell may be used at most once within a single word.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : board = [[A,B,C,E],[S,F,C,S],[A,D,E,E]], word = "ABCCED"
 *   Output: true
 *
 * Example 2
 *   Input : same board, word = "SEE"
 *   Output: true
 *
 * Example 3
 *   Input : same board, word = "ABCB"
 *   Output: false
 *   Why   : The only B would have to be reused.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 6
 * 1 <= word.length <= 15
 * Letters are upper or lower case English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Try every cell as a starting point.
 * 2. From a cell, recurse into 4 neighbours matching the next letter.
 * 3. Mark the cell as used before recursing and restore it afterwards (backtrack).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(R * C * 3^L)    Space: O(L) recursion
 *
 * Run: java WordSearch.java
 */
public class WordSearch {

    // ================= YOUR SOLUTION =================
    static boolean exist(char[][] board, String word) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", exist(grid("ABCE", "SFCS", "ADEE"), "ABCCED"), true);
        check("Example 2", exist(grid("ABCE", "SFCS", "ADEE"), "SEE"), true);
        check("Example 3 (cell reuse)", exist(grid("ABCE", "SFCS", "ADEE"), "ABCB"), false);
        check("Single cell match", exist(grid("A"), "A"), true);
        check("Single cell mismatch", exist(grid("A"), "B"), false);
        check("Word longer than the grid", exist(grid("AB"), "ABA"), false);
        check("Snake path", exist(grid("ABC", "FED"), "ABCDEF"), true);
        summary();
    }

    // ---- helper: build a char grid from row strings ----
    static char[][] grid(String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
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
