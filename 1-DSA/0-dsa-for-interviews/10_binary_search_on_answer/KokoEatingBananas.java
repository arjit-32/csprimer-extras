import java.util.*;

/**
 * Koko Eating Bananas                                   [Medium]
 * Category : Binary Search on Answer
 * Pattern  : Binary search the answer (speed) with a feasibility check
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * There are piles of bananas; piles[i] is the size of pile i. Koko eats at
 * a constant speed of k bananas per hour. Each hour she picks one pile and
 * eats up to k bananas from it (if the pile has fewer, she finishes it and
 * wastes the rest of the hour). She must finish everything within h hours.
 * Return the minimum integer speed k that works.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : piles = [3, 6, 7, 11], h = 8
 *   Output: 4
 *
 * Example 2
 *   Input : piles = [30, 11, 23, 4, 20], h = 5
 *   Output: 30
 *
 * Example 3
 *   Input : piles = [30, 11, 23, 4, 20], h = 6
 *   Output: 23
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= piles.length <= 10^4
 * piles.length <= h <= 10^9
 * 1 <= piles[i] <= 10^9
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Try every speed from 1 upward and simulate: correct but far too slow.
 * 2. If speed k is enough, any bigger speed also is: feasibility is monotonic.
 * 3. Binary search k in [1, max(piles)]; hours needed = sum of ceil(pile / k). Beware int overflow of the sum.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log(max pile))    Space: O(1)
 *
 * Run: java KokoEatingBananas.java
 */
public class KokoEatingBananas {

    // ================= YOUR SOLUTION =================
    static int minEatingSpeed(int[] piles, int h) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", minEatingSpeed(new int[]{3, 6, 7, 11}, 8), 4);
        check("Example 2", minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5), 30);
        check("Example 3", minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6), 23);
        check("Single pile, one hour", minEatingSpeed(new int[]{1}, 1), 1);
        check("Ample time", minEatingSpeed(new int[]{1, 1, 1, 1}, 8), 1);
        check("Large values", minEatingSpeed(new int[]{312884470}, 312884469), 2);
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
