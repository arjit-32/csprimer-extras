import java.util.*;

/**
 * Pow(x, n)                                             [Medium]
 * Category : Matrix & Grid Simulation
 * Pattern  : Fast exponentiation (binary exponentiation), handle negative n
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Implement x raised to the integer power n without using
 * Math.pow. n may be negative. Results are compared with a small
 * tolerance, so tiny floating-point error is fine.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : x = 2.0, n = 10
 *   Output: 1024.0
 *   Why   : 2^10 = 1024.
 *
 * Example 2
 *   Input : x = 2.1, n = 3
 *   Output: 9.261
 *   Why   : 2.1^3 = 9.261.
 *
 * Example 3
 *   Input : x = 2.0, n = -2
 *   Output: 0.25
 *   Why   : 2^-2 = 1/4.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * -100.0 < x < 100.0
 * -2^31 <= n <= 2^31 - 1
 * x is not 0 when n is negative
 * The result fits in a double (|result| <= 10^4 in the original tests)
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: multiply x by itself n times, O(n): too slow for n near
 *    2^31.
 * 2. x^n = (x^(n/2))^2 (times x if n is odd): halve the exponent each step.
 * 3. For negative n compute 1 / x^(-n). Careful: -n overflows int when n ==
 *    Integer.MIN_VALUE, so use a long.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log n)    Space: O(1) iterative, O(log n) recursive
 *
 * Run: java PowXN.java
 */
public class PowXN {

    // ================= YOUR SOLUTION =================
    static double myPow(double x, int n) {
        // TODO: write your solution here
        return 0.0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", approx(myPow(2.0, 10), 1024.0), 1024.0);
        check("Example 2", approx(myPow(2.1, 3), 9.261), 9.261);
        check("Example 3", approx(myPow(2.0, -2), 0.25), 0.25);
        check("Edge 1", approx(myPow(1.0, -2147483648), 1.0), 1.0);
        check("Edge 2", approx(myPow(2.0, -2147483648), 0.0), 0.0);
        check("Edge 3", approx(myPow(-1.0, 2147483647), -1.0), -1.0);
        check("Edge 4", approx(myPow(5.0, 0), 1.0), 1.0);
        summary();
    }

    // ---- helper: floating-point tolerance. Returns expected when close enough, else the actual value ----
    static double approx(double actual, double expected) {
        return Math.abs(actual - expected) <= 1e-5 * Math.max(1.0, Math.abs(expected)) ? expected : actual;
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
