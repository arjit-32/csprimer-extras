import java.util.*;

/**
 * First Missing Positive                                [Hard]
 * Category : Arrays & Hashing
 * Pattern  : In-place index placement (cyclic sort)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an unsorted integer array nums, return the smallest positive
 * integer (1, 2, 3, ...) that does not appear in it. Aim for O(n) time
 * and O(1) extra space (you may modify the input).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 0]
 *   Output: 3
 *   Why   : 1 and 2 are present, 3 is missing.
 *
 * Example 2
 *   Input : nums = [3, 4, -1, 1]
 *   Output: 2
 *
 * Example 3
 *   Input : nums = [7, 8, 9, 11, 12]
 *   Output: 1
 *   Why   : 1 is missing.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * -2^31 <= nums[i] <= 2^31 - 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A HashSet and a counter from 1 upward works in O(n) time but O(n) space.
 * 2. The answer is always in the range 1..n+1, so values outside 1..n can be ignored.
 * 3. Place each value v in 1..n at index v - 1 by swapping; then the first index i with nums[i] != i + 1 gives the answer.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java FirstMissingPositive.java
 */
public class FirstMissingPositive {

    // ================= YOUR SOLUTION =================
    static int firstMissingPositive(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", firstMissingPositive(new int[]{1, 2, 0}), 3);
        check("Example 2", firstMissingPositive(new int[]{3, 4, -1, 1}), 2);
        check("Example 3", firstMissingPositive(new int[]{7, 8, 9, 11, 12}), 1);
        check("Complete run", firstMissingPositive(new int[]{1, 2, 3}), 4);
        check("Duplicates", firstMissingPositive(new int[]{1, 1, 2, 2}), 3);
        check("Single one", firstMissingPositive(new int[]{1}), 2);
        check("Big values", firstMissingPositive(new int[]{2147483647, 1, 2}), 3);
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
