import java.util.*;

/**
 * Sort Colors (Dutch National Flag)                     [Medium]
 * Category : Two Pointers
 * Pattern  : Three-way partition with low / mid / high pointers
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * nums holds only the values 0, 1 and 2 (colors red, white, blue).
 * Sort it in place so all 0s come first, then 1s, then 2s. Do it
 * without calling a library sort and, ideally, in one pass.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [2, 0, 2, 1, 1, 0]
 *   Output: [0, 0, 1, 1, 2, 2]
 *
 * Example 2
 *   Input : nums = [2, 0, 1]
 *   Output: [0, 1, 2]
 *
 * Example 3
 *   Input : nums = [0]
 *   Output: [0]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == nums.length
 * 1 <= n <= 300
 * nums[i] is 0, 1 or 2
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: count each value, then overwrite the array (two passes).
 * 2. Single pass: keep a region of 0s on the left, 2s on the right,
 *    unknowns in the middle.
 * 3. Maintain low, mid, high. Swap 0s to low, 2s to high; only advance mid
 *    after handling a 0 or 1.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java SortColors.java
 */
public class SortColors {

    // ================= YOUR SOLUTION =================
    static void sortColors(int[] nums) {
        // TODO: write your solution here
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        { int[] a = new int[]{2, 0, 2, 1, 1, 0}; sortColors(a); check("Example 1", a, new int[]{0, 0, 1, 1, 2, 2}); }
        { int[] a = new int[]{2, 0, 1}; sortColors(a); check("Example 2", a, new int[]{0, 1, 2}); }
        { int[] a = new int[]{0}; sortColors(a); check("Example 3", a, new int[]{0}); }
        { int[] a = new int[]{1, 1, 1}; sortColors(a); check("Edge 1", a, new int[]{1, 1, 1}); }
        { int[] a = new int[]{2, 2, 1, 1, 0, 0}; sortColors(a); check("Edge 2", a, new int[]{0, 0, 1, 1, 2, 2}); }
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
