import java.util.*;

/**
 * Corporate Flight Bookings                             [Medium]
 * Category : Difference Array & Sweep Line
 * Pattern  : Difference array
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * There are n flights labelled 1..n. Each booking [first, last, seats]
 * reserves that many seats on every flight from first to last inclusive.
 * Return an array answer of length n where answer[i] is the total seats
 * reserved on flight i + 1.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : bookings = [[1, 2, 10], [2, 3, 20], [2, 5, 25]], n = 5
 *   Output: [10, 55, 45, 25, 25]
 *   Why   : Flight 2 gets 10 + 20 + 25 = 55.
 *
 * Example 2
 *   Input : bookings = [[1, 2, 10], [2, 2, 15]], n = 2
 *   Output: [10, 25]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= n <= 2 * 10^4
 * 1 <= bookings.length <= 2 * 10^4
 * 1 <= first <= last <= n
 * 1 <= seats <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Adding seats flight by flight for each booking is O(n * bookings).
 * 2. A booking adds seats at first and takes them back right after last.
 * 3. Difference array + one prefix-sum pass (watch the 1-based flight labels).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n + bookings)    Space: O(n)
 *
 * Run: java CorporateFlightBookings.java
 */
public class CorporateFlightBookings {

    // ================= YOUR SOLUTION =================
    static int[] corpFlightBookings(int[][] bookings, int n) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", corpFlightBookings(new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5), new int[]{10, 55, 45, 25, 25});
        check("Example 2", corpFlightBookings(new int[][]{{1, 2, 10}, {2, 2, 15}}, 2), new int[]{10, 25});
        check("Single flight", corpFlightBookings(new int[][]{{1, 1, 5}}, 1), new int[]{5});
        check("Last flight", corpFlightBookings(new int[][]{{3, 3, 9}, {1, 3, 1}}, 3), new int[]{1, 1, 10});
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
