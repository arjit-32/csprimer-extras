import java.util.*;

/**
 * Word Break II                                         [Hard]
 * Category : Interval / Partition & Two-Player DP
 * Pattern  : Backtracking + memoisation over start index (partition into dictionary words)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a string s and a dictionary of words, insert spaces into s so every
 * piece is a dictionary word, and return ALL such sentences (any order).
 * Dictionary words may be reused. Return an empty list if none exists.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
 *   Output: ["cats and dog", "cat sand dog"]
 *
 * Example 2
 *   Input : s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
 *   Output: 3 sentences, e.g. "pine apple pen apple"
 *
 * Example 3
 *   Input : s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 20
 * 1 <= wordDict.length <= 1000
 * 1 <= word.length <= 10
 * All words are distinct, lowercase letters only.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. At index i, try every prefix s[i..j) that is a dictionary word and recurse on j.
 * 2. The same suffix gets solved repeatedly: cache the list of sentences for each start index (Map<Integer, List<String>>).
 * 3. A quick feasibility check (plain Word Break DP) lets you skip hopeless branches.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: exponential in the worst case (output sensitive)    Space: O(n + output)
 *
 * Run: java WordBreakII.java
 */
public class WordBreakII {

    // ================= YOUR SOLUTION =================
    static List<String> wordBreak(String s, List<String> wordDict) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(wordBreak("catsanddog", List.of("cat", "cats", "and", "sand", "dog"))), List.of("cat sand dog", "cats and dog"));
        check("Example 2", normalize(wordBreak("pineapplepenapple", List.of("apple", "pen", "applepen", "pine", "pineapple"))), List.of("pine apple pen apple", "pine applepen apple", "pineapple pen apple"));
        check("Example 3 (no way)", normalize(wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat"))), List.of());
        check("Single word", normalize(wordBreak("a", List.of("a"))), List.of("a"));
        check("Reuse words", normalize(wordBreak("aaa", List.of("a", "aa", "aaa"))), List.of("a a a", "a aa", "aa a", "aaa"));
        check("Unusable dictionary", normalize(wordBreak("abc", List.of("x", "y"))), List.of());
        summary();
    }

    // Sentences may come back in any order: sort a copy before comparing.
    static List<String> normalize(List<String> list) {
        List<String> copy = new ArrayList<>(list);
        Collections.sort(copy);
        return copy;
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
