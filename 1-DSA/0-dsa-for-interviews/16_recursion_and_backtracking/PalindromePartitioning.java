import java.util.*;

/**
 * Palindrome Partitioning                               [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking: choose a palindromic prefix, recurse on the rest
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Split a string into pieces so that every piece is a palindrome.
 * Return all possible such partitions (each is a list of the pieces
 * in order). Any order of partitions is fine.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "aab"
 *   Output: [["a", "a", "b"], ["aa", "b"]]
 *
 * Example 2
 *   Input : s = "a"
 *   Output: [["a"]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 16
 * s consists of lowercase English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. At position i, try every end j: cut s[i..j] if it is a palindrome.
 * 2. Recurse from j + 1; when you reach the end of the string, record the path.
 * 3. Speed up the palindrome check with a precomputed DP table (optional).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * 2^n)    Space: O(n) recursion
 *
 * Run: java PalindromePartitioning.java
 */
public class PalindromePartitioning {

    // ================= YOUR SOLUTION =================
    static List<List<String>> partition(String s) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(partition("aab")), normalize(List.of(List.of("a", "a", "b"), List.of("aa", "b"))));
        check("Example 2", normalize(partition("a")), normalize(List.of(List.of("a"))));
        check("All same letters", normalize(partition("aaa")), normalize(List.of(List.of("a", "a", "a"), List.of("a", "aa"), List.of("aa", "a"), List.of("aaa"))));
        check("No multi-letter palindromes", normalize(partition("abc")), normalize(List.of(List.of("a", "b", "c"))));
        check("Overlapping palindromes", normalize(partition("abacaba")), normalize(List.of(List.of("a", "b", "a", "c", "a", "b", "a"), List.of("a", "b", "a", "c", "aba"), List.of("a", "b", "aca", "b", "a"), List.of("a", "bacab", "a"), List.of("aba", "c", "a", "b", "a"), List.of("aba", "c", "aba"), List.of("abacaba"))));
        summary();
    }

    // ---- helper: the order of the partitions is unspecified, so sort the outer list ----
    // (the order of the pieces inside one partition matters, so inner lists are kept as they are)
    static List<List<String>> normalize(List<List<String>> lists) {
        List<List<String>> res = new ArrayList<>(lists);
        res.sort(Comparator.comparing(l -> String.join("|", l)));
        return res;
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
