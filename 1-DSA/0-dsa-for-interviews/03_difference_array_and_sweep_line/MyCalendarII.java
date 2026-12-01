import java.util.*;

/**
 * My Calendar II                                        [Medium]
 * Category : Difference Array & Sweep Line
 * Pattern  : Sweep line / overlap tracking (booking counts per time point)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Implement a calendar class MyCalendarTwo with book(start, end), which
 * tries to add the half-open event [start, end). Accept it (return true)
 * unless it would create a TRIPLE booking, i.e. some moment covered by
 * three events. Double bookings are fine. A rejected event is not stored.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : book(10,20) book(50,60) book(10,40) book(5,15) book(5,10) book(25,55)
 *   Output: true true true false true true
 *   Why   : book(5,15) would overlap [10,20) and [10,40) -> triple at 10..15.
 *
 * Example 2
 *   Input : book(40,50) book(15,18) book(18,25)
 *   Output: continuing the same calendar: true false false
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= start < end <= 10^9
 * At most 1000 calls to book
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Keep all events; for a new one, count how many existing events cover each point.
 * 2. Only double-booked regions matter: keep a list of overlaps, reject if the new event hits any of them.
 * 3. Alternative: a TreeMap of +1/-1 boundaries and a sweep to find the max overlap.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n) per book    Space: O(n)
 *
 * Run: java MyCalendarII.java
 */
public class MyCalendarII {

    // ================= YOUR SOLUTION =================
    static class MyCalendarTwo {
        MyCalendarTwo() {
            // TODO: write your solution here
        }

        boolean book(int start, int end) {
            // TODO: write your solution here
            return false;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        MyCalendarTwo cal = new MyCalendarTwo();
        // each row: {start, end}
        int[][] ops = {{10, 20}, {50, 60}, {10, 40}, {5, 15}, {5, 10}, {25, 55}, {40, 50}, {15, 18}, {18, 25}};
        boolean[] expected = {true, true, true, false, true, true, true, false, false};
        for (int i = 0; i < ops.length; i++) {
            check("book(" + ops[i][0] + ", " + ops[i][1] + ")", cal.book(ops[i][0], ops[i][1]), expected[i]);
        }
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
