import java.util.*;

/**
 * Merge K Sorted Lists                                  [Hard]
 * Category : Linked List
 * Pattern  : Min-heap of list heads (or divide and conquer merging)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You are given an array of k sorted singly linked lists. Merge them into
 * one sorted linked list and return its head.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : lists = [[1, 4, 5], [1, 3, 4], [2, 6]]
 *   Output: [1, 1, 2, 3, 4, 4, 5, 6]
 *
 * Example 2
 *   Input : lists = []
 *   Output: []
 *
 * Example 3
 *   Input : lists = [[]]
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= k <= 10^4
 * 0 <= lists[i].length <= 500
 * -10^4 <= Node.val <= 10^4
 * Each list is sorted in ascending order; total nodes <= 10^4.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Merging lists one after another re-walks earlier results: O(N * k).
 * 2. At every step the next output node is the smallest among the k current heads, so a min-heap fits.
 * 3. Alternative: merge lists pairwise like merge sort (divide and conquer), reusing mergeTwoLists. Both are O(N log k).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(N log k)    Space: O(k) heap, O(log k) for divide and conquer
 *
 * Run: java MergeKSortedLists.java
 */
public class MergeKSortedLists {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static ListNode mergeKLists(ListNode[] lists) {
        // TODO: write your solution here
        return null;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", toList(mergeKLists(buildAll(new int[]{1, 4, 5}, new int[]{1, 3, 4}, new int[]{2, 6}))),
                List.of(1, 1, 2, 3, 4, 4, 5, 6));
        check("Example 2 (no lists)", toList(mergeKLists(buildAll())), List.of());
        check("Example 3 (one empty list)", toList(mergeKLists(buildAll(new int[]{}))), List.of());
        check("Empty and non-empty", toList(mergeKLists(buildAll(new int[]{}, new int[]{1}))), List.of(1));
        check("Negatives", toList(mergeKLists(buildAll(new int[]{-1, 5}, new int[]{-2, 0, 3}))), List.of(-2, -1, 0, 3, 5));
        summary();
    }

    // builds one linked list per int[]
    static ListNode[] buildAll(int[]... arrays) {
        ListNode[] out = new ListNode[arrays.length];
        for (int i = 0; i < arrays.length; i++) out[i] = build(arrays[i]);
        return out;
    }

    // ---- helpers: build a list from values / read it back ----
    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    static List<Integer> toList(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (int guard = 0; head != null && guard < 100_000; head = head.next, guard++) out.add(head.val);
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
