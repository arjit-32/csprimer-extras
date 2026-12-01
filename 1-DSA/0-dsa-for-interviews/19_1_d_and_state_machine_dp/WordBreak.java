import java.util.*;

/**
 * Word Break                                            [Medium]
 * Category : 1-D & State-Machine DP
 * Pattern  : 1-D DP: dp[i] = some word ends at i and dp[i - len] is true
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a string s and a dictionary of words, return true if s can be
 * split into a sequence of one or more dictionary words. Words may be
 * reused any number of times.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "leetcode", wordDict = ["leet","code"]
 *   Output: true
 *
 * Example 2
 *   Input : s = "applepenapple", wordDict = ["apple","pen"]
 *   Output: true
 *   Why   : "apple" + "pen" + "apple" (reuse allowed).
 *
 * Example 3
 *   Input : s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
 *   Output: false
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 300
 * 1 <= wordDict.length <= 1000
 * 1 <= word.length <= 20; lowercase letters; words are unique
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force tries every split recursively: exponential.
 * 2. Let dp[i] mean "the prefix s[0..i) can be segmented"; dp[0] = true.
 * 3. dp[i] is true if some word w matches s ending at i and dp[i - w.length()] is true. Use a HashSet for lookups.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * maxWordLen)    Space: O(n)
 *
 * Run: java WordBreak.java
 */
public class WordBreak {

    // ================= YOUR SOLUTION =================
    static boolean wordBreak(String s, List<String> wordDict) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", wordBreak("leetcode", List.of("leet", "code")), true);
        check("Example 2", wordBreak("applepenapple", List.of("apple", "pen")), true);
        check("Example 3", wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")), false);
        check("Word absent", wordBreak("a", List.of("b")), false);
        check("Heavy reuse", wordBreak("aaaaaaa", List.of("aaaa", "aaa")), true);
        check("Greedy trap", wordBreak("abcd", List.of("a", "abc", "b", "cd")), true);
        check("Dead end suffix", wordBreak("aaaaab", List.of("a", "aa")), false);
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
