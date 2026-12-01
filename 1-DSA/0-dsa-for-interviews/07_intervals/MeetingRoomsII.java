import java.util.*;

/**
 * Meeting Rooms II                                      [Medium]
 * Category : Intervals
 * Pattern  : Min-heap of end times (or sorted start/end sweep)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given meetings as [start, end) intervals, return the minimum
 * number of rooms needed so that every meeting gets a room and no
 * two overlapping meetings share one. A room freed at time t can
 * be reused by a meeting starting at t.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : intervals = [[0, 30], [5, 10], [15, 20]]
 *   Output: 2
 *   Why   : [0,30] overlaps both others; [5,10] and [15,20] can share a room.
 *
 * Example 2
 *   Input : intervals = [[7, 10], [2, 4]]
 *   Output: 1
 *
 * Example 3
 *   Input : intervals = [[1, 5], [5, 8]]
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= intervals.length <= 10^4
 * intervals[i] = [start, end], 0 <= start < end <= 10^6
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The answer is the maximum number of meetings happening at the same
 *    moment.
 * 2. Sort by start. Track the end times of rooms currently in use.
 * 3. Use a min-heap of end times: if the earliest end <= new start, reuse
 *    that room (pop), then push the new end. Heap size at the end is the
 *    answer.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(n)
 *
 * Run: java MeetingRoomsII.java
 */
public class MeetingRoomsII {

    // ================= YOUR SOLUTION =================
    static int minMeetingRooms(int[][] intervals) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}), 2);
        check("Example 2", minMeetingRooms(new int[][]{{7, 10}, {2, 4}}), 1);
        check("Example 3", minMeetingRooms(new int[][]{{1, 5}, {5, 8}}), 1);
        check("Edge 1", minMeetingRooms(new int[][]{{1, 10}, {2, 9}, {3, 8}}), 3);
        check("Edge 2", minMeetingRooms(new int[][]{{1, 4}, {2, 5}, {6, 8}, {7, 9}}), 2);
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
