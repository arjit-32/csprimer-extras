import java.util.*;

/**
 * Majority Element-II                                   [Medium]
 * Category : Kadane's & Majority Vote
 * Pattern  : Extended Boyer-Moore (two candidates)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums of size n, return every value that appears
 * more than n / 3 times (integer division). The answer may be in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [3, 2, 3]
 *   Output: [3]
 *   Why   : 3 appears 2 > 3/3 = 1 times; 2 appears once.
 *
 * Example 2
 *   Input : nums = [1]
 *   Output: [1]
 *
 * Example 3
 *   Input : nums = [1, 2]
 *   Output: [1, 2]
 *   Why   : Both appear once, which is > 2/3 = 0.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 5 * 10^4
 * -10^9 <= nums[i] <= 10^9
 * Try to solve it in O(n) time and O(1) space
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A HashMap of counts is O(n) space.
 * 2. At most two values can appear more than n / 3 times.
 * 3. Boyer-Moore with two candidates and two counters, then a second pass to verify the counts.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MajorityElementII.java
 */
public class MajorityElementII {

    // ================= YOUR SOLUTION =================
    static List<Integer> majorityElement(int[] nums) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", sorted(majorityElement(new int[]{3, 2, 3})), List.of(3));
        check("Example 2", sorted(majorityElement(new int[]{1})), List.of(1));
        check("Example 3", sorted(majorityElement(new int[]{1, 2})), List.of(1, 2));
        check("None qualify", sorted(majorityElement(new int[]{1, 2, 3, 4, 5, 6})), List.of());
        check("Two qualify", sorted(majorityElement(new int[]{1, 1, 1, 3, 3, 2, 2, 2})), List.of(1, 2));
        check("Negatives", sorted(majorityElement(new int[]{-1, -1, -1, 0, 0, 5})), List.of(-1));
        summary();
    }

    // answer order is free, so sort before comparing
    static List<Integer> sorted(List<Integer> a) {
        List<Integer> c = new ArrayList<>(a);
        Collections.sort(c);
        return c;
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
