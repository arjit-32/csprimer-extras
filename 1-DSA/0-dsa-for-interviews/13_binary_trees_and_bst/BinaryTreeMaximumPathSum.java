import java.util.*;

/**
 * Binary Tree Maximum Path Sum                          [Hard]
 * Category : Binary Trees & BST
 * Pattern  : DFS returning best downward gain, updating global best at each node
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A path is any sequence of connected nodes (parent-child links)
 * that never visits a node twice; it need not touch the root. Its sum
 * is the total of its node values. Return the maximum path sum of a
 * non-empty path.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [1, 2, 3]
 *   Output: 6
 *   Why   : Path 2 -> 1 -> 3.
 *
 * Example 2
 *   Input : root = [-10, 9, 20, null, null, 15, 7]
 *   Output: 42
 *   Why   : Path 15 -> 20 -> 7.
 *
 * Example 3
 *   Input : root = [-3]
 *   Output: -3
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= number of nodes <= 3 * 10^4
 * -1000 <= Node.val <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. At a node, the best path that BENDS here is val + leftGain + rightGain.
 * 2. Only a straight chain (val + max(leftGain, rightGain)) can be extended to the parent.
 * 3. Ignore negative gains (use max(0, gain)); track the best bend globally.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(h)
 *
 * Run: java BinaryTreeMaximumPathSum.java
 */
public class BinaryTreeMaximumPathSum {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static int maxPathSum(TreeNode root) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxPathSum(build(1, 2, 3)), 6);
        check("Example 2", maxPathSum(build(-10, 9, 20, null, null, 15, 7)), 42);
        check("Single negative", maxPathSum(build(-3)), -3);
        check("Negative child ignored", maxPathSum(build(2, -1)), 2);
        check("Path skips the root", maxPathSum(build(-5, 10, -20, 4, 6)), 20);
        check("All negative", maxPathSum(build(-2, -1, -3)), -1);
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
