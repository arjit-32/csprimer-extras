import java.util.*;

/**
 * Kth Smallest Element in a BST                         [Medium]
 * Category : Binary Trees & BST
 * Pattern  : In-order traversal of a BST visits values in sorted order
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the root of a binary search tree and an integer k (1-indexed),
 * return the k-th smallest value stored in the tree.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [3, 1, 4, null, 2], k = 1
 *   Output: 1
 *
 * Example 2
 *   Input : root = [5, 3, 6, 2, 4, null, null, 1], k = 3
 *   Output: 3
 *   Why   : Sorted: 1, 2, 3, 4, 5, 6.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= k <= number of nodes <= 10^4
 * 0 <= Node.val <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Collect all values, sort, pick index k-1. Works, but ignores the BST property.
 * 2. In-order traversal (left, node, right) yields ascending order.
 * 3. Stop as soon as the k-th node is visited (iterative stack makes this easy).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(h + k)    Space: O(h)
 *
 * Run: java KthSmallestElementInABST.java
 */
public class KthSmallestElementInABST {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static int kthSmallest(TreeNode root, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", kthSmallest(build(3, 1, 4, null, 2), 1), 1);
        check("Example 2", kthSmallest(build(5, 3, 6, 2, 4, null, null, 1), 3), 3);
        check("k = size (largest)", kthSmallest(build(5, 3, 6, 2, 4, null, null, 1), 6), 6);
        check("Single node", kthSmallest(build(7), 1), 7);
        check("Root is kth", kthSmallest(build(2, 1, 3), 2), 2);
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
