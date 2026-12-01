import java.util.*;

/**
 * Last Stone Weight                                     [Easy]
 * Category : Heap / Priority Queue
 * Pattern  : Max-heap: repeatedly take the two largest
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Each turn, take the two heaviest stones with weights x >= y and
 * smash them: if x == y both vanish, otherwise a stone of weight x - y
 * remains. Return the weight of the last stone, or 0 if none is left.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : stones = [2, 7, 4, 1, 8, 1]
 *   Output: 1
 *   Why   : 8,7 -> 1; 4,2 -> 2; 2,1 -> 1; 1,1 -> 0; one stone of weight 1 remains.
 *
 * Example 2
 *   Input : stones = [1]
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= stones.length <= 30
 * 1 <= stones[i] <= 1000
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. You always need the current maximum, twice per round.
 * 2. Re-sorting every round works but is wasteful.
 * 3. Use a max-heap (PriorityQueue with reverse order); push back the difference if non-zero.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(n)
 *
 * Run: java LastStoneWeight.java
 */
public class LastStoneWeight {

    // ================= YOUR SOLUTION =================
    static int lastStoneWeight(int[] stones) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1}), 1);
        check("Single stone", lastStoneWeight(new int[]{1}), 1);
        check("Two equal stones", lastStoneWeight(new int[]{2, 2}), 0);
        check("Duplicates", lastStoneWeight(new int[]{10, 4, 2, 10}), 2);
        check("All equal, odd count", lastStoneWeight(new int[]{3, 3, 3}), 3);
        check("Two stones", lastStoneWeight(new int[]{7, 3}), 4);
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
