import java.util.*;

/**
 * Balanced Binary Tree                                  [Easy]
 * Category : Binary Trees & BST
 * Pattern  : Bottom-up DFS with early exit on imbalance
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A binary tree is height-balanced if, for EVERY node, the heights of
 * its left and right subtrees differ by at most 1. Return true if the
 * given tree is height-balanced.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [3, 9, 20, null, null, 15, 7]
 *   Output: true
 *
 * Example 2
 *   Input : root = [1, 2, 2, 3, 3, null, null, 4, 4]
 *   Output: false
 *   Why   : The left subtree is two levels deeper than the right.
 *
 * Example 3
 *   Input : root = []
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 5000
 * -10^4 <= Node.val <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Checking height() at every node is O(n^2) in the worst case.
 * 2. Let the DFS return the height, and a sentinel (e.g. -1) when a subtree is unbalanced.
 * 3. Propagate the sentinel upward so each node is visited once.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(h)
 *
 * Run: java BalancedBinaryTree.java
 */
public class BalancedBinaryTree {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static boolean isBalanced(TreeNode root) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isBalanced(build(3, 9, 20, null, null, 15, 7)), true);
        check("Example 2", isBalanced(build(1, 2, 2, 3, 3, null, null, 4, 4)), false);
        check("Empty tree", isBalanced(build()), true);
        check("Single node", isBalanced(build(1)), true);
        check("Unbalanced below the root", isBalanced(build(1, 2, 2, 3, null, null, 3, 4, null, null, 4)), false);
        check("Balanced", isBalanced(build(1, 2, 3, 4, 5, 6, 7)), true);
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
