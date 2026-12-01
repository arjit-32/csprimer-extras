import java.util.*;

/**
 * Single Number                                         [Easy]
 * Category : Greedy & Bit Manipulation
 * Pattern  : XOR cancels equal pairs (a ^ a = 0, a ^ 0 = a)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Every element of the array appears exactly twice except one element that
 * appears once. Find that single element using linear time and constant
 * extra space.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [2, 2, 1]
 *   Output: 1
 *
 * Example 2
 *   Input : nums = [4, 1, 2, 1, 2]
 *   Output: 4
 *
 * Example 3
 *   Input : nums = [1]
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 3 * 10^4 (odd length)
 * -3 * 10^4 <= nums[i] <= 3 * 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A hash map of counts works but uses O(n) extra space.
 * 2. Which bitwise operator turns two equal numbers into 0 and is commutative?
 * 3. XOR every element together; the pairs vanish and the lone value remains.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java SingleNumber.java
 */
public class SingleNumber {

    // ================= YOUR SOLUTION =================
    static int singleNumber(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", singleNumber(new int[]{2, 2, 1}), 1);
        check("Example 2", singleNumber(new int[]{4, 1, 2, 1, 2}), 4);
        check("Example 3", singleNumber(new int[]{1}), 1);
        check("Negatives", singleNumber(new int[]{-1, -1, -2}), -2);
        check("Zero is the single", singleNumber(new int[]{5, 0, 5}), 0);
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
