import java.util.*;

/**
 * Coin Change II                                        [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : Unbounded knapsack counting combinations (coins in the OUTER loop)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given coin denominations (unlimited supply of each) and a target amount,
 * return the number of distinct combinations that sum to the amount.
 * Order does not matter: 1+2 and 2+1 count once. Return 0 if impossible.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : amount = 5, coins = [1, 2, 5]
 *   Output: 4
 *   Why   : 5; 2+2+1; 2+1+1+1; 1+1+1+1+1.
 *
 * Example 2
 *   Input : amount = 3, coins = [2]
 *   Output: 0
 *
 * Example 3
 *   Input : amount = 10, coins = [10]
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= coins.length <= 300
 * 1 <= coins[i] <= 5000 (distinct)
 * 0 <= amount <= 5000
 * The answer fits in a 32-bit signed integer.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Counting orderings (permutations) is a different problem; here each multiset counts once.
 * 2. dp[a] = number of ways to make a. Process one coin type at a time so that order is fixed.
 * 3. For each coin c, for a from c up to amount: dp[a] += dp[a - c], with dp[0] = 1.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(amount * coins)    Space: O(amount)
 *
 * Run: java CoinChangeII.java
 */
public class CoinChangeII {

    // ================= YOUR SOLUTION =================
    static int change(int amount, int[] coins) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", change(5, new int[]{1, 2, 5}), 4);
        check("Example 2", change(3, new int[]{2}), 0);
        check("Example 3", change(10, new int[]{10}), 1);
        check("Amount zero", change(0, new int[]{7}), 1);
        check("Large", change(500, new int[]{3, 5, 7, 8, 9, 10, 11}), 35502874);
        check("Unit coin only", change(7, new int[]{1}), 1);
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
