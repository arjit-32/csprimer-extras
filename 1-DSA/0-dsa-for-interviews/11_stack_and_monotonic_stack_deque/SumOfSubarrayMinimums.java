import java.util.*;

/**
 * Sum of Subarray Minimums                              [Medium]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Monotonic stack: previous-smaller / next-smaller to count subarrays per element
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * For every contiguous subarray of arr take its minimum, and return the
 * sum of all those minimums modulo 1_000_000_007.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : arr = [3, 1, 2, 4]
 *   Output: 17
 *   Why   : minimums of the 10 subarrays are 3,1,2,4,1,1,2,1,1,1 -> 17.
 *
 * Example 2
 *   Input : arr = [11, 81, 94, 43, 3]
 *   Output: 444
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= arr.length <= 3 * 10^4
 * 1 <= arr[i] <= 3 * 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Enumerating all subarrays is O(n^2) or worse.
 * 2. Flip the question: for each arr[i], how many subarrays have it as their minimum?
 * 3. Find the distance left to the previous smaller element and right to the next smaller-or-equal one (break ties on one side only) with a monotonic stack; add arr[i] * left * right. Use long and mod.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java SumOfSubarrayMinimums.java
 */
public class SumOfSubarrayMinimums {

    // ================= YOUR SOLUTION =================
    static int sumSubarrayMins(int[] arr) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", sumSubarrayMins(new int[]{3, 1, 2, 4}), 17);
        check("Example 2", sumSubarrayMins(new int[]{11, 81, 94, 43, 3}), 444);
        check("Single element", sumSubarrayMins(new int[]{1}), 1);
        check("Duplicates", sumSubarrayMins(new int[]{71, 55, 82, 55}), 593);
        check("All equal", sumSubarrayMins(new int[]{2, 2, 2}), 12);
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
