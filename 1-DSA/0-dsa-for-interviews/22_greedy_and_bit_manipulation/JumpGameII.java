import java.util.*;

/**
 * Jump Game II                                          [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Greedy BFS by levels: expand the current jump window
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Same setup as Jump Game: nums[i] is the maximum jump length from index i.
 * The last index is guaranteed reachable. Return the minimum number of
 * jumps needed to get from index 0 to the last index.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [2, 3, 1, 1, 4]
 *   Output: 2
 *   Why   : 0 -> 1 -> 4.
 *
 * Example 2
 *   Input : nums = [2, 3, 0, 1, 4]
 *   Output: 2
 *
 * Example 3
 *   Input : nums = [0]
 *   Output: 0
 *   Why   : Already at the end.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^4
 * 0 <= nums[i] <= 1000
 * The end is always reachable.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. DP: dp[j] = min(dp[i] + 1) over i that can reach j gives O(n^2).
 * 2. Treat each jump as a BFS level: indices reachable with k jumps form a contiguous window.
 * 3. Track curEnd (end of the current window) and farthest; when i reaches curEnd, take a jump and set curEnd = farthest.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java JumpGameII.java
 */
public class JumpGameII {

    // ================= YOUR SOLUTION =================
    static int jump(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", jump(new int[]{2, 3, 1, 1, 4}), 2);
        check("Example 2", jump(new int[]{2, 3, 0, 1, 4}), 2);
        check("Example 3 (already there)", jump(new int[]{0}), 0);
        check("Unit steps", jump(new int[]{1, 1, 1, 1}), 3);
        check("One big jump", jump(new int[]{10, 1, 1, 1}), 1);
        check("Two elements", jump(new int[]{1, 0}), 1);
        check("Greedy pick", jump(new int[]{1, 2, 1, 1, 1}), 3);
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
