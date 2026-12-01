import java.util.*;

/**
 * Redundant Connection                                  [Medium]
 * Category : Advanced Graphs (DSU, Shortest Path & MST)
 * Pattern  : Union-Find: the first edge joining two already-connected nodes closes a cycle
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A tree with n nodes (labelled 1..n) had one extra edge added, so it
 * now contains exactly one cycle. Given the n edges, return an edge that
 * can be removed so the rest forms a tree again. If several edges qualify,
 * return the one that appears last in the input.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : edges = [[1,2],[1,3],[2,3]]
 *   Output: [2,3]
 *
 * Example 2
 *   Input : edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
 *   Output: [1,4]
 *   Why   : 1-2-3-4-1 is the cycle; [1,4] is the last of its edges.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 3 <= n <= 1000
 * edges.length == n
 * 1 <= a < b <= n, no repeated edges; the graph is connected
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Adding an edge between two nodes that are already connected creates the cycle.
 * 2. How can you ask "are u and v already connected?" quickly as edges arrive?
 * 3. Union-Find with path compression: process edges in order, return the first whose endpoints share a root.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * alpha(n))    Space: O(n)
 *
 * Run: java RedundantConnection.java
 */
public class RedundantConnection {

    // ================= YOUR SOLUTION =================
    static int[] findRedundantConnection(int[][] edges) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findRedundantConnection(new int[][]{{1, 2}, {1, 3}, {2, 3}}), new int[]{2, 3});
        check("Example 2", findRedundantConnection(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}), new int[]{1, 4});
        check("Cycle in the middle", findRedundantConnection(new int[][]{{1, 4}, {3, 4}, {1, 3}, {1, 2}, {4, 5}}), new int[]{1, 3});
        check("Triangle order", findRedundantConnection(new int[][]{{1, 2}, {2, 3}, {1, 3}}), new int[]{1, 3});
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
