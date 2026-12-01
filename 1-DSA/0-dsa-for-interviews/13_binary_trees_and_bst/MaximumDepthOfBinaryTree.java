import java.util.*;

/**
 * Maximum Depth of Binary Tree                          [Easy]
 * Category : Binary Trees & BST
 * Pattern  : Recursive DFS: 1 + max(depth of children)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return the maximum depth of a binary tree: the number of nodes on
 * the longest path from the root down to a leaf. An empty tree has depth 0.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [3, 9, 20, null, null, 15, 7]
 *   Output: 3
 *
 * Example 2
 *   Input : root = [1, null, 2]
 *   Output: 2
 *
 * Example 3
 *   Input : root = []
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 10^4
 * -100 <= Node.val <= 100
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. What is the depth of an empty tree? Of a single node?
 * 2. The depth of a node is 1 plus the larger depth of its two subtrees.
 * 3. Alternatively count levels with a BFS queue.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(h)
 *
 * Run: java MaximumDepthOfBinaryTree.java
 */
public class MaximumDepthOfBinaryTree {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static int maxDepth(TreeNode root) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maxDepth(build(3, 9, 20, null, null, 15, 7)), 3);
        check("Example 2", maxDepth(build(1, null, 2)), 2);
        check("Empty tree", maxDepth(build()), 0);
        check("Single node", maxDepth(build(1)), 1);
        check("Left-skewed", maxDepth(build(1, 2, null, 3, null, 4)), 4);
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
