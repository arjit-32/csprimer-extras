import java.util.*;

/**
 * Network Delay Time                                    [Medium]
 * Category : Advanced Graphs (DSU, Shortest Path & MST)
 * Pattern  : Dijkstra's single-source shortest path with a min-heap
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A network has n nodes labelled 1..n. Each entry times[i] = [u, v, w]
 * is a directed edge: a signal travels from u to v in w time units. A
 * signal is sent from node k. Return the minimum time for all n nodes to
 * receive it, or -1 if some node can never be reached.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
 *   Output: 2
 *   Why   : node 4 is reached via 2 -> 3 -> 4 in 1 + 1 time.
 *
 * Example 2
 *   Input : times = [[1,2,1]], n = 2, k = 1
 *   Output: 1
 *
 * Example 3
 *   Input : times = [[1,2,1]], n = 2, k = 2
 *   Output: -1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= k <= n <= 100
 * 1 <= times.length <= 6000
 * 0 <= w <= 100; all (u, v) pairs are unique
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The answer is the largest of the shortest distances from k to every node.
 * 2. Edge weights are non-negative, so plain BFS is not enough but Dijkstra works.
 * 3. Min-heap of (distance, node); skip stale entries; if some node is never settled, return -1.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(E log V)    Space: O(V + E)
 *
 * Run: java NetworkDelayTime.java
 */
public class NetworkDelayTime {

    // ================= YOUR SOLUTION =================
    static int networkDelayTime(int[][] times, int n, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", networkDelayTime(new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2), 2);
        check("Example 2", networkDelayTime(new int[][]{{1, 2, 1}}, 2, 1), 1);
        check("Example 3", networkDelayTime(new int[][]{{1, 2, 1}}, 2, 2), -1);
        check("Single node", networkDelayTime(new int[][]{}, 1, 1), 0);
        check("Shorter path wins", networkDelayTime(new int[][]{{1, 2, 1}, {2, 3, 2}, {1, 3, 4}}, 3, 1), 3);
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
