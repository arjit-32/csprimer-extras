import java.util.*;

/**
 * Alien Dictionary                                      [Hard]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Build precedence edges from adjacent words, then topological sort
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A list of words is sorted lexicographically according to the rules of
 * an unknown alien alphabet. Deduce an ordering of the letters that is
 * consistent with the list and return it as a string. If the input is
 * inconsistent (a cycle, or a longer word placed before its own prefix),
 * return "". If several orders are valid, any one is accepted.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : words = ["wrt","wrf","er","ett","rftt"]
 *   Output: "wertf"
 *
 * Example 2
 *   Input : words = ["z","x"]
 *   Output: "zx"
 *
 * Example 3
 *   Input : words = ["z","x","z"]
 *   Output: ""
 *   Why   : z < x and x < z is a contradiction.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= words.length <= 100
 * 1 <= words[i].length <= 100
 * words[i] contains lowercase letters only
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Only adjacent words give information: the first differing letters give one rule x < y.
 * 2. Beware ["abc","ab"]: a longer word before its prefix is invalid.
 * 3. Build a directed graph over all letters seen and topologically sort it; a leftover node means a cycle.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(total characters + alphabet)    Space: O(alphabet)
 *
 * Run: java AlienDictionary.java
 */
public class AlienDictionary {

    // ================= YOUR SOLUTION =================
    static String alienOrder(String[] words) {
        // TODO: write your solution here
        return "";
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        // All cases below have a unique valid answer, so direct comparison is safe.
        check("Example 1", alienOrder(new String[]{"wrt", "wrf", "er", "ett", "rftt"}), "wertf");
        check("Example 2", alienOrder(new String[]{"z", "x"}), "zx");
        check("Example 3 (cycle)", alienOrder(new String[]{"z", "x", "z"}), "");
        check("Prefix invalid", alienOrder(new String[]{"abc", "ab"}), "");
        check("Same word twice", alienOrder(new String[]{"z", "z"}), "z");
        check("Chain", alienOrder(new String[]{"ba", "bc", "ac", "cab"}), "bac");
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
