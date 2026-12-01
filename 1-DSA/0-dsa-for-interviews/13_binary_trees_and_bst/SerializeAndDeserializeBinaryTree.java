import java.util.*;

/**
 * Serialize and Deserialize Binary Tree                 [Hard]
 * Category : Binary Trees & BST
 * Pattern  : Preorder (or level-order) traversal with null markers
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design a Codec that converts a binary tree to a String
 * (serialize) and rebuilds the exact same tree from that String
 * (deserialize). The format is up to you, but deserialize(serialize(t))
 * must reproduce the tree for every valid t, including the empty tree.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [1, 2, 3, null, null, 4, 5]
 *   Output: deserialize(serialize(root)) gives [1, 2, 3, null, null, 4, 5]
 *
 * Example 2
 *   Input : root = []
 *   Output: deserialize(serialize(root)) gives []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 10^4
 * -1000 <= Node.val <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Nulls must be recorded, otherwise the shape is ambiguous.
 * 2. Preorder with a marker (e.g. "#") for null is enough to rebuild uniquely.
 * 3. Deserialize by consuming tokens from a queue/iterator recursively.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java SerializeAndDeserializeBinaryTree.java
 */
public class SerializeAndDeserializeBinaryTree {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static class Codec {
        // Encodes a tree to a single string.
        String serialize(TreeNode root) {
            // TODO: write your solution here
            return "";
        }

        // Decodes your encoded data to a tree.
        TreeNode deserialize(String data) {
            // TODO: write your solution here
            return null;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Round trip: Example 1", roundTrip(1, 2, 3, null, null, 4, 5), Arrays.asList(1, 2, 3, null, null, 4, 5));
        check("Round trip: Single node", roundTrip(1), List.of(1));
        check("Round trip: Skewed with negatives", roundTrip(5, -4, null, 3), Arrays.asList(5, -4, null, 3));
        check("Round trip: Larger tree", roundTrip(1, 2, 3, 4, 5, 6, 7, 8), List.of(1, 2, 3, 4, 5, 6, 7, 8));
        check("Round trip: empty tree", toList(new Codec().deserialize(new Codec().serialize(null))), List.of());
        summary();
    }

    // ---- helpers: build a tree from level-order values (null = missing) / read it back ----
    static TreeNode build(Integer... vals) {
        if (vals.length == 0 || vals[0] == null) return null;
        TreeNode root = new TreeNode(vals[0]);
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < vals.length) {
            TreeNode cur = q.poll();
            if (i < vals.length && vals[i] != null) { cur.left = new TreeNode(vals[i]); q.add(cur.left); }
            i++;
            if (i < vals.length && vals[i] != null) { cur.right = new TreeNode(vals[i]); q.add(cur.right); }
            i++;
        }
        return root;
    }

    static List<Integer> toList(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        if (root == null) return out;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            if (n == null) { out.add(null); continue; }
            out.add(n.val);
            q.add(n.left);
            q.add(n.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1) == null) out.remove(out.size() - 1);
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
