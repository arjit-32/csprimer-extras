import java.util.*;

/**
 * Evaluate Reverse Polish Notation                      [Medium]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Stack of operands; operators pop two values and push the result
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Evaluate an arithmetic expression given in Reverse Polish Notation
 * (postfix). Valid operators are + - * /. Division between integers
 * truncates toward zero. The expression is always valid and every
 * intermediate result fits in a 32-bit integer.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : tokens = ["2", "1", "+", "3", "*"]
 *   Output: 9
 *   Why   : (2 + 1) * 3
 *
 * Example 2
 *   Input : tokens = ["4", "13", "5", "/", "+"]
 *   Output: 6
 *   Why   : 4 + (13 / 5) = 4 + 2
 *
 * Example 3
 *   Input : tokens = ["10","6","9","3","+","-11","*","/","*","17","+","5","+"]
 *   Output: 22
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= tokens.length <= 10^4
 * Each token is an operator or an integer in [-200, 200].
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. In postfix, an operator always applies to the two most recent values.
 * 2. Keep a stack of numbers; when you see an operator, pop b then a, compute a op b, push it back.
 * 3. Mind the operand order for - and /, and note that Java's integer division already truncates toward zero.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java EvaluateReversePolishNotation.java
 */
public class EvaluateReversePolishNotation {

    // ================= YOUR SOLUTION =================
    static int evalRPN(String[] tokens) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", evalRPN(new String[]{"2", "1", "+", "3", "*"}), 9);
        check("Example 2", evalRPN(new String[]{"4", "13", "5", "/", "+"}), 6);
        check("Example 3", evalRPN(new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}), 22);
        check("Single number", evalRPN(new String[]{"5"}), 5);
        check("Truncate toward zero (negative)", evalRPN(new String[]{"-7", "2", "/"}), -3);
        check("Truncate toward zero (negative divisor)", evalRPN(new String[]{"7", "-3", "/"}), -2);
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
