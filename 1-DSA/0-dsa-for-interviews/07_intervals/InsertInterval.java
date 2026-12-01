import java.util.*;

/**
 * Insert Interval                                       [Medium]
 * Category : Intervals
 * Pattern  : Linear scan: copy before, merge overlapping, copy after
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * intervals is a list of non-overlapping intervals sorted by
 * start. Insert newInterval so the list stays sorted and
 * non-overlapping, merging any intervals it touches or overlaps.
 * Return the resulting list.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : intervals = [[1, 3], [6, 9]], newInterval = [2, 5]
 *   Output: [[1, 5], [6, 9]]
 *   Why   : [2,5] overlaps [1,3].
 *
 * Example 2
 *   Input : intervals = [[1, 2], [3, 5], [6, 7], [8, 10], [12, 16]], newInterval = [4, 8]
 *   Output: [[1, 2], [3, 10], [12, 16]]
 *   Why   : [4,8] overlaps [3,5], [6,7], [8,10] -> [3,10].
 *
 * Example 3
 *   Input : intervals = [], newInterval = [5, 7]
 *   Output: [[5, 7]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= intervals.length <= 10^4
 * intervals[i] = [start, end], 0 <= start <= end <= 10^5
 * intervals is sorted by start and has no overlaps
 * newInterval = [start, end], 0 <= start <= end <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: append the new interval, sort, then run the
 *    merge-intervals routine: O(n log n).
 * 2. The input is already sorted, so one pass is enough.
 * 3. Three phases: add all intervals ending before new starts; merge all
 *    that overlap (min start, max end); add the rest.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n) for the output
 *
 * Run: java InsertInterval.java
 */
public class InsertInterval {

    // ================= YOUR SOLUTION =================
    static int[][] insert(int[][] intervals, int[] newInterval) {
        // TODO: write your solution here
        return new int[0][];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", insert(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5}), new int[][]{{1, 5}, {6, 9}});
        check("Example 2", insert(new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[]{4, 8}), new int[][]{{1, 2}, {3, 10}, {12, 16}});
        check("Example 3", insert(new int[][]{}, new int[]{5, 7}), new int[][]{{5, 7}});
        check("Edge 1", insert(new int[][]{{1, 5}}, new int[]{2, 3}), new int[][]{{1, 5}});
        check("Edge 2", insert(new int[][]{{1, 5}}, new int[]{6, 8}), new int[][]{{1, 5}, {6, 8}});
        check("Edge 3", insert(new int[][]{{3, 5}, {12, 15}}, new int[]{6, 6}), new int[][]{{3, 5}, {6, 6}, {12, 15}});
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
