import java.util.*;

/**
 * Reverse Nodes in k-Group                              [Hard]
 * Category : Linked List
 * Pattern  : Reverse fixed-size segments in place, reconnecting at the boundaries
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Reverse the nodes of a linked list k at a time and return the modified
 * list. If the number of remaining nodes is less than k, leave that last
 * group as it is. Only node links may change, not node values.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : head = [1, 2, 3, 4, 5], k = 2
 *   Output: [2, 1, 4, 3, 5]
 *
 * Example 2
 *   Input : head = [1, 2, 3, 4, 5], k = 3
 *   Output: [3, 2, 1, 4, 5]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= k <= n <= 5000
 * 0 <= Node.val <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. First check that k nodes remain; if not, stop and keep the tail as is.
 * 2. Reverse exactly k nodes with the usual prev/curr/next loop.
 * 3. Use a dummy head and a pointer to the node before each group, so you can reconnect: groupPrev.next = new group head, and the old group head becomes the group tail pointing to the next group.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java ReverseNodesInKGroup.java
 */
public class ReverseNodesInKGroup {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static ListNode reverseKGroup(ListNode head, int k) {
        // TODO: write your solution here
        return head;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", toList(reverseKGroup(build(1, 2, 3, 4, 5), 2)), List.of(2, 1, 4, 3, 5));
        check("Example 2", toList(reverseKGroup(build(1, 2, 3, 4, 5), 3)), List.of(3, 2, 1, 4, 5));
        check("k = 1", toList(reverseKGroup(build(1, 2, 3), 1)), List.of(1, 2, 3));
        check("k = n", toList(reverseKGroup(build(1, 2, 3, 4), 4)), List.of(4, 3, 2, 1));
        check("Two full groups", toList(reverseKGroup(build(1, 2, 3, 4, 5, 6), 3)), List.of(3, 2, 1, 6, 5, 4));
        check("k > n", toList(reverseKGroup(build(1, 2, 3), 4)), List.of(1, 2, 3));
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
