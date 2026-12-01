import java.util.*;

/**
 * Cheapest Flights Within K Stops                       [Medium]
 * Category : Advanced Graphs (DSU, Shortest Path & MST)
 * Pattern  : Bellman-Ford limited to k+1 edges (or BFS/Dijkstra with stop count)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * There are n cities (0..n-1) and directed flights [from, to, price].
 * Given src, dst and k, return the cheapest price to travel from src to
 * dst using at most k stops (intermediate cities), i.e. at most k + 1
 * flights. Return -1 if no such route exists.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]],
 *           src = 0, dst = 3, k = 1
 *   Output: 700
 *   Why   : 0 -> 1 -> 3 costs 700; 0 -> 1 -> 2 -> 3 needs 2 stops.
 *
 * Example 2
 *   Input : n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 1
 *   Output: 200
 *
 * Example 3
 *   Input : same flights as Example 2, k = 0
 *   Output: 500
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= n <= 100
 * 0 <= flights.length <= n * (n - 1) / 2
 * 1 <= price <= 10^4
 * 0 <= src, dst, k < n and src != dst
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Plain Dijkstra can discard a pricier path that actually uses fewer stops - the stop limit matters.
 * 2. Relax all edges at most k + 1 times (Bellman-Ford), using a copy of last round's distances each round.
 * 3. Alternative: BFS/Dijkstra where the state is (city, stops used).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(k * E)    Space: O(n)
 *
 * Run: java CheapestFlightsWithinKStops.java
 */
public class CheapestFlightsWithinKStops {

    // ================= YOUR SOLUTION =================
    static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        int[][] f1 = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        int[][] f2 = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        check("Example 1", findCheapestPrice(4, f1, 0, 3, 1), 700);
        check("Example 2", findCheapestPrice(3, f2, 0, 2, 1), 200);
        check("Example 3 (k = 0)", findCheapestPrice(3, f2, 0, 2, 0), 500);
        check("Cheaper with more stops", findCheapestPrice(4, f1, 0, 3, 2), 400);
        check("Not reachable within limit", findCheapestPrice(4, f1, 0, 3, 0), -1);
        check("No route", findCheapestPrice(3, new int[][]{{0, 1, 5}}, 0, 2, 1), -1);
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
