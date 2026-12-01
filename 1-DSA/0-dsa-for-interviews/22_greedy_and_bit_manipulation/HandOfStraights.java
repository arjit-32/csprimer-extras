import java.util.*;

/**
 * Hand of Straights                                     [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Greedy on the smallest card with a count map (TreeMap / sorted counts)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given cards (integers) in hand and a group size, decide whether the whole
 * hand can be rearranged into groups of exactly groupSize cards, each
 * group made of consecutive values.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
 *   Output: true
 *   Why   : [1,2,3], [2,3,4], [6,7,8].
 *
 * Example 2
 *   Input : hand = [1,2,3,4,5], groupSize = 4
 *   Output: false
 *   Why   : 5 cards cannot form groups of 4.
 *
 * Example 3
 *   Input : hand = [1], groupSize = 1
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= hand.length <= 10^4
 * 0 <= hand[i] <= 10^9
 * 1 <= groupSize <= hand.length
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. If hand.length is not divisible by groupSize, the answer is false.
 * 2. The smallest remaining card MUST start a group, so there is no choice to make.
 * 3. Count the cards; repeatedly take the smallest value x and remove x, x+1, ..., x+groupSize-1, failing if any is missing.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(n)
 *
 * Run: java HandOfStraights.java
 */
public class HandOfStraights {

    // ================= YOUR SOLUTION =================
    static boolean isNStraightHand(int[] hand, int groupSize) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isNStraightHand(new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8}, 3), true);
        check("Example 2", isNStraightHand(new int[]{1, 2, 3, 4, 5}, 4), false);
        check("Example 3", isNStraightHand(new int[]{1}, 1), true);
        check("Group of one", isNStraightHand(new int[]{5, 3, 9}, 1), true);
        check("Gap in values", isNStraightHand(new int[]{8, 10, 12}, 3), false);
        check("Duplicates", isNStraightHand(new int[]{1, 1, 2, 2, 3, 3}, 3), true);
        check("Broken chain", isNStraightHand(new int[]{1, 2, 3, 3, 4, 6}, 3), false);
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
