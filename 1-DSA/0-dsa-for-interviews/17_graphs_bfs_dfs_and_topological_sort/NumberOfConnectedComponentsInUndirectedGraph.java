import java.util.*;

/**
 * Number of Connected Components in Undirected Graph    [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Count components with DFS/BFS or Union-Find
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You are given n nodes labelled 0..n-1 and a list of undirected edges.
 * Return the number of connected components in the graph.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 5, edges = [[0,1],[1,2],[3,4]]
 *   Output: 2
 *
 * Example 2
 *   Input : n = 5, edges = [[0,1],[1,2],[2,3],[3,4]]
 *   Output: 1
 *
 * Example 3
 *   Input : n = 4, edges = []
 *   Output: 4
 *   Why   : every node is on its own.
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
 * 1. Each component is a group of nodes reachable from each other.
 * 2. Start a traversal from every unvisited node and count how many times you start.
 * 3. Alternative: Union-Find; begin with n components and subtract one for every successful union.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n + E)    Space: O(n + E)
 *
 * Run: java NumberOfConnectedComponentsInUndirectedGraph.java
 */
public class NumberOfConnectedComponentsInUndirectedGraph {

    // ================= YOUR SOLUTION =================
    static int countComponents(int n, int[][] edges) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", countComponents(5, new int[][]{{0, 1}, {1, 2}, {3, 4}}), 2);
        check("Example 2", countComponents(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}}), 1);
        check("Example 3", countComponents(4, new int[][]{}), 4);
        check("Single node", countComponents(1, new int[][]{}), 1);
        check("Triangle + pair + isolated", countComponents(6, new int[][]{{0, 1}, {1, 2}, {2, 0}, {3, 4}}), 3);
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
