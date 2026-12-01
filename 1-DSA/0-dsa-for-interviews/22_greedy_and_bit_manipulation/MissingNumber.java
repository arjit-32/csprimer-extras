import java.util.*;

/**
 * Missing Number                                        [Easy]
 * Category : Greedy & Bit Manipulation
 * Pattern  : XOR (or sum formula) against the full range 0..n
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * An array of n distinct numbers is drawn from the range 0..n inclusive, so
 * exactly one number of that range is absent. Return the missing number.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [3, 0, 1]
 *   Output: 2
 *   Why   : n = 3, the range is 0..3; 2 is absent.
 *
 * Example 2
 *   Input : nums = [0, 1]
 *   Output: 2
 *
 * Example 3
 *   Input : nums = [9, 6, 4, 2, 3, 5, 7, 0, 1]
 *   Output: 8
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == nums.length
 * 1 <= n <= 10^4
 * 0 <= nums[i] <= n, all distinct
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Sorting or a HashSet finds it, but can you use O(1) extra space and O(n) time?
 * 2. The expected sum of 0..n is n*(n+1)/2.
 * 3. Alternatively XOR every index and every value together; everything cancels except the missing number.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MissingNumber.java
 */
public class MissingNumber {

    // ================= YOUR SOLUTION =================
    static int missingNumber(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", missingNumber(new int[]{3, 0, 1}), 2);
        check("Example 2", missingNumber(new int[]{0, 1}), 2);
        check("Example 3", missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}), 8);
        check("Single zero", missingNumber(new int[]{0}), 1);
        check("Single one", missingNumber(new int[]{1}), 0);
        check("Zero missing", missingNumber(new int[]{1, 2, 3}), 0);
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
