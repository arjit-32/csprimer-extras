import java.util.*;

/**
 * Same Tree                                             [Easy]
 * Category : Binary Trees & BST
 * Pattern  : Simultaneous recursive traversal of two trees
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the roots of two binary trees p and q, return true if they
 * are structurally identical and every pair of corresponding nodes
 * holds the same value.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : p = [1, 2, 3], q = [1, 2, 3]
 *   Output: true
 *
 * Example 2
 *   Input : p = [1, 2], q = [1, null, 2]
 *   Output: false
 *   Why   : Same values but the child sits on different sides.
 *
 * Example 3
 *   Input : p = [1, 2, 1], q = [1, 1, 2]
 *   Output: false
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes in each tree <= 100
 * -10^4 <= Node.val <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Handle the null cases first: both null, exactly one null.
 * 2. If both exist, values must match AND both subtree pairs must match.
 * 3. Recurse on (left, left) and (right, right).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(min(n, m))    Space: O(h)
 *
 * Run: java SameTree.java
 */
public class SameTree {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static boolean isSameTree(TreeNode p, TreeNode q) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isSameTree(build(1, 2, 3), build(1, 2, 3)), true);
        check("Example 2", isSameTree(build(1, 2), build(1, null, 2)), false);
        check("Example 3", isSameTree(build(1, 2, 1), build(1, 1, 2)), false);
        check("Both empty", isSameTree(build(), build()), true);
        check("One empty", isSameTree(build(1), build()), false);
        check("Same shape, different leaf", isSameTree(build(1, 2, 3, 4), build(1, 2, 3, 5)), false);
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
