import java.util.*;

/**
 * Binary Tree Right Side View                           [Medium]
 * Category : Binary Trees & BST
 * Pattern  : Level-order BFS: keep the last node of each level
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Imagine standing to the right of a binary tree. Return the values
 * of the nodes you can see, ordered from top to bottom.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : root = [1, 2, 3, null, 5, null, 4]
 *   Output: [1, 3, 4]
 *
 * Example 2
 *   Input : root = [1, 2, 3, 4, null, null, null, 5]
 *   Output: [1, 3, 4, 5]
 *   Why   : Level 4 has only node 5 (left side), so it is visible.
 *
 * Example 3
 *   Input : root = [1, null, 3]
 *   Output: [1, 3]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 100
 * -100 <= Node.val <= 100
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The visible node on each level is the rightmost one on that level.
 * 2. Do a level-order traversal and record the last node of each level.
 * 3. DFS also works: visit right first and record the first node seen at each new depth.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java BinaryTreeRightSideView.java
 */
public class BinaryTreeRightSideView {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static List<Integer> rightSideView(TreeNode root) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", rightSideView(build(1, 2, 3, null, 5, null, 4)), List.of(1, 3, 4));
        check("Example 2", rightSideView(build(1, 2, 3, 4, null, null, null, 5)), List.of(1, 3, 4, 5));
        check("Example 3", rightSideView(build(1, null, 3)), List.of(1, 3));
        check("Empty tree", rightSideView(build()), List.of());
        check("Left child visible", rightSideView(build(1, 2)), List.of(1, 2));
        check("Left deeper than right", rightSideView(build(1, 2, 3, 4)), List.of(1, 3, 4));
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
