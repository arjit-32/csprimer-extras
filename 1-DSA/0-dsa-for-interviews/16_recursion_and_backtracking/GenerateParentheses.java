import java.util.*;

/**
 * Generate Parentheses                                  [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking with open / close counters
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given n pairs of parentheses, return every string of length 2n
 * that is a well-formed (balanced) arrangement. Any order is fine.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 3
 *   Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
 *
 * Example 2
 *   Input : n = 1
 *   Output: ["()"]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= n <= 8
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Not every sequence of n "(" and n ")" is valid; you must track balance.
 * 2. You may add "(" while open < n.
 * 3. You may add ")" only while close < open. Record when the length reaches 2n.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(4^n / sqrt(n)) (Catalan number of results)    Space: O(n) recursion
 *
 * Run: java GenerateParentheses.java
 */
public class GenerateParentheses {

    // ================= YOUR SOLUTION =================
    static List<String> generateParenthesis(int n) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(generateParenthesis(3)), normalize(List.of("((()))", "(()())", "(())()", "()(())", "()()()")));
        check("Example 2", normalize(generateParenthesis(1)), normalize(List.of("()")));
        check("n = 2", normalize(generateParenthesis(2)), normalize(List.of("(())", "()()")));
        check("n = 4 (14 results)", normalize(generateParenthesis(4)), normalize(List.of("(((())))", "((()()))", "((())())", "((()))()", "(()(()))", "(()()())", "(()())()", "(())(())", "(())()()", "()((()))", "()(()())", "()(())()", "()()(())", "()()()()")));
        summary();
    }

    // ---- helper: the order of results is unspecified, so sort before comparing ----
    static List<String> normalize(List<String> list) {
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
