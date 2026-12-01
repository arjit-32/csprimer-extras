import java.util.*;

/**
 * Remove Nth Node From End of List                      [Medium]
 * Category : Linked List
 * Pattern  : Two pointers n apart, with a dummy head
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Remove the n-th node counted from the END of a singly linked list and
 * return the head. Try to do it in a single pass.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : head = [1, 2, 3, 4, 5], n = 2
 *   Output: [1, 2, 3, 5]
 *
 * Example 2
 *   Input : head = [1], n = 1
 *   Output: []
 *
 * Example 3
 *   Input : head = [1, 2], n = 1
 *   Output: [1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= list length <= 30
 * 0 <= Node.val <= 100
 * 1 <= n <= list length
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Two passes: count the length, then walk to the node before the target.
 * 2. For one pass, advance a lead pointer n steps ahead of a trailing pointer.
 * 3. Move both until the lead hits the end; the trailing pointer is just before the node to delete. A dummy head handles removing the first node.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(L)    Space: O(1)
 *
 * Run: java RemoveNthNodeFromEndOfList.java
 */
public class RemoveNthNodeFromEndOfList {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static ListNode removeNthFromEnd(ListNode head, int n) {
        // TODO: write your solution here
        return head;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", toList(removeNthFromEnd(build(1, 2, 3, 4, 5), 2)), List.of(1, 2, 3, 5));
        check("Example 2", toList(removeNthFromEnd(build(1), 1)), List.of());
        check("Example 3", toList(removeNthFromEnd(build(1, 2), 1)), List.of(1));
        check("Remove head of two", toList(removeNthFromEnd(build(1, 2), 2)), List.of(2));
        check("Remove head of three", toList(removeNthFromEnd(build(1, 2, 3), 3)), List.of(2, 3));
        summary();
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
