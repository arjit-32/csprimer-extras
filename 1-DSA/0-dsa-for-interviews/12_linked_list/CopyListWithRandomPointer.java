import java.util.*;

/**
 * Copy List with Random Pointer                         [Medium]
 * Category : Linked List
 * Pattern  : Hash map old -> new node, or interleave copies in the original list
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Each node of a linked list has, besides next, a random pointer that can
 * point to any node in the list or to null. Create a DEEP copy: brand new
 * nodes whose next and random pointers reference only the new nodes, with
 * the same structure. Return the head of the copy. The original list must
 * stay unchanged.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : [[7,null],[13,0],[11,4],[10,2],[1,0]]
 *           (each pair is [value, index of the random target or null])
 *   Output: a deep copy with the same values and random links
 *
 * Example 2
 *   Input : [[1,1],[2,1]]
 *   Output: a deep copy with the same values and random links
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 1000
 * -10^4 <= Node.val <= 10^4
 * random is null or points to a node of the list.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The tricky part is that random may point to a node not created yet.
 * 2. First pass: map every original node to its new copy. Second pass: set next and random through the map.
 * 3. O(1) extra space: weave each copy right after its original, set random via orig.random.next, then unweave.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n) with a map, O(1) with interleaving
 *
 * Run: java CopyListWithRandomPointer.java
 */
public class CopyListWithRandomPointer {

    // ---- Provided: list node with random pointer (do not change) ----
    static class Node {
        int val;
        Node next, random;
        Node(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static Node copyRandomList(Node head) {
        // TODO: write your solution here
        return null;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        run("Example 1", new int[][]{{7, -1}, {13, 0}, {11, 4}, {10, 2}, {1, 0}});
        run("Example 2", new int[][]{{1, 1}, {2, 1}});
        run("Self random", new int[][]{{3, -1}, {3, 0}, {3, -1}});
        run("Single node pointing to itself", new int[][]{{5, 0}});
        run("Empty", new int[][]{});
        summary();
    }

    // copies the list described by spec and checks structure, independence and that the original is intact
    static void run(String name, int[][] spec) {
        Node orig = buildRandom(spec);
        Node copy = copyRandomList(orig);
        check(name + ": values and pointers", toSpec(copy), toSpec(buildRandom(spec)));
        check(name + ": nodes are new", sharesNodes(orig, copy), false);
        check(name + ": original untouched", toSpec(orig), toSpec(buildRandom(spec)));
    }

    // spec[i] = {value, index of the random target or -1 for null}
    static Node buildRandom(int[][] spec) {
        Node[] nodes = new Node[spec.length];
        for (int i = 0; i < spec.length; i++) nodes[i] = new Node(spec[i][0]);
        for (int i = 0; i < spec.length; i++) {
            if (i + 1 < spec.length) nodes[i].next = nodes[i + 1];
            if (spec[i][1] >= 0) nodes[i].random = nodes[spec[i][1]];
        }
        return spec.length == 0 ? null : nodes[0];
    }

    // list of [value, random index] (random index -1 = null, -2 = points outside this list)
    static List<List<Integer>> toSpec(Node head) {
        Map<Node, Integer> index = new IdentityHashMap<>();
        int i = 0;
        for (Node n = head; n != null; n = n.next) index.put(n, i++);
        List<List<Integer>> out = new ArrayList<>();
        for (Node n = head; n != null; n = n.next) {
            int r = n.random == null ? -1 : index.getOrDefault(n.random, -2);
            out.add(List.of(n.val, r));
        }
        return out;
    }

    static boolean sharesNodes(Node a, Node b) {
        Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Node n = a; n != null; n = n.next) seen.add(n);
        for (Node n = b; n != null; n = n.next) if (seen.contains(n)) return true;
        return false;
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
