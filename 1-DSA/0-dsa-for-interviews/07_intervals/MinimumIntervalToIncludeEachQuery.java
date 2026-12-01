import java.util.*;

/**
 * Minimum Interval to Include Each Query                [Hard]
 * Category : Intervals
 * Pattern  : Sort queries + sweep, min-heap keyed by interval size
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Interval [l, r] has size r - l + 1. For each query value q, find
 * the size of the smallest interval that contains q (l <= q <= r),
 * or -1 if no interval contains it. Return the answers in the
 * original query order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : intervals = [[1, 4], [2, 4], [3, 6], [4, 4]], queries = [2, 3, 4, 5]
 *   Output: [3, 3, 1, 4]
 *   Why   : q=2 -> [2,4] (size 3); q=3 -> [2,4] (3); q=4 -> [4,4] (1); q=5 -> [3,6] (4).
 *
 * Example 2
 *   Input : intervals = [[2, 3], [2, 5], [1, 8], [20, 25]], queries = [2, 19, 5, 22]
 *   Output: [2, -1, 4, 6]
 *   Why   : q=19 is covered by no interval.
 *
 * Example 3
 *   Input : intervals = [[1, 1]], queries = [1]
 *   Output: [1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= intervals.length <= 10^5
 * 1 <= queries.length <= 10^5
 * intervals[i] = [l, r], 1 <= l <= r <= 10^7
 * 1 <= queries[j] <= 10^7
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: for every query scan all intervals, O(n * q).
 * 2. Process queries in ascending order so intervals can be added once and
 *    never revisited.
 * 3. Sort intervals by start; for each query push intervals with start <= q
 *    into a min-heap of (size, end); pop tops whose end < q; the top is the
 *    answer. Remember original query indices.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O((n + q) log(n + q))    Space: O(n + q)
 *
 * Run: java MinimumIntervalToIncludeEachQuery.java
 */
public class MinimumIntervalToIncludeEachQuery {

    // ================= YOUR SOLUTION =================
    static int[] minInterval(int[][] intervals, int[] queries) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minInterval(new int[][]{{1, 4}, {2, 4}, {3, 6}, {4, 4}}, new int[]{2, 3, 4, 5}), new int[]{3, 3, 1, 4});
        check("Example 2", minInterval(new int[][]{{2, 3}, {2, 5}, {1, 8}, {20, 25}}, new int[]{2, 19, 5, 22}), new int[]{2, -1, 4, 6});
        check("Example 3", minInterval(new int[][]{{1, 1}}, new int[]{1}), new int[]{1});
        check("Edge 1", minInterval(new int[][]{{5, 10}}, new int[]{1, 11, 7}), new int[]{-1, -1, 6});
        check("Edge 2", minInterval(new int[][]{{1, 10}, {3, 4}}, new int[]{4, 3, 10, 0}), new int[]{2, 2, 10, -1});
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
