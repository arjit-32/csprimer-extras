import java.util.*;

/**
 * K Closest Points to Origin                            [Medium]
 * Category : Heap / Priority Queue
 * Pattern  : Max-heap of size k (or quickselect) on squared distance
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an array of 2D points and an integer k, return the k points
 * closest to the origin (0, 0) by Euclidean distance. The answer may
 * be returned in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : points = [[1, 3], [-2, 2]], k = 1
 *   Output: [[-2, 2]]
 *   Why   : dist^2: 10 vs 8.
 *
 * Example 2
 *   Input : points = [[3, 3], [5, -1], [-2, 4]], k = 2
 *   Output: [[3, 3], [-2, 4]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= k <= points.length <= 10^4
 * -10^4 <= x, y <= 10^4
 * The answer is unique apart from ordering
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Square roots are unnecessary: compare x*x + y*y.
 * 2. Sort everything: O(n log n). Can you avoid sorting all points?
 * 3. Keep a MAX-heap of size k keyed by distance, evicting the farthest. Quickselect gives O(n) average.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log k)    Space: O(k)
 *
 * Run: java KClosestPointsToOrigin.java
 */
public class KClosestPointsToOrigin {

    // ================= YOUR SOLUTION =================
    static int[][] kClosest(int[][] points, int k) {
        // TODO: write your solution here
        return new int[0][];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(kClosest(new int[][]{{1, 3}, {-2, 2}}, 1)), normalize(new int[][]{{-2, 2}}));
        check("Example 2", normalize(kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2)), normalize(new int[][]{{-2, 4}, {3, 3}}));
        check("Mixed distances", normalize(kClosest(new int[][]{{1, 0}, {0, 2}, {3, 4}, {-5, 0}, {2, 2}}, 3)), normalize(new int[][]{{0, 2}, {1, 0}, {2, 2}}));
        check("k equals n", normalize(kClosest(new int[][]{{0, 1}, {1, 0}}, 2)), normalize(new int[][]{{0, 1}, {1, 0}}));
        check("Single point", normalize(kClosest(new int[][]{{1, 1}}, 1)), normalize(new int[][]{{1, 1}}));
        summary();
    }

    // ---- helper: order of the returned points is irrelevant, so sort them before comparing ----
    static int[][] normalize(int[][] a) {
        int[][] c = new int[a.length][];
        for (int i = 0; i < a.length; i++) c[i] = a[i].clone();
        Arrays.sort(c, (x, y) -> x[0] != y[0] ? Integer.compare(x[0], y[0]) : Integer.compare(x[1], y[1]));
        return c;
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
