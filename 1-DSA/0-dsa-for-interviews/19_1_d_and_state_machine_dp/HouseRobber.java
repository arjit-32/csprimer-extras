import java.util.*;

/**
 * House Robber                                          [Medium]
 * Category : 1-D & State-Machine DP
 * Pattern  : 1-D DP: take or skip each house (no two adjacent)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Houses stand in a row, house i holding nums[i] money. You cannot rob
 * two adjacent houses. Return the maximum amount you can rob.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 3, 1]
 *   Output: 4
 *   Why   : rob house 0 and 2 (1 + 3).
 *
 * Example 2
 *   Input : nums = [2, 7, 9, 3, 1]
 *   Output: 12
 *   Why   : 2 + 9 + 1.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 100
 * 0 <= nums[i] <= 400
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. For each house you either rob it (then skip the previous one) or skip it.
 * 2. best(i) = max(best(i-1), best(i-2) + nums[i]).
 * 3. Only the last two values matter, so keep two variables.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java HouseRobber.java
 */
public class HouseRobber {

    // ================= YOUR SOLUTION =================
    static int rob(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", rob(new int[]{1, 2, 3, 1}), 4);
        check("Example 2", rob(new int[]{2, 7, 9, 3, 1}), 12);
        check("Single house", rob(new int[]{5}), 5);
        check("Two houses", rob(new int[]{2, 1}), 2);
        check("All zero", rob(new int[]{0}), 0);
        check("Take the ends", rob(new int[]{2, 1, 1, 2}), 4);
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
