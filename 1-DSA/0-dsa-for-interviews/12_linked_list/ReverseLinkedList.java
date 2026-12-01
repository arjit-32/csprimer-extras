import java.util.*;

/**
 * Reverse Linked List                                   [Easy]
 * Category : Linked List
 * Pattern  : Pointer reversal (prev / curr / next)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the head of a singly linked list, reverse the list and
 * return the new head.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : head = [1, 2, 3, 4, 5]
 *   Output: [5, 4, 3, 2, 1]
 *
 * Example 2
 *   Input : head = [1, 2]
 *   Output: [2, 1]
 *
 * Example 3
 *   Input : head = []
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 5000
 * -5000 <= Node.val <= 5000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Iterative: keep three pointers (prev, curr, next) and flip one link per step.
 * 2. Recursive: reverse the rest of the list, then make head.next.next = head.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1) iterative, O(n) recursive
 *
 * Run: java ReverseLinkedList.java
 */
public class ReverseLinkedList {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static ListNode reverseList(ListNode head) {
        // TODO: write your solution here
        return head;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", toList(reverseList(build(1, 2, 3, 4, 5))), List.of(5, 4, 3, 2, 1));
        check("Example 2", toList(reverseList(build(1, 2))), List.of(2, 1));
        check("Example 3 (empty)", toList(reverseList(build())), List.of());
        check("Single node", toList(reverseList(build(9))), List.of(9));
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
