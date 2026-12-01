import java.util.*;

/**
 * Meeting Rooms                                         [Easy]
 * Category : Intervals
 * Pattern  : Sort by start time, then compare neighbouring intervals
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Each entry [start, end) of intervals is a meeting. Return true
 * if one person can attend every meeting, i.e. no two meetings
 * overlap. A meeting that ends exactly when another starts does
 * not overlap.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : intervals = [[0, 30], [5, 10], [15, 20]]
 *   Output: false
 *   Why   : [5,10] starts before [0,30] ends.
 *
 * Example 2
 *   Input : intervals = [[7, 10], [2, 4]]
 *   Output: true
 *   Why   : After sorting: [2,4] then [7,10], no overlap.
 *
 * Example 3
 *   Input : intervals = [[1, 5], [5, 8]]
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= intervals.length <= 10^4
 * intervals[i] = [start, end], 0 <= start < end <= 10^6
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: compare every pair of meetings for overlap, O(n^2).
 * 2. If the meetings are sorted by start, only neighbours can newly
 *    conflict.
 * 3. After sorting, return false as soon as intervals[i].start <
 *    intervals[i-1].end.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(1) extra (sort)
 *
 * Run: java MeetingRooms.java
 */
public class MeetingRooms {

    // ================= YOUR SOLUTION =================
    static boolean canAttendMeetings(int[][] intervals) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", canAttendMeetings(new int[][]{{0, 30}, {5, 10}, {15, 20}}), false);
        check("Example 2", canAttendMeetings(new int[][]{{7, 10}, {2, 4}}), true);
        check("Example 3", canAttendMeetings(new int[][]{{1, 5}, {5, 8}}), true);
        check("Edge 1", canAttendMeetings(new int[][]{{1, 5}, {4, 8}}), false);
        check("Edge 2", canAttendMeetings(new int[][]{}), true);
        check("Edge 3", canAttendMeetings(new int[][]{{3, 4}}), true);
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
