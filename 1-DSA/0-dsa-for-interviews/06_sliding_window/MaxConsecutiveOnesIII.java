import java.util.*;

/**
 * Max Consecutive Ones III                              [Medium]
 * Category : Sliding Window
 * Pattern  : Variable window containing at most k zeros
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * nums is a binary array. You may flip at most k zeros into ones.
 * Return the length of the longest run of consecutive ones you can
 * obtain.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2
 *   Output: 6
 *   Why   : Flip two of the zeros to form a run of 6 ones.
 *
 * Example 2
 *   Input : nums = [0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1], k = 3
 *   Output: 10
 *
 * Example 3
 *   Input : nums = [0, 0, 0], k = 0
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * nums[i] is 0 or 1
 * 0 <= k <= nums.length
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: for each start, extend while zeros used <= k, O(n^2).
 * 2. Rephrase: find the longest window containing at most k zeros.
 * 3. Expand right, counting zeros; while zeros > k, move left forward
 *    (decrement if nums[left] was 0).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MaxConsecutiveOnesIII.java
 */
public class MaxConsecutiveOnesIII {

    // ================= YOUR SOLUTION =================
    static int longestOnes(int[] nums, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", longestOnes(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2), 6);
        check("Example 2", longestOnes(new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}, 3), 10);
        check("Example 3", longestOnes(new int[]{0, 0, 0}, 0), 0);
        check("Edge 1", longestOnes(new int[]{1, 1}, 0), 2);
        check("Edge 2", longestOnes(new int[]{0, 0, 0}, 5), 3);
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
