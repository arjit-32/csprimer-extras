import java.util.*;

/**
 * Jump Game                                             [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Greedy: track the farthest index reachable so far
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You start at index 0 of an array. nums[i] is the maximum jump length from
 * index i. Return true if you can reach the last index.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [2, 3, 1, 1, 4]
 *   Output: true
 *   Why   : Jump 1 step, then 3 steps to the end.
 *
 * Example 2
 *   Input : nums = [3, 2, 1, 0, 4]
 *   Output: false
 *   Why   : Every route gets stuck at index 3 (value 0).
 *
 * Example 3
 *   Input : nums = [0]
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^4
 * 0 <= nums[i] <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Recursion / DP over 'can I reach the end from index i' works but is O(n^2).
 * 2. You never need to know HOW you reach an index, only whether it is reachable.
 * 3. Sweep left to right keeping maxReach; if i exceeds maxReach you are stuck.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java JumpGame.java
 */
public class JumpGame {

    // ================= YOUR SOLUTION =================
    static boolean canJump(int[] nums) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", canJump(new int[]{2, 3, 1, 1, 4}), true);
        check("Example 2", canJump(new int[]{3, 2, 1, 0, 4}), false);
        check("Example 3", canJump(new int[]{0}), true);
        check("Blocked at start", canJump(new int[]{0, 1}), false);
        check("Exact landing", canJump(new int[]{2, 0, 0}), true);
        check("Overshoot is fine", canJump(new int[]{5, 0, 0, 0}), true);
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
