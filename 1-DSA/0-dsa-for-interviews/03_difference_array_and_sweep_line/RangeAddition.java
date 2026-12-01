import java.util.*;

/**
 * Range Addition                                        [Medium]
 * Category : Difference Array & Sweep Line
 * Pattern  : Difference array
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Start with an array of `length` zeros. Each update is [start, end, inc]
 * and adds inc to every element from index start to end (both inclusive).
 * Apply all updates and return the final array.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : length = 5, updates = [[1, 3, 2], [2, 4, 3], [0, 2, -2]]
 *   Output: [-2, 0, 3, 5, 3]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= length <= 10^5
 * 0 <= updates.length <= 10^4
 * 0 <= start <= end < length
 * -1000 <= inc <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Applying every update element by element costs O(length * updates).
 * 2. Only the ends of a range matter: add inc at start and subtract inc just after end.
 * 3. Mark updates in a difference array of size length, then prefix-sum it once.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(length + updates)    Space: O(1) extra (output not counted)
 *
 * Run: java RangeAddition.java
 */
public class RangeAddition {

    // ================= YOUR SOLUTION =================
    static int[] getModifiedArray(int length, int[][] updates) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", getModifiedArray(5, new int[][]{{1, 3, 2}, {2, 4, 3}, {0, 2, -2}}), new int[]{-2, 0, 3, 5, 3});
        check("No updates", getModifiedArray(3, new int[0][]), new int[]{0, 0, 0});
        check("Whole range", getModifiedArray(4, new int[][]{{0, 3, 5}}), new int[]{5, 5, 5, 5});
        check("Update at last index", getModifiedArray(3, new int[][]{{2, 2, 7}, {0, 2, 1}}), new int[]{1, 1, 8});
        check("Negative increments", getModifiedArray(4, new int[][]{{1, 2, -4}, {0, 1, 4}}), new int[]{4, 0, -4, 0});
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
