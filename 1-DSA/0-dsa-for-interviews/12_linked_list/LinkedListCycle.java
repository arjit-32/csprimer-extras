import java.util.*;

/**
 * Linked List Cycle                                     [Easy]
 * Category : Linked List
 * Pattern  : Floyd's tortoise and hare (fast / slow pointers)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given the head of a singly linked list, return true if the list contains
 * a cycle (some node can be reached again by following next pointers),
 * otherwise false. Try to use O(1) extra memory.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : list = [3, 2, 0, -4], tail connects back to index 1
 *   Output: true
 *
 * Example 2
 *   Input : list = [1, 2], tail connects back to index 0
 *   Output: true
 *
 * Example 3
 *   Input : list = [1], no cycle
 *   Output: false
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= number of nodes <= 10^4
 * -10^5 <= Node.val <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Remember visited nodes in a set: simple, but O(n) memory.
 * 2. If there is a loop, a faster runner will eventually lap a slower one.
 * 3. Move slow by 1 and fast by 2; they meet iff there is a cycle. Check fast and fast.next for null.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java LinkedListCycle.java
 */
public class LinkedListCycle {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static boolean hasCycle(ListNode head) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", hasCycle(buildCycle(1, 3, 2, 0, -4)), true);
        check("Example 2", hasCycle(buildCycle(0, 1, 2)), true);
        check("Example 3 (single, no cycle)", hasCycle(buildCycle(-1, 1)), false);
        check("Empty list", hasCycle(null), false);
        check("Straight list", hasCycle(buildCycle(-1, 1, 2, 3)), false);
        check("Self loop", hasCycle(buildCycle(0, 1)), true);
        summary();
    }

    // ---- helper: build a list; the tail points to index pos (pos = -1 means no cycle) ----
    static ListNode buildCycle(int pos, int... vals) {
        ListNode dummy = new ListNode(0), cur = dummy;
        List<ListNode> nodes = new ArrayList<>();
        for (int v : vals) { cur.next = new ListNode(v); cur = cur.next; nodes.add(cur); }
        if (pos >= 0 && !nodes.isEmpty()) cur.next = nodes.get(pos);
        return dummy.next;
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
