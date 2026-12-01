import java.util.*;

/**
 * Binary Tree Level Order Traversal                     [Medium]
 * Category : Binary Trees & BST
 * Pattern  : BFS with a queue, one level per iteration
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the values of a binary tree level by level, from left to
 * right, as a list of lists (one inner list per depth).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [3, 9, 20, null, null, 15, 7]
 *   Output: [[3], [9, 20], [15, 7]]
 *
 * Example 2
 *   Input : root = [1]
 *   Output: [[1]]
 *
 * Example 3
 *   Input : root = []
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 2000
 * -1000 <= Node.val <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A queue gives you nodes in the order they were discovered.
 * 2. Process exactly queue.size() nodes at a time: that is one level.
 * 3. Add each node's children to the queue while you drain the current level.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java BinaryTreeLevelOrderTraversal.java
 */
public class BinaryTreeLevelOrderTraversal {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> levelOrder(TreeNode root) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", levelOrder(build(3, 9, 20, null, null, 15, 7)), List.of(List.of(3), List.of(9, 20), List.of(15, 7)));
        check("Single node", levelOrder(build(1)), List.of(List.of(1)));
        check("Empty tree", levelOrder(build()), List.of());
        check("Skewed", levelOrder(build(1, null, 2, null, 3)), List.of(List.of(1), List.of(2), List.of(3)));
        check("Full tree", levelOrder(build(1, 2, 3, 4, 5, 6, 7)), List.of(List.of(1), List.of(2, 3), List.of(4, 5, 6, 7)));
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
