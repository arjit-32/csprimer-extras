import java.util.*;

/**
 * Clone Graph                                           [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Graph traversal with an old->new node map (HashMap)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You are given a reference to a node in a connected, undirected graph.
 * Each node has an integer value and a list of its neighbours. Return a
 * deep copy of the whole graph: every node must be a brand-new object,
 * and the copy must have exactly the same shape (values and edges).
 * If the given node is null, return null.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : adjacency = [[2,4],[1,3],[2,4],[1,3]]   (node i has value i)
 *   Output: a copy with the same adjacency list, sharing no node objects
 *   Why   : 1-2, 2-3, 3-4, 4-1 form a square.
 *
 * Example 2
 *   Input : adjacency = [[]]    (one node, no neighbours)
 *   Output: a new single node with value 1
 *
 * Example 3
 *   Input : node = null
 *   Output: null
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 100
 * 1 <= Node.val <= 100, values are unique
 * No repeated edges, no self-loops; the graph is connected
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Copying a node is easy; the trouble is cycles. How do you avoid cloning a node twice?
 * 2. Keep a map from original node to its clone, created the first time you see it.
 * 3. DFS or BFS; for each neighbour, reuse the mapped clone or create and recurse.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(V + E)    Space: O(V)
 *
 * Run: java CloneGraph.java
 */
public class CloneGraph {

    // ---- Provided: graph node (do not change) ----
    static class Node {
        int val;
        List<Node> neighbors = new ArrayList<>();
        Node(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static Node cloneGraph(Node node) {
        // TODO: write your solution here
        return null;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        int[][] square = {{2, 4}, {1, 3}, {2, 4}, {1, 3}};
        Node orig = build(square);
        Node copy = cloneGraph(orig);
        check("Example 1 shape", adjacency(copy), List.of(List.of(2, 4), List.of(1, 3), List.of(2, 4), List.of(1, 3)));
        check("Example 1 deep copy", copy != null && shareNoNodes(orig, copy), true);

        Node single = build(new int[][]{{}});
        Node singleCopy = cloneGraph(single);
        check("Example 2 shape", adjacency(singleCopy), List.of(List.of()));
        check("Example 2 deep copy", singleCopy != null && singleCopy != single, true);

        check("Example 3 (null)", cloneGraph(null), null);

        Node tri = build(new int[][]{{2, 3}, {1, 3}, {1, 2}});
        Node triCopy = cloneGraph(tri);
        check("Triangle shape", adjacency(triCopy), List.of(List.of(2, 3), List.of(1, 3), List.of(1, 2)));
        check("Triangle deep copy", triCopy != null && shareNoNodes(tri, triCopy), true);
        summary();
    }

    // ---- helpers: build graph (1-indexed adjacency) / read it back ----
    static Node build(int[][] adj) {
        Node[] nodes = new Node[adj.length + 1];
        for (int i = 1; i <= adj.length; i++) nodes[i] = new Node(i);
        for (int i = 1; i <= adj.length; i++)
            for (int nb : adj[i - 1]) nodes[i].neighbors.add(nodes[nb]);
        return adj.length == 0 ? null : nodes[1];
    }

    static List<Node> allNodes(Node start) {
        List<Node> out = new ArrayList<>();
        if (start == null) return out;
        Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        Deque<Node> q = new ArrayDeque<>();
        q.add(start); seen.add(start);
        while (!q.isEmpty()) {
            Node n = q.poll(); out.add(n);
            for (Node nb : n.neighbors) if (seen.add(nb)) q.add(nb);
        }
        return out;
    }

    // adjacency list indexed by node value (value v is at index v-1)
    static List<List<Integer>> adjacency(Node start) {
        List<Node> nodes = allNodes(start);
        nodes.sort(Comparator.comparingInt(n -> n.val));
        List<List<Integer>> out = new ArrayList<>();
        for (Node n : nodes) {
            List<Integer> nb = new ArrayList<>();
            for (Node x : n.neighbors) nb.add(x.val);
            Collections.sort(nb);
            out.add(nb);
        }
        return out;
    }

    static boolean shareNoNodes(Node a, Node b) {
        Set<Node> orig = Collections.newSetFromMap(new IdentityHashMap<>());
        orig.addAll(allNodes(a));
        for (Node n : allNodes(b)) if (orig.contains(n)) return false;
        return true;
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
