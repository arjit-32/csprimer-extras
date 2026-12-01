import java.util.*;

/**
 * Best Time to Buy and Sell Stock                       [Easy]
 * Category : Sliding Window
 * Pattern  : Track the running minimum while scanning (one-pass window)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * prices[i] is a stock price on day i. Choose one day to buy and a
 * LATER day to sell to maximise profit, and return that profit. If
 * no profitable trade exists, return 0.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : prices = [7, 1, 5, 3, 6, 4]
 *   Output: 5
 *   Why   : Buy at 1, sell at 6: profit 5.
 *
 * Example 2
 *   Input : prices = [7, 6, 4, 3, 1]
 *   Output: 0
 *   Why   : Prices only fall, so no trade makes money.
 *
 * Example 3
 *   Input : prices = [2, 4, 1]
 *   Output: 2
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= prices.length <= 10^5
 * 0 <= prices[i] <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: try every (buy, sell) pair, O(n^2).
 * 2. For each day, the best buy is the lowest price seen so far.
 * 3. Scan once keeping minPrice and the best (price - minPrice) found.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java BestTimeToBuyAndSellStock.java
 */
public class BestTimeToBuyAndSellStock {

    // ================= YOUR SOLUTION =================
    static int maxProfit(int[] prices) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 5);
        check("Example 2", maxProfit(new int[]{7, 6, 4, 3, 1}), 0);
        check("Example 3", maxProfit(new int[]{2, 4, 1}), 2);
        check("Edge 1", maxProfit(new int[]{1}), 0);
        check("Edge 2", maxProfit(new int[]{3, 3, 3}), 0);
        check("Edge 3", maxProfit(new int[]{2, 1, 2, 0, 1}), 1);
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
