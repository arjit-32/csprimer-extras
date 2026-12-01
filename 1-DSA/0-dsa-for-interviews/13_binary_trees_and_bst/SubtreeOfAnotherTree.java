import java.util.*;

/**
 * Subtree of Another Tree                               [Easy]
 * Category : Binary Trees & BST
 * Pattern  : Tree traversal + same-tree comparison
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the roots of two binary trees, root and subRoot, return true
 * if some node in root has a subtree that is exactly identical to
 * subRoot (same structure, same values, going all the way to the leaves).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [3, 4, 5, 1, 2], subRoot = [4, 1, 2]
 *   Output: true
 *
 * Example 2
 *   Input : root = [3, 4, 5, 1, 2, null, null, null, null, 0], subRoot = [4, 1, 2]
 *   Output: false
 *   Why   : Node 4 has an extra child 0, so the subtrees differ.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= number of nodes in root <= 2000
 * 1 <= number of nodes in subRoot <= 1000
 * -10^4 <= Node.val <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Which nodes of root could be the match point? Any of them.
 * 2. For each candidate node, test whether the two trees are identical (Same Tree).
 * 3. Walk root recursively and try the identity check at every node.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * m)    Space: O(h)
 *
 * Run: java SubtreeOfAnotherTree.java
 */
public class SubtreeOfAnotherTree {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isSubtree(build(3, 4, 5, 1, 2), build(4, 1, 2)), true);
        check("Example 2", isSubtree(build(3, 4, 5, 1, 2, null, null, null, null, 0), build(4, 1, 2)), false);
        check("Whole tree", isSubtree(build(1, 2, 3), build(1, 2, 3)), true);
        check("Single node match", isSubtree(build(1, 2), build(2)), true);
        check("Subtree must end at leaves", isSubtree(build(1, 1), build(1, 1, 1)), false);
        check("Value absent", isSubtree(build(1, 2, 3), build(4)), false);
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
