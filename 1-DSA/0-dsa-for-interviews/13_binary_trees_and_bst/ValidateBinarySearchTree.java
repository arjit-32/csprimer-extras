import java.util.*;

/**
 * Validate Binary Search Tree                           [Medium]
 * Category : Binary Trees & BST
 * Pattern  : DFS with (low, high) bounds, or in-order traversal
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return true if the tree is a valid binary search tree: for every
 * node, ALL values in its left subtree are strictly smaller and ALL
 * values in its right subtree are strictly greater.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [2, 1, 3]
 *   Output: true
 *
 * Example 2
 *   Input : root = [5, 1, 4, null, null, 3, 6]
 *   Output: false
 *   Why   : Node 3 is in the right subtree of 5 but is smaller than 5.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= number of nodes <= 10^4
 * -2^31 <= Node.val <= 2^31 - 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Comparing each node only with its direct children is not enough.
 * 2. Each node must lie inside an open interval (low, high) inherited from ancestors.
 * 3. Use long bounds (or null) to survive Integer.MIN/MAX values. In-order must be strictly increasing.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(h)
 *
 * Run: java ValidateBinarySearchTree.java
 */
public class ValidateBinarySearchTree {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static boolean isValidBST(TreeNode root) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isValidBST(build(2, 1, 3)), true);
        check("Example 2", isValidBST(build(5, 1, 4, null, null, 3, 6)), false);
        check("Grandchild breaks the rule", isValidBST(build(5, 4, 6, null, null, 3, 7)), false);
        check("Duplicate value", isValidBST(build(1, 1)), false);
        check("Single node", isValidBST(build(1)), true);
        check("Int extremes", isValidBST(build(-2147483648, null, 2147483647)), true);
        check("Valid larger tree", isValidBST(build(8, 4, 12, 2, 6, 10, 14)), true);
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
