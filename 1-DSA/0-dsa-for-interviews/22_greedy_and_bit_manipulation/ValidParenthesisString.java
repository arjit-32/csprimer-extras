import java.util.*;

/**
 * Valid Parenthesis String                              [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Greedy range of possible open-bracket counts [lo, hi]
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A string contains only '(', ')' and '*'. The star may stand for '(' , ')'
 * or an empty string. Return true if the stars can be assigned so that
 * the result is a properly balanced parenthesis string.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "()"
 *   Output: true
 *
 * Example 2
 *   Input : s = "(*)"
 *   Output: true
 *   Why   : Treat '*' as empty.
 *
 * Example 3
 *   Input : s = "(*))"
 *   Output: true
 *   Why   : Treat '*' as '('.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 100
 * s[i] is '(', ')' or '*'.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Backtracking over each '*' (3 choices) is exponential; memoise on (index, open count) for O(n^2).
 * 2. Instead of one open-count, track the whole range of counts the prefix could have.
 * 3. lo = min possible open count (never below 0), hi = max possible. If hi < 0 return false; at the end the answer is lo == 0.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java ValidParenthesisString.java
 */
public class ValidParenthesisString {

    // ================= YOUR SOLUTION =================
    static boolean checkValidString(String s) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", checkValidString("()"), true);
        check("Example 2", checkValidString("(*)"), true);
        check("Example 3", checkValidString("(*))"), true);
        check("Too many opens", checkValidString("(((*"), false);
        check("Star before open", checkValidString("*("), false);
        check("Wrong order", checkValidString(")("), false);
        check("Only stars", checkValidString("***"), true);
        check("Star closes later", checkValidString("(*()"), true);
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
