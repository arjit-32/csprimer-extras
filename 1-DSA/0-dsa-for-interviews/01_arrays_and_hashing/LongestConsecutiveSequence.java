import java.util.*;

/**
 * Longest Consecutive Sequence                          [Medium]
 * Category : Arrays & Hashing
 * Pattern  : HashSet; only start counting at sequence starts
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an unsorted integer array nums, return the length of the longest
 * run of consecutive integers (such as 5, 6, 7) that can be formed from
 * its values. The run does not need to be contiguous in the array.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [100, 4, 200, 1, 3, 2]
 *   Output: 4
 *   Why   : 1, 2, 3, 4 has length 4.
 *
 * Example 2
 *   Input : nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]
 *   Output: 9
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= nums.length <= 10^5
 * -10^9 <= nums[i] <= 10^9
 * Must run in O(n) time
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Sorting gives O(n log n); can you avoid sorting?
 * 2. Put every value in a set. A value x starts a run only if x - 1 is absent.
 * 3. From each run start, walk x+1, x+2, ... while present. Each element is walked once overall.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java LongestConsecutiveSequence.java
 */
public class LongestConsecutiveSequence {

    // ================= YOUR SOLUTION =================
    static int longestConsecutive(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}), 4);
        check("Example 2", longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9);
        check("Empty", longestConsecutive(new int[]{}), 0);
        check("Duplicates", longestConsecutive(new int[]{1, 2, 0, 1}), 3);
        check("Negatives", longestConsecutive(new int[]{-3, -2, -1, 5, 6}), 3);
        check("Single", longestConsecutive(new int[]{9}), 1);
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
