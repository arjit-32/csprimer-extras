import java.util.*;

/**
 * Word Ladder                                           [Hard]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : BFS for the shortest transformation sequence on an implicit graph
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given beginWord, endWord and a dictionary wordList, return the number
 * of words in the shortest sequence beginWord -> ... -> endWord where each
 * step changes exactly one letter and every intermediate word is in
 * wordList (beginWord itself need not be). Return 0 if no sequence exists.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : beginWord = "hit", endWord = "cog",
 *           wordList = ["hot","dot","dog","lot","log","cog"]
 *   Output: 5
 *   Why   : hit -> hot -> dot -> dog -> cog.
 *
 * Example 2
 *   Input : beginWord = "hit", endWord = "cog",
 *           wordList = ["hot","dot","dog","lot","log"]
 *   Output: 0
 *   Why   : endWord is not in the list.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= beginWord.length <= 10
 * endWord.length == beginWord.length
 * 1 <= wordList.length <= 5000
 * All words are lowercase letters; words in wordList are unique
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Treat words as nodes; two words are adjacent if they differ by one letter.
 * 2. "Shortest sequence" in an unweighted graph means BFS.
 * 3. Generate neighbours by trying all 26 letters per position (or wildcard buckets like h*t) and check a HashSet.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(N * L * 26)    Space: O(N * L)
 *
 * Run: java WordLadder.java
 */
public class WordLadder {

    // ================= YOUR SOLUTION =================
    static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog")), 5);
        check("Example 2", ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log")), 0);
        check("One step", ladderLength("hit", "hot", List.of("hot")), 2);
        check("Single letters", ladderLength("a", "c", List.of("a", "b", "c")), 2);
        check("Unreachable", ladderLength("hot", "dog", List.of("hot", "dog")), 0);
        check("Via dot", ladderLength("hot", "dog", List.of("hot", "dog", "dot")), 3);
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
