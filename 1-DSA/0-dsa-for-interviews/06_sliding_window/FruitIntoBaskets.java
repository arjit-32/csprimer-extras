import java.util.*;

/**
 * Fruit Into Baskets                                    [Medium]
 * Category : Sliding Window
 * Pattern  : Longest window with at most 2 distinct values
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * fruits[i] is the type of fruit on tree i, in a row. You walk
 * right starting from any tree and pick exactly one fruit per
 * tree, but you only have two baskets and each basket holds a
 * single type. Stop when you reach a tree whose fruit fits neither
 * basket. Return the maximum number of fruits you can pick.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : fruits = [1, 2, 1]
 *   Output: 3
 *   Why   : All three trees: types 1 and 2.
 *
 * Example 2
 *   Input : fruits = [0, 1, 2, 2]
 *   Output: 3
 *   Why   : Best is [1,2,2] starting at index 1.
 *
 * Example 3
 *   Input : fruits = [1, 2, 3, 2, 2]
 *   Output: 4
 *   Why   : Best is [2,3,2,2] starting at index 1.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= fruits.length <= 10^5
 * 0 <= fruits[i] < fruits.length
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. This is the longest contiguous subarray with at most two distinct
 *    values.
 * 2. Slide a window; keep a map of fruit type -> count inside the window.
 * 3. When the map holds 3 types, shrink from the left until one type
 *    disappears.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java FruitIntoBaskets.java
 */
public class FruitIntoBaskets {

    // ================= YOUR SOLUTION =================
    static int totalFruit(int[] fruits) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", totalFruit(new int[]{1, 2, 1}), 3);
        check("Example 2", totalFruit(new int[]{0, 1, 2, 2}), 3);
        check("Example 3", totalFruit(new int[]{1, 2, 3, 2, 2}), 4);
        check("Edge 1", totalFruit(new int[]{1}), 1);
        check("Edge 2", totalFruit(new int[]{3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}), 5);
        check("Edge 3", totalFruit(new int[]{5, 5, 5, 5}), 4);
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
