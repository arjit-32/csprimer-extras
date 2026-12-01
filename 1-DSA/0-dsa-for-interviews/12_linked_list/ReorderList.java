import java.util.*;

/**
 * Reorder List                                          [Medium]
 * Category : Linked List
 * Pattern  : Find middle + reverse second half + interleave
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Reorder a singly linked list L0 -> L1 -> ... -> Ln-1 -> Ln in place into
 * L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ... You may only change next
 * pointers, not node values. Nothing is returned.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : head = [1, 2, 3, 4]
 *   Output: [1, 4, 2, 3]
 *
 * Example 2
 *   Input : head = [1, 2, 3, 4, 5]
 *   Output: [1, 5, 2, 4, 3]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= number of nodes <= 5 * 10^4
 * 1 <= Node.val <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Copying nodes into an array lets you index from both ends, at O(n) extra space.
 * 2. For O(1) space, split the list in the middle with slow/fast pointers.
 * 3. Reverse the second half, then weave the two halves together one node at a time.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java ReorderList.java
 */
public class ReorderList {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static void reorderList(ListNode head) {
        // TODO: write your solution here
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        ListNode a = build(1, 2, 3, 4);
        reorderList(a);
        check("Example 1", toList(a), List.of(1, 4, 2, 3));
        ListNode b = build(1, 2, 3, 4, 5);
        reorderList(b);
        check("Example 2", toList(b), List.of(1, 5, 2, 4, 3));
        ListNode c = build(1);
        reorderList(c);
        check("Single node", toList(c), List.of(1));
        ListNode d = build(1, 2);
        reorderList(d);
        check("Two nodes", toList(d), List.of(1, 2));
        ListNode e = build(1, 2, 3);
        reorderList(e);
        check("Three nodes", toList(e), List.of(1, 3, 2));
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
