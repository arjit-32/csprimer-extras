import java.util.*;

/**
 * Burst Balloons                                        [Hard]
 * Category : Interval / Partition & Two-Player DP
 * Pattern  : Interval DP where k is the LAST balloon burst in (i, j)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You have balloons carrying the numbers in nums. Bursting balloon i earns
 * nums[left] * nums[i] * nums[right], where left and right are its current
 * neighbours. A neighbour outside the array counts as 1. Burst all
 * balloons in the best order and return the maximum coins collected.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [3, 1, 5, 8]
 *   Output: 167
 *   Why   : 3*1*5 + 3*5*8 + 1*3*8 + 1*8*1.
 *
 * Example 2
 *   Input : nums = [1, 5]
 *   Output: 10
 *   Why   : Burst 1 first (1*1*5 = 5), then 5 (1*5*1 = 5).
 *
 * Example 3
 *   Input : nums = [7]
 *   Output: 7
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 300
 * 0 <= nums[i] <= 100
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Choosing which balloon to burst FIRST splits the problem badly because neighbours change.
 * 2. Think in reverse: pick k as the LAST balloon burst between i and j; then its neighbours are the fixed boundaries i and j.
 * 3. Pad nums with 1 on both ends; dp[i][j] = max over k of dp[i][k] + dp[k][j] + a[i]*a[k]*a[j] (open interval).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^3)    Space: O(n^2)
 *
 * Run: java BurstBalloons.java
 */
public class BurstBalloons {

    // ================= YOUR SOLUTION =================
    static int maxCoins(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxCoins(new int[]{3, 1, 5, 8}), 167);
        check("Example 2", maxCoins(new int[]{1, 5}), 10);
        check("Example 3", maxCoins(new int[]{7}), 7);
        check("With zero", maxCoins(new int[]{0, 5}), 5);
        check("Four values", maxCoins(new int[]{9, 76, 64, 21}), 116718);
        check("Equal values", maxCoins(new int[]{2, 2, 2}), 14);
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
