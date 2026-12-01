import java.util.*;

/**
 * Best Time to Buy and Sell Stock with Cooldown         [Medium]
 * Category : 1-D & State-Machine DP
 * Pattern  : State machine DP: hold / sold / rest
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * prices[i] is a stock's price on day i. You may trade as often as you
 * like, but you can hold at most one share, and after you SELL you must
 * wait one day (cooldown) before buying again. Return the maximum profit.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : prices = [1, 2, 3, 0, 2]
 *   Output: 3
 *   Why   : buy 1, sell 2, cooldown, buy 0, sell 2 -> 1 + 2.
 *
 * Example 2
 *   Input : prices = [1]
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= prices.length <= 5000
 * 0 <= prices[i] <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. On each day you are in one of three states: holding a share, just sold (cooling down), or resting with no share.
 * 2. Write transitions: hold = max(hold, rest - price); sold = hold + price; rest = max(rest, previous sold).
 * 3. Iterate once, updating the three values (using last day's values); answer = max(sold, rest) on the last day.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java BestTimeToBuyAndSellStockWithCooldown.java
 */
public class BestTimeToBuyAndSellStockWithCooldown {

    // ================= YOUR SOLUTION =================
    static int maxProfit(int[] prices) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxProfit(new int[]{1, 2, 3, 0, 2}), 3);
        check("Example 2", maxProfit(new int[]{1}), 0);
        check("Rising then dip", maxProfit(new int[]{6, 1, 3, 2, 4, 7}), 6);
        check("Monotonic up", maxProfit(new int[]{1, 2, 4}), 3);
        check("Monotonic down", maxProfit(new int[]{3, 2, 1}), 0);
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
