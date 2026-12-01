import java.util.*;

/**
 * Move Zeroes                                           [Easy]
 * Category : Two Pointers
 * Pattern  : Read/write pointers that compact non-zeros in place
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Rearrange nums in place so that all zeros end up at the back,
 * while the non-zero elements keep their original relative order.
 * Do not allocate a second array.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [0, 1, 0, 3, 12]
 *   Output: [1, 3, 12, 0, 0]
 *   Why   : Zeros move to the end; 1, 3, 12 keep their order.
 *
 * Example 2
 *   Input : nums = [0]
 *   Output: [0]
 *
 * Example 3
 *   Input : nums = [1, 2, 3]
 *   Output: [1, 2, 3]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^4
 * -2^31 <= nums[i] <= 2^31 - 1
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: copy non-zeros to a new list, pad with zeros. That uses
 *    O(n) extra space.
 * 2. Keep a write index for the next slot a non-zero should go to.
 * 3. Scan with a read index; when nums[read] != 0, swap/copy it to the
 *    write index and advance write.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java MoveZeroes.java
 */
public class MoveZeroes {

    // ================= YOUR SOLUTION =================
    static void moveZeroes(int[] nums) {
        // TODO: write your solution here
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        { int[] a = new int[]{0, 1, 0, 3, 12}; moveZeroes(a); check("Example 1", a, new int[]{1, 3, 12, 0, 0}); }
        { int[] a = new int[]{0}; moveZeroes(a); check("Example 2", a, new int[]{0}); }
        { int[] a = new int[]{1, 2, 3}; moveZeroes(a); check("Example 3", a, new int[]{1, 2, 3}); }
        { int[] a = new int[]{0, 0, 0}; moveZeroes(a); check("Edge 1", a, new int[]{0, 0, 0}); }
        { int[] a = new int[]{4, 0, 5, 0, 0, 6}; moveZeroes(a); check("Edge 2", a, new int[]{4, 5, 6, 0, 0, 0}); }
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
