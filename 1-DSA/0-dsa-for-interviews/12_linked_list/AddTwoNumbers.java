import java.util.*;

/**
 * Add Two Numbers                                       [Medium]
 * Category : Linked List
 * Pattern  : Digit-by-digit addition with a carry
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Two non-negative integers are stored as linked lists of digits in
 * REVERSE order (the head is the ones digit). Add the numbers and return
 * the sum in the same reversed-list form.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : l1 = [2, 4, 3], l2 = [5, 6, 4]
 *   Output: [7, 0, 8]
 *   Why   : 342 + 465 = 807.
 *
 * Example 2
 *   Input : l1 = [0], l2 = [0]
 *   Output: [0]
 *
 * Example 3
 *   Input : l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
 *   Output: [8, 9, 9, 9, 0, 0, 0, 1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= number of nodes in each list <= 100
 * 0 <= Node.val <= 9
 * No leading zeros except the number 0 itself.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Converting to integers overflows quickly; add digit by digit instead, like on paper.
 * 2. Walk both lists together; digit = (a + b + carry) % 10, carry = (a + b + carry) / 10.
 * 3. Treat a missing node as 0 and keep going while either list or the carry is non-zero. Use a dummy head.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(max(m, n))    Space: O(1) besides the output
 *
 * Run: java AddTwoNumbers.java
 */
public class AddTwoNumbers {

    // ---- Provided: list node (do not change) ----
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ================= YOUR SOLUTION =================
    static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // TODO: write your solution here
        return null;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", toList(addTwoNumbers(build(2, 4, 3), build(5, 6, 4))), List.of(7, 0, 8));
        check("Example 2", toList(addTwoNumbers(build(0), build(0))), List.of(0));
        check("Example 3", toList(addTwoNumbers(build(9, 9, 9, 9, 9, 9, 9), build(9, 9, 9, 9))), List.of(8, 9, 9, 9, 0, 0, 0, 1));
        check("Final carry", toList(addTwoNumbers(build(5), build(5))), List.of(0, 1));
        check("Different lengths", toList(addTwoNumbers(build(1, 8), build(0))), List.of(1, 8));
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
