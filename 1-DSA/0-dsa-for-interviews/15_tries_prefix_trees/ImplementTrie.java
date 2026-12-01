import java.util.*;

/**
 * Implement Trie (Prefix Tree)                          [Medium]
 * Category : Tries (Prefix Trees)
 * Pattern  : Trie node with 26 children and an end-of-word flag
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Implement a Trie with three operations:
 *   insert(word)       - add a word
 *   search(word)       - true only if exactly this word was inserted
 *   startsWith(prefix) - true if any inserted word begins with prefix
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : insert("apple"); search("apple"); search("app"); startsWith("app"); insert("app"); search("app")
 *   Output: true, false, true, true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= word.length, prefix.length <= 2000
 * Lowercase English letters only
 * At most 3 * 10^4 calls in total
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A HashSet answers search() but is slow for startsWith().
 * 2. Each node stores its children by letter; a path from the root spells a prefix.
 * 3. Add a boolean isWord on the node where an inserted word ends.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(L) per operation    Space: O(total characters)
 *
 * Run: java ImplementTrie.java
 */
public class ImplementTrie {

    // ================= YOUR SOLUTION =================
    static class Trie {
        Trie() {
            // TODO: write your solution here
        }

        void insert(String word) {
            // TODO: write your solution here
        }

        boolean search(String word) {
            // TODO: write your solution here
            return false;
        }

        boolean startsWith(String prefix) {
            // TODO: write your solution here
            return false;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        check("search('apple')", trie.search("apple"), true);
        check("search('app')", trie.search("app"), false);
        check("startsWith('app')", trie.startsWith("app"), true);
        trie.insert("app");
        check("search('app')", trie.search("app"), true);
        check("startsWith('b')", trie.startsWith("b"), false);
        check("search('apples')", trie.search("apples"), false);
        check("startsWith('apple')", trie.startsWith("apple"), true);
        check("startsWith('applez')", trie.startsWith("applez"), false);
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
