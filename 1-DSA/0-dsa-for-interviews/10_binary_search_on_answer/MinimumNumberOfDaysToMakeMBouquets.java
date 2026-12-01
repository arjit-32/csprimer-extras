import java.util.*;

/**
 * Minimum Number of Days to Make m Bouquets             [Medium]
 * Category : Binary Search on Answer
 * Pattern  : Binary search the answer (day) with a consecutive-run feasibility check
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * bloomDay[i] is the day on which flower i blooms. A bouquet needs k
 * ADJACENT bloomed flowers, and each flower can be used in one bouquet
 * only. Return the earliest day on which m bouquets can be made, or -1 if
 * it is impossible.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : bloomDay = [1, 10, 3, 10, 2], m = 3, k = 1
 *   Output: 3
 *
 * Example 2
 *   Input : bloomDay = [1, 10, 3, 10, 2], m = 3, k = 2
 *   Output: -1
 *   Why   : 3 bouquets of 2 flowers need 6 flowers but only 5 exist.
 *
 * Example 3
 *   Input : bloomDay = [7, 7, 7, 7, 12, 7, 7], m = 2, k = 3
 *   Output: 12
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * bloomDay.length == n, 1 <= n <= 10^5
 * 1 <= bloomDay[i] <= 10^9
 * 1 <= m <= 10^6, 1 <= k <= n
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. If m * k > n it is impossible, return -1 right away (use long to avoid overflow).
 * 2. If bouquets are possible on day d, they are possible on any later day.
 * 3. Binary search d between min and max of bloomDay; scan counting runs of k bloomed flowers.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log(max bloomDay))    Space: O(1)
 *
 * Run: java MinimumNumberOfDaysToMakeMBouquets.java
 */
public class MinimumNumberOfDaysToMakeMBouquets {

    // ================= YOUR SOLUTION =================
    static int minDays(int[] bloomDay, int m, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minDays(new int[]{1, 10, 3, 10, 2}, 3, 1), 3);
        check("Example 2", minDays(new int[]{1, 10, 3, 10, 2}, 3, 2), -1);
        check("Example 3", minDays(new int[]{7, 7, 7, 7, 12, 7, 7}, 2, 3), 12);
        check("Interleaved", minDays(new int[]{1, 10, 2, 9, 3, 8, 4, 7, 5, 6}, 4, 2), 9);
        check("Single flower", minDays(new int[]{5}, 1, 1), 5);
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
