import java.util.*;

/**
 * Matrix Chain Multiplication                           [Hard]
 * Category : Interval / Partition & Two-Player DP
 * Pattern  : Interval DP: choose the split point k that minimises the multiplication cost
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You have a chain of matrices A1..An where matrix Ai has dimensions
 * dims[i-1] x dims[i] (so dims has n+1 entries). Multiplying a (p x q)
 * matrix by a (q x r) matrix costs p*q*r scalar multiplications. Choose
 * the parenthesisation that minimises the total cost and return that
 * minimum. With a single matrix the cost is 0.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : dims = [10, 20, 30]
 *   Output: 6000
 *   Why   : One product: 10 * 20 * 30.
 *
 * Example 2
 *   Input : dims = [40, 20, 30, 10, 30]
 *   Output: 26000
 *
 * Example 3
 *   Input : dims = [10, 20]
 *   Output: 0
 *   Why   : Only one matrix, nothing to multiply.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 2 <= dims.length <= 100
 * 1 <= dims[i] <= 500
 * The answer fits in a 32-bit signed integer.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Try every possible outermost split: (Ai..Ak) x (Ak+1..Aj). That is exponential without caching.
 * 2. Let dp[i][j] be the cheapest way to multiply matrices i..j; the final multiplication costs dims[i-1] * dims[k] * dims[j].
 * 3. Fill the table by increasing chain length: dp[i][j] = min over k of dp[i][k] + dp[k+1][j] + dims[i-1]*dims[k]*dims[j].
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^3)    Space: O(n^2)
 *
 * Run: java MatrixChainMultiplication.java
 */
public class MatrixChainMultiplication {

    // ================= YOUR SOLUTION =================
    static int matrixChainOrder(int[] dims) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", matrixChainOrder(new int[]{10, 20, 30}), 6000);
        check("Example 2", matrixChainOrder(new int[]{40, 20, 30, 10, 30}), 26000);
        check("Example 3 (one matrix)", matrixChainOrder(new int[]{10, 20}), 0);
        check("Four matrices", matrixChainOrder(new int[]{10, 20, 30, 40, 30}), 30000);
        check("Classic CLRS", matrixChainOrder(new int[]{5, 10, 3, 12, 5, 50, 6}), 2010);
        check("Unit dims", matrixChainOrder(new int[]{1, 1, 1, 1}), 2);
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
