import java.util.*;

/**
 * Car Pooling                                           [Medium]
 * Category : Difference Array & Sweep Line
 * Pattern  : Difference array / sweep line over stops
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A car has `capacity` empty seats and only drives east. Each trip is
 * [passengers, from, to]: those passengers get in at `from` and out at
 * `to` (they are gone before anyone boarding at `to`). Return true if
 * all trips can be completed without ever exceeding capacity.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : trips = [[2, 1, 5], [3, 3, 7]], capacity = 4
 *   Output: false
 *   Why   : Between stops 3 and 5 there are 5 passengers.
 *
 * Example 2
 *   Input : trips = [[2, 1, 5], [3, 3, 7]], capacity = 5
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= trips.length <= 1000
 * 1 <= passengers <= 100
 * 0 <= from < to <= 1000
 * 1 <= capacity <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Simulating each stop and summing the active trips is O(stops * trips).
 * 2. Passengers change only at boarding (+) and drop-off (-) positions.
 * 3. Difference array over positions 0..1000, running sum, and fail as soon as it exceeds capacity.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n + maxStop)    Space: O(maxStop)
 *
 * Run: java CarPooling.java
 */
public class CarPooling {

    // ================= YOUR SOLUTION =================
    static boolean carPooling(int[][] trips, int capacity) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4), false);
        check("Example 2", carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 5), true);
        check("Drop-off before boarding", carPooling(new int[][]{{3, 2, 7}, {3, 7, 9}}, 3), true);
        check("Single over capacity", carPooling(new int[][]{{5, 0, 1}}, 4), false);
        check("Exactly full", carPooling(new int[][]{{2, 1, 5}, {3, 5, 7}, {2, 5, 6}}, 5), true);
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
