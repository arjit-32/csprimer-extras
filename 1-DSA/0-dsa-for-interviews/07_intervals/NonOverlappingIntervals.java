import java.util.*;

/**
 * Non-overlapping Intervals                             [Medium]
 * Category : Intervals
 * Pattern  : Greedy: sort by end time, keep the earliest finisher
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the minimum number of intervals you must remove so that
 * the remaining ones do not overlap. Intervals that merely touch
 * ([1,2] and [2,3]) are not overlapping.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : intervals = [[1, 2], [2, 3], [3, 4], [1, 3]]
 *   Output: 1
 *   Why   : Remove [1,3] and the rest do not overlap.
 *
 * Example 2
 *   Input : intervals = [[1, 2], [1, 2], [1, 2]]
 *   Output: 2
 *   Why   : Keep one copy, remove two.
 *
 * Example 3
 *   Input : intervals = [[1, 2], [2, 3]]
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= intervals.length <= 10^5
 * intervals[i] = [start, end], -5 * 10^4 <= start < end <= 5 * 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Equivalent: keep the maximum number of non-overlapping intervals;
 *    answer = n - kept.
 * 2. Which interval should you always keep first when choosing greedily?
 * 3. Sort by end time; keep an interval if its start >= last kept end,
 *    otherwise count a removal.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(1) extra (sort)
 *
 * Run: java NonOverlappingIntervals.java
 */
public class NonOverlappingIntervals {

    // ================= YOUR SOLUTION =================
    static int eraseOverlapIntervals(int[][] intervals) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}), 1);
        check("Example 2", eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}}), 2);
        check("Example 3", eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}}), 0);
        check("Edge 1", eraseOverlapIntervals(new int[][]{{1, 100}, {11, 22}, {1, 11}, {2, 12}}), 2);
        check("Edge 2", eraseOverlapIntervals(new int[][]{{0, 2}, {1, 3}, {2, 4}, {3, 5}, {4, 6}}), 2);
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
