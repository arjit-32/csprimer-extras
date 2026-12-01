import java.util.*;

/**
 * Design Add and Search Words Data Structure            [Medium]
 * Category : Tries (Prefix Trees)
 * Pattern  : Trie + DFS branching on the "." wildcard
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design WordDictionary:
 *   addWord(word) - store a word
 *   search(word)  - true if some stored word matches. The query may
 *                   contain "." which matches any single letter.
 * A match must cover the whole word (same length).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : addWord("bad"); addWord("dad"); addWord("mad"); search("pad"); search("bad"); search(".ad"); search("b..")
 *   Output: false, true, true, true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= word.length <= 25
 * addWord uses lowercase letters; search uses lowercase letters and "."
 * At most 2 dots per search query
 * At most 10^4 calls in total
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Without wildcards this is just a Trie search.
 * 2. On a regular letter follow one child; on "." you must try every child.
 * 3. Implement search as a recursive DFS over (node, index).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(L) add; O(26^dots * L) worst-case search    Space: O(total characters)
 *
 * Run: java DesignAddAndSearchWordsDataStructure.java
 */
public class DesignAddAndSearchWordsDataStructure {

    // ================= YOUR SOLUTION =================
    static class WordDictionary {
        WordDictionary() {
            // TODO: write your solution here
        }

        void addWord(String word) {
            // TODO: write your solution here
        }

        boolean search(String word) {
            // TODO: write your solution here
            return false;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        WordDictionary wd = new WordDictionary();
        wd.addWord("bad");
        wd.addWord("dad");
        wd.addWord("mad");
        check("search('pad')", wd.search("pad"), false);
        check("search('bad')", wd.search("bad"), true);
        check("search('.ad')", wd.search(".ad"), true);
        check("search('b..')", wd.search("b.."), true);
        check("search('b.')", wd.search("b."), false);
        check("search('...')", wd.search("..."), true);
        check("search('....')", wd.search("...."), false);
        check("search('.')", wd.search("."), false);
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
