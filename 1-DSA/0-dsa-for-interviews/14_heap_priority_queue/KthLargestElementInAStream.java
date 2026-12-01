import java.util.*;

/**
 * Kth Largest Element in a Stream                       [Easy]
 * Category : Heap / Priority Queue
 * Pattern  : Min-heap of fixed size k
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design a class that tracks the k-th largest value in a stream of
 * integers. The constructor receives k and the initial numbers. Each
 * call to add(val) inserts val and returns the current k-th largest
 * element (k-th in sorted order, duplicates counted).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : k = 3, nums = [4, 5, 8, 2]; add(3), add(5), add(10), add(9), add(4)
 *   Output: [4, 5, 5, 8, 8]
 *
 * Example 2
 *   Input : k = 1, nums = []; add(-3), add(-2), add(-4), add(0), add(4)
 *   Output: [-3, -2, -2, 0, 4]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= k <= 10^4
 * 0 <= nums.length <= 10^4
 * -10^4 <= nums[i], val <= 10^4
 * At least k elements exist whenever add() is called
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Sorting after each insert is O(n log n) per call; too slow for long streams.
 * 2. Only the k largest values matter. Which heap keeps the k largest?
 * 3. Keep a MIN-heap of size k: its root is the k-th largest. Pop when size exceeds k.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log k) per add    Space: O(k)
 *
 * Run: java KthLargestElementInAStream.java
 */
public class KthLargestElementInAStream {

    // ================= YOUR SOLUTION =================
    static class KthLargest {
        KthLargest(int k, int[] nums) {
            // TODO: write your solution here
        }

        int add(int val) {
            // TODO: write your solution here
            return 0;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        KthLargest kl = new KthLargest(3, new int[]{4, 5, 8, 2});
        check("add(3)", kl.add(3), 4);
        check("add(5)", kl.add(5), 5);
        check("add(10)", kl.add(10), 5);
        check("add(9)", kl.add(9), 8);
        check("add(4)", kl.add(4), 8);

        KthLargest k1 = new KthLargest(1, new int[]{});
        check("add(-3)", k1.add(-3), -3);
        check("add(-2)", k1.add(-2), -2);
        check("add(-4)", k1.add(-4), -2);
        check("add(0)", k1.add(0), 0);
        check("add(4)", k1.add(4), 4);

        KthLargest k2 = new KthLargest(2, new int[]{0});
        check("add(-1)", k2.add(-1), -1);
        check("add(1)", k2.add(1), 0);
        check("add(-2)", k2.add(-2), 0);
        check("add(-4)", k2.add(-4), 0);
        check("add(3)", k2.add(3), 1);
        summary();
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
