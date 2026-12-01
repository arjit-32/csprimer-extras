import java.util.*;

/**
 * Reconstruct Itinerary                                 [Hard]
 * Category : Advanced Graphs (DSU, Shortest Path & MST)
 * Pattern  : Eulerian path with Hierholzer's algorithm (DFS post-order, smallest neighbour first)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given airline tickets as [from, to] pairs, rebuild the itinerary that
 * starts at "JFK" and uses every ticket exactly once. If several
 * itineraries exist, return the one that is smallest in lexical order
 * (compare airport codes in the order visited). A valid itinerary is
 * guaranteed to exist.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
 *   Output: ["JFK","MUC","LHR","SFO","SJC"]
 *
 * Example 2
 *   Input : tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
 *   Output: ["JFK","ATL","JFK","SFO","ATL","SFO"]
 *   Why   : going JFK -> SFO first would get stuck; lexical order must still hold.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= tickets.length <= 300
 * Airport codes are 3 uppercase letters, from != to
 * A valid itinerary using all tickets exists
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Every ticket is a directed edge and you must use each exactly once: an Eulerian path.
 * 2. Greedy "smallest next airport" can dead-end before using all tickets - you need to backtrack or be smarter.
 * 3. Hierholzer: DFS taking the smallest unused edge (keep neighbours in a min-heap/sorted list), add the airport AFTER exploring its edges, then reverse.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(E log E)    Space: O(E)
 *
 * Run: java ReconstructItinerary.java
 */
public class ReconstructItinerary {

    // ================= YOUR SOLUTION =================
    static List<String> findItinerary(List<List<String>> tickets) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", findItinerary(tickets("MUC", "LHR", "JFK", "MUC", "SFO", "SJC", "LHR", "SFO")),
                List.of("JFK", "MUC", "LHR", "SFO", "SJC"));
        check("Example 2", findItinerary(tickets("JFK", "SFO", "JFK", "ATL", "SFO", "ATL", "ATL", "JFK", "ATL", "SFO")),
                List.of("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"));
        check("Dead end avoided", findItinerary(tickets("JFK", "KUL", "JFK", "NRT", "NRT", "JFK")),
                List.of("JFK", "NRT", "JFK", "KUL"));
        check("Single ticket", findItinerary(tickets("JFK", "A")), List.of("JFK", "A"));
        summary();
    }

    // ---- helper: build tickets from a flat list of from,to,from,to,... ----
    static List<List<String>> tickets(String... flat) {
        List<List<String>> out = new ArrayList<>();
        for (int i = 0; i + 1 < flat.length; i += 2) out.add(new ArrayList<>(List.of(flat[i], flat[i + 1])));
        return out;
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
