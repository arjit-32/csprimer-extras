import java.util.*;

/**
 * Merge Intervals                                       [Medium]
 * Category : Intervals
 * Pattern  : Sort by start, extend the last merged interval
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a list of intervals [start, end], merge every group of
 * overlapping intervals (touching endpoints count as overlapping)
 * and return the non-overlapping result sorted by start.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]
 *   Output: [[1, 6], [8, 10], [15, 18]]
 *   Why   : [1,3] and [2,6] overlap -> [1,6].
 *
 * Example 2
 *   Input : intervals = [[1, 4], [4, 5]]
 *   Output: [[1, 5]]
 *   Why   : Touching at 4 counts as overlapping.
 *
 * Example 3
 *   Input : intervals = [[1, 4], [0, 4]]
 *   Output: [[0, 4]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= intervals.length <= 10^4
 * intervals[i] = [start, end], 0 <= start <= end <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: repeatedly merge any overlapping pair until none remain:
 *    O(n^2).
 * 2. Sorting by start puts overlapping intervals next to each other.
 * 3. Walk the sorted list; if the current start <= last merged end, set
 *    last end = max(last end, current end); otherwise start a new interval.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(n)
 *
 * Run: java MergeIntervals.java
 */
public class MergeIntervals {

    // ================= YOUR SOLUTION =================
    static int[][] merge(int[][] intervals) {
        // TODO: write your solution here
        return new int[0][];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}), new int[][]{{1, 6}, {8, 10}, {15, 18}});
        check("Example 2", merge(new int[][]{{1, 4}, {4, 5}}), new int[][]{{1, 5}});
        check("Example 3", merge(new int[][]{{1, 4}, {0, 4}}), new int[][]{{0, 4}});
        check("Edge 1", merge(new int[][]{{1, 10}, {2, 3}, {4, 5}}), new int[][]{{1, 10}});
        check("Edge 2", merge(new int[][]{{5, 6}}), new int[][]{{5, 6}});
        check("Edge 3", merge(new int[][]{{8, 9}, {1, 2}, {2, 4}}), new int[][]{{1, 4}, {8, 9}});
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
