import java.util.*;

/**
 * Valid Parentheses                                     [Easy]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Stack of opening brackets matched against closing ones
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a string made only of the characters ( ) [ ] { }, decide whether
 * it is valid: every opening bracket is closed by the same type of bracket,
 * and brackets are closed in the correct order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "()[]{}"
 *   Output: true
 *
 * Example 2
 *   Input : s = "(]"
 *   Output: false
 *
 * Example 3
 *   Input : s = "([)]"
 *   Output: false
 *   Why   : the square bracket is closed before the parenthesis opened inside it.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 10^4
 * s consists only of '()[]{}'.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The most recently opened bracket must be the first one closed.
 * 2. That "last in, first out" behaviour is exactly a stack.
 * 3. Push openers; on a closer, the stack must be non-empty with the matching opener on top. At the end the stack must be empty.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java ValidParentheses.java
 */
public class ValidParentheses {

    // ================= YOUR SOLUTION =================
    static boolean isValid(String s) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isValid("()[]{}"), true);
        check("Example 2", isValid("(]"), false);
        check("Example 3", isValid("([)]"), false);
        check("Nested", isValid("{[]}"), true);
        check("Only opener", isValid("("), false);
        check("Only closer", isValid("]"), false);
        check("Unclosed tail", isValid("(()"), false);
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
