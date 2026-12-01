import java.util.*;

/**
 * Word Search II                                        [Hard]
 * Category : Tries (Prefix Trees)
 * Pattern  : Trie of the words + DFS over the grid with pruning
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a grid of letters and a list of words, return every word
 * that can be formed by walking through horizontally or vertically
 * adjacent cells, using each cell at most once per word. The result
 * may be returned in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : board = [[o,a,a,n],[e,t,a,e],[i,h,k,r],[i,f,l,v]], words = [oath, pea, eat, rain]
 *   Output: [eat, oath]
 *
 * Example 2
 *   Input : board = [[a,b],[c,d]], words = [abcb]
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= board.length, board[i].length <= 12
 * 1 <= words.length <= 3 * 10^4
 * 1 <= words[i].length <= 10
 * Lowercase letters; all words are distinct
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Running Word Search (DFS) once per word is too slow for many words.
 * 2. Put all words in a Trie so one DFS from each cell explores every word at once.
 * 3. Prune: stop the DFS when the current path is not a prefix in the Trie; mark found words to avoid duplicates.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(R * C * 4^L) worst-case, heavily pruned    Space: O(total word chars)
 *
 * Run: java WordSearchII.java
 */
public class WordSearchII {

    // ================= YOUR SOLUTION =================
    static List<String> findWords(char[][] board, String[] words) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", sorted(findWords(grid("oaan", "etae", "ihkr", "iflv"), new String[]{"oath", "pea", "eat", "rain"})), List.of("eat", "oath"));
        check("Example 2", sorted(findWords(grid("ab", "cd"), new String[]{"abcb"})), List.of());
        check("Single cell", sorted(findWords(grid("a"), new String[]{"a"})), List.of("a"));
        check("Cell reuse not allowed", sorted(findWords(grid("aa"), new String[]{"aaa", "a", "aa"})), List.of("a", "aa"));
        check("Prefix words both found", sorted(findWords(grid("ab", "cd"), new String[]{"a", "ab", "abd", "acdb", "abcd"})), List.of("a", "ab", "abd", "acdb"));
        check("Larger board", sorted(findWords(grid("oaan", "etae", "ihkr", "iflv"), new String[]{"oath", "oathi", "oathk", "oate", "flvr", "kae", "hit"})), List.of("flvr", "kae", "oate", "oath", "oathi", "oathk"));
        summary();
    }

    // ---- helpers: build a char grid from row strings; order of results is irrelevant, so sort ----
    static char[][] grid(String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
    }

    static List<String> sorted(List<String> list) {
        List<String> c = new ArrayList<>(list);
        Collections.sort(c);
        return c;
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
