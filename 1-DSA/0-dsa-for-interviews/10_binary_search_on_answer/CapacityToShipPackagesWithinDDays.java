import java.util.*;

/**
 * Capacity To Ship Packages Within D Days               [Medium]
 * Category : Binary Search on Answer
 * Pattern  : Binary search the answer (capacity) with a greedy feasibility check
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Packages with the given weights must be shipped in the listed order,
 * one ship load per day. Each day you load packages in order until the next
 * one would exceed the ship capacity. Return the smallest capacity that
 * lets all packages ship within the given number of days.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : weights = [1,2,3,4,5,6,7,8,9,10], days = 5
 *   Output: 15
 *   Why   : [1..5] [6,7] [8] [9] [10] with capacity 15.
 *
 * Example 2
 *   Input : weights = [3, 2, 2, 4, 1, 4], days = 3
 *   Output: 6
 *
 * Example 3
 *   Input : weights = [1, 2, 3, 1, 1], days = 4
 *   Output: 3
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= days <= weights.length <= 5 * 10^4
 * 1 <= weights[i] <= 500
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Capacity must be at least max(weights) and at most sum(weights).
 * 2. A larger capacity never needs more days, so feasibility is monotonic.
 * 3. Binary search capacity; for each candidate, greedily count the days needed.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log(sum))    Space: O(1)
 *
 * Run: java CapacityToShipPackagesWithinDDays.java
 */
public class CapacityToShipPackagesWithinDDays {

    // ================= YOUR SOLUTION =================
    static int shipWithinDays(int[] weights, int days) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5), 15);
        check("Example 2", shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3), 6);
        check("Example 3", shipWithinDays(new int[]{1, 2, 3, 1, 1}, 4), 3);
        check("Single package", shipWithinDays(new int[]{5}, 1), 5);
        check("One package per day", shipWithinDays(new int[]{1, 2, 3}, 3), 3);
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
