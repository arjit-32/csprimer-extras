import java.util.*;

/**
 * Graph Valid Tree                                      [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : A tree = connected with exactly n-1 edges and no cycle (DFS or Union-Find)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given n nodes labelled 0..n-1 and a list of undirected edges, return
 * true if the edges form a valid tree: the graph is fully connected and
 * contains no cycle.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 5, edges = [[0,1],[0,2],[0,3],[1,4]]
 *   Output: true
 *
 * Example 2
 *   Input : n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]
 *   Output: false
 *   Why   : 1-2-3 forms a cycle.
 *
 * Example 3
 *   Input : n = 4, edges = [[0,1],[2,3]]
 *   Output: false
 *   Why   : two separate components.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= n <= 2000
 * 0 <= edges.length <= 5000
 * No self-loops, no duplicate edges
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A tree on n nodes has exactly n - 1 edges - a quick early check.
 * 2. With n - 1 edges, the graph is a tree iff it is connected (or iff it has no cycle).
 * 3. DFS from node 0 and count visited nodes, or use Union-Find and fail on an edge joining two already-joined nodes.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n + E) (near-linear with Union-Find)    Space: O(n)
 *
 * Run: java GraphValidTree.java
 */
public class GraphValidTree {

    // ================= YOUR SOLUTION =================
    static boolean validTree(int n, int[][] edges) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", validTree(5, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 4}}), true);
        check("Example 2", validTree(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}}), false);
        check("Example 3", validTree(4, new int[][]{{0, 1}, {2, 3}}), false);
        check("Single node", validTree(1, new int[][]{}), true);
        check("Two isolated nodes", validTree(2, new int[][]{}), false);
        check("Path of three", validTree(3, new int[][]{{0, 1}, {1, 2}}), true);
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
