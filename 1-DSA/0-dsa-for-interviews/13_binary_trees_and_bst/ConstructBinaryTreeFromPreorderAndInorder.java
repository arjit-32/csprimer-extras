import java.util.*;

/**
 * Construct Binary Tree from Preorder and Inorder       [Medium]
 * Category : Binary Trees & BST
 * Pattern  : Divide and conquer: preorder gives the root, inorder splits sides
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the preorder and inorder traversals of a binary tree with
 * unique values, rebuild the tree and return its root.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : preorder = [3, 9, 20, 15, 7], inorder = [9, 3, 15, 20, 7]
 *   Output: [3, 9, 20, null, null, 15, 7]
 *
 * Example 2
 *   Input : preorder = [-1], inorder = [-1]
 *   Output: [-1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= preorder.length <= 3000
 * inorder.length == preorder.length
 * All values are unique and within [-3000, 3000]
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The first preorder element is always the root of the current subtree.
 * 2. Find that root in inorder: everything left of it is the left subtree.
 * 3. Use a value -> index map for inorder to avoid O(n) searches; recurse on index ranges.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java ConstructBinaryTreeFromPreorderAndInorder.java
 */
public class ConstructBinaryTreeFromPreorderAndInorder {

    // ---- Provided: tree node (do not change) ----
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static TreeNode buildTree(int[] preorder, int[] inorder) {
        // TODO: write your solution here
        return null;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", toList(buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7})), Arrays.asList(3, 9, 20, null, null, 15, 7));
        check("Single node", toList(buildTree(new int[]{-1}, new int[]{-1})), List.of(-1));
        check("Right-skewed", toList(buildTree(new int[]{1, 2}, new int[]{1, 2})), Arrays.asList(1, null, 2));
        check("Left-skewed", toList(buildTree(new int[]{1, 2}, new int[]{2, 1})), List.of(1, 2));
        check("Bigger tree", toList(buildTree(new int[]{1, 2, 4, 5, 3, 6, 7}, new int[]{4, 2, 5, 1, 6, 3, 7})), List.of(1, 2, 3, 4, 5, 6, 7));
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
