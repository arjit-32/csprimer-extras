import java.util.*;

/**
 * House Robber II                                       [Medium]
 * Category : 1-D & State-Machine DP
 * Pattern  : Reduce a circle to two linear House Robber runs
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Same as House Robber, but the houses form a circle: the first and the
 * last house are neighbours, so you cannot rob both. Return the maximum
 * amount you can rob.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [2, 3, 2]
 *   Output: 3
 *   Why   : houses 0 and 2 are adjacent in the circle; rob house 1.
 *
 * Example 2
 *   Input : nums = [1, 2, 3, 1]
 *   Output: 4
 *
 * Example 3
 *   Input : nums = [1, 2, 3]
 *   Output: 3
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 100
 * 0 <= nums[i] <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The only new rule: house 0 and house n-1 cannot both be robbed.
 * 2. So at least one of them is skipped: solve the problem on nums[0..n-2] and on nums[1..n-1].
 * 3. Answer = max of the two linear House Robber results (careful with n == 1).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java HouseRobberII.java
 */
public class HouseRobberII {

    // ================= YOUR SOLUTION =================
    static int rob(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", rob(new int[]{2, 3, 2}), 3);
        check("Example 2", rob(new int[]{1, 2, 3, 1}), 4);
        check("Example 3", rob(new int[]{1, 2, 3}), 3);
        check("Single house", rob(new int[]{5}), 5);
        check("Two houses", rob(new int[]{1, 2}), 2);
        check("Longer", rob(new int[]{2, 7, 9, 3, 1}), 11);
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
