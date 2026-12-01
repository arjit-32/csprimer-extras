import java.util.*;

/**
 * Coin Change                                           [Medium]
 * Category : Knapsack, LIS & 2-D String/Grid DP
 * Pattern  : Unbounded knapsack: dp[amount] = min over coins of dp[amount - coin] + 1
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You are given coin denominations (each usable any number of times) and a
 * target amount. Return the fewest coins whose values sum exactly to the
 * amount, or -1 if it cannot be formed. An amount of 0 needs 0 coins.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : coins = [1, 2, 5], amount = 11
 *   Output: 3
 *   Why   : 5 + 5 + 1.
 *
 * Example 2
 *   Input : coins = [2], amount = 3
 *   Output: -1
 *   Why   : Odd amounts are impossible with only 2s.
 *
 * Example 3
 *   Input : coins = [1], amount = 0
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= coins.length <= 12
 * 1 <= coins[i] <= 2^31 - 1 (distinct)
 * 0 <= amount <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Greedy (largest coin first) fails, e.g. coins [1,3,4], amount 6. Brute-force recursion is exponential.
 * 2. Let dp[a] be the fewest coins for amount a; it depends on dp[a - c] for each coin c.
 * 3. Bottom-up unbounded knapsack, or top-down recursion with memoisation.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(amount * coins)    Space: O(amount)
 *
 * Run: java CoinChange.java
 */
public class CoinChange {

    // ================= YOUR SOLUTION =================
    static int coinChange(int[] coins, int amount) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", coinChange(new int[]{1, 2, 5}, 11), 3);
        check("Example 2", coinChange(new int[]{2}, 3), -1);
        check("Example 3 (amount 0)", coinChange(new int[]{1}, 0), 0);
        check("Greedy trap", coinChange(new int[]{1, 3, 4}, 6), 2);
        check("Large", coinChange(new int[]{186, 419, 83, 408}, 6249), 20);
        check("Mixed", coinChange(new int[]{2, 5, 10, 1}, 27), 4);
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
