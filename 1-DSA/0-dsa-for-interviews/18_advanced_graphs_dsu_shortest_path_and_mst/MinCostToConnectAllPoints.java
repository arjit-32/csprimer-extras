import java.util.*;

/**
 * Min Cost to Connect All Points                        [Medium]
 * Category : Advanced Graphs (DSU, Shortest Path & MST)
 * Pattern  : Minimum spanning tree (Prim's or Kruskal's) on a complete graph
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given points on a 2D plane, connect all of them so that there is
 * exactly one simple path between any two points, minimising the total
 * cost. The cost of connecting two points is their Manhattan distance
 * |x1 - x2| + |y1 - y2|. Return the minimum total cost.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
 *   Output: 20
 *
 * Example 2
 *   Input : points = [[3,12],[-2,5],[-4,1]]
 *   Output: 18
 *
 * Example 3
 *   Input : points = [[0,0]]
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= points.length <= 1000
 * -10^6 <= xi, yi <= 10^6
 * All points are distinct
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. "Connect everything with minimum total edge weight" is a minimum spanning tree.
 * 2. Every pair of points is an edge (dense graph, up to ~500k edges).
 * 3. Prim's with a heap or O(n^2) array, or Kruskal's with Union-Find over sorted edges.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2) with array Prim (or O(n^2 log n))    Space: O(n)
 *
 * Run: java MinCostToConnectAllPoints.java
 */
public class MinCostToConnectAllPoints {

    // ================= YOUR SOLUTION =================
    static int minCostConnectPoints(int[][] points) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minCostConnectPoints(new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}), 20);
        check("Example 2", minCostConnectPoints(new int[][]{{3, 12}, {-2, 5}, {-4, 1}}), 18);
        check("Example 3", minCostConnectPoints(new int[][]{{0, 0}}), 0);
        check("Two points", minCostConnectPoints(new int[][]{{0, 0}, {1, 1}}), 2);
        check("Collinear", minCostConnectPoints(new int[][]{{0, 0}, {0, 1}, {0, 2}, {0, 3}}), 3);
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
