import java.util.*;

/**
 * Lowest Common Ancestor of a BST                       [Medium]
 * Category : Binary Trees & BST
 * Pattern  : Use BST ordering to walk down from the root
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a binary SEARCH tree and two nodes p and q that exist in it,
 * return their lowest common ancestor: the deepest node that has both
 * p and q in its subtree (a node counts as a descendant of itself).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 8
 *   Output: 6
 *
 * Example 2
 *   Input : same tree, p = 2, q = 4
 *   Output: 2
 *   Why   : A node may be its own ancestor.
 *
 * Example 3
 *   Input : root = [2, 1], p = 2, q = 1
 *   Output: 2
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 2 <= number of nodes <= 10^5
 * -10^9 <= Node.val <= 10^9
 * All values are unique; p != q and both are in the tree
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. If p and q are both smaller than the current node, where must the answer be?
 * 2. If they are on different sides (or one equals the current node), the current node is it.
 * 3. Walk down iteratively using the BST ordering.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(h)    Space: O(1) iterative
 *
 * Run: java LowestCommonAncestorOfABST.java
 */
public class LowestCommonAncestorOfABST {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // TODO: write your solution here
        return null;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", lca(build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5), 2, 8), 6);
        check("Example 2", lca(build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5), 2, 4), 2);
        check("Both in left subtree", lca(build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5), 0, 5), 2);
        check("Ancestor is one of the nodes", lca(build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5), 6, 9), 6);
        check("Two-node tree", lca(build(2, 1), 2, 1), 2);
        check("Deep nodes", lca(build(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5), 3, 5), 4);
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
