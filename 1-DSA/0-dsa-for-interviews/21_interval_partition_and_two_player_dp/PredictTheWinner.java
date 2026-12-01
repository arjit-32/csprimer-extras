import java.util.*;

/**
 * Predict the Winner (Stone Game)                       [Medium]
 * Category : Interval / Partition & Two-Player DP
 * Pattern  : Interval DP with score difference: f(i, j) = best (mine - theirs) on nums[i..j]
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Two players take turns; on each turn a player removes either the first or
 * the last number of the array and adds it to their own score. Player 1
 * moves first and both play optimally. Return true if Player 1 finishes
 * with a score >= Player 2 (a tie counts as a win for Player 1).
 * (Related: the classic 'Stone Game' is the even-length special case.)
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 5, 2]
 *   Output: false
 *   Why   : Whatever P1 takes, P2 grabs the 5: P1 ends with 3, P2 with 5.
 *
 * Example 2
 *   Input : nums = [1, 5, 233, 7]
 *   Output: true
 *   Why   : P1 takes 1, P2 must expose 233 or 7, P1 then takes 233.
 *
 * Example 3
 *   Input : nums = [3]
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 20
 * 0 <= nums[i] <= 10^7
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Recursion over the remaining range [i, j]: try the left end or the right end for the current player.
 * 2. Define f(i, j) as the maximum lead (current player's score minus opponent's) obtainable from nums[i..j]; the opponent's turn flips the sign.
 * 3. f(i, j) = max(nums[i] - f(i+1, j), nums[j] - f(i, j-1)). Player 1 wins when f(0, n-1) >= 0.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2)    Space: O(n^2), or O(n) with a 1-D table
 *
 * Run: java PredictTheWinner.java
 */
public class PredictTheWinner {

    // ================= YOUR SOLUTION =================
    static boolean predictTheWinner(int[] nums) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", predictTheWinner(new int[]{1, 5, 2}), false);
        check("Example 2", predictTheWinner(new int[]{1, 5, 233, 7}), true);
        check("Example 3", predictTheWinner(new int[]{3}), true);
        check("Tie", predictTheWinner(new int[]{1, 1}), true);
        check("Even length", predictTheWinner(new int[]{2, 4, 55, 6, 8}), false);
        check("Zeros", predictTheWinner(new int[]{0, 0, 0}), true);
        check("Close game", predictTheWinner(new int[]{4, 7, 2, 9, 5, 2}), true);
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
