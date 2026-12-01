import java.util.*;

/**
 * Majority Element-I                                    [Easy]
 * Category : Kadane's & Majority Vote
 * Pattern  : Boyer-Moore voting
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an array nums of size n, return the element that appears more
 * than n / 2 times. A majority element is guaranteed to exist.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [3, 2, 3]
 *   Output: 3
 *
 * Example 2
 *   Input : nums = [2, 2, 1, 1, 1, 2, 2]
 *   Output: 2
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 5 * 10^4
 * -10^9 <= nums[i] <= 10^9
 * A majority element always exists
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A HashMap of counts works in O(n) space.
 * 2. A majority element outnumbers all other values combined, so pairs of different values can cancel out.
 * 3. Boyer-Moore: keep a candidate and a counter; the survivor is the answer.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MajorityElementI.java
 */
public class MajorityElementI {

    // ================= YOUR SOLUTION =================
    static int majorityElement(int[] nums) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", majorityElement(new int[]{3, 2, 3}), 3);
        check("Example 2", majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}), 2);
        check("Single", majorityElement(new int[]{5}), 5);
        check("Negatives", majorityElement(new int[]{-1, -1, -1, 2, 3}), -1);
        check("Majority at the end", majorityElement(new int[]{1, 2, 3, 3, 3}), 3);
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
