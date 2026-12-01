import java.util.*;

/**
 * Merge Two Sorted Lists                                [Easy]
 * Category : Linked List
 * Pattern  : Dummy head + two pointers, splice the smaller node each step
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the heads of two sorted singly linked lists, merge them into one
 * sorted list built from the existing nodes, and return its head.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : list1 = [1, 2, 4], list2 = [1, 3, 4]
 *   Output: [1, 1, 2, 3, 4, 4]
 *
 * Example 2
 *   Input : list1 = [], list2 = []
 *   Output: []
 *
 * Example 3
 *   Input : list1 = [], list2 = [0]
 *   Output: [0]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes in each list <= 50
 * -100 <= Node.val <= 100
 * Both lists are sorted in non-decreasing order.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Compare the two current heads and take the smaller one.
 * 2. A dummy node in front removes the special case for the first node.
 * 3. When one list runs out, attach the remainder of the other directly.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(m + n)    Space: O(1)
 *
 * Run: java MergeTwoSortedLists.java
 */
public class MergeTwoSortedLists {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // TODO: write your solution here
        return null;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", toList(mergeTwoLists(build(1, 2, 4), build(1, 3, 4))), List.of(1, 1, 2, 3, 4, 4));
        check("Example 2", toList(mergeTwoLists(build(), build())), List.of());
        check("Example 3", toList(mergeTwoLists(build(), build(0))), List.of(0));
        check("Different lengths", toList(mergeTwoLists(build(5), build(1, 2))), List.of(1, 2, 5));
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
