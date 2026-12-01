import java.util.*;

/**
 * Aggressive Cows                                       [Hard]
 * Category : Binary Search on Answer
 * Pattern  : Binary search the answer (distance) maximising the minimum gap
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * You have stalls at the given integer positions (unsorted) and must
 * place a given number of cows in distinct stalls so that the MINIMUM
 * distance between any two cows is as large as possible. Return that
 * largest possible minimum distance.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : stalls = [1, 2, 4, 8, 9], cows = 3
 *   Output: 3
 *   Why   : cows at 1, 4, 8 (gaps 3 and 4).
 *
 * Example 2
 *   Input : stalls = [10, 1, 2, 7, 5], cows = 3
 *   Output: 4
 *   Why   : cows at 1, 5, 10 (gaps 4 and 5).
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 2 <= cows <= stalls.length <= 10^5
 * 0 <= stalls[i] <= 10^9, positions are distinct
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Sort the stalls first. Trying every distance from 1 up is too slow.
 * 2. If cows can be placed with minimum gap d, they can also be placed with any smaller gap.
 * 3. Binary search d in [1, last - first]; greedily place a cow whenever the gap from the previous cow is >= d and count placements.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n + n log(max position))    Space: O(1)
 *
 * Run: java AggressiveCows.java
 */
public class AggressiveCows {

    // ================= YOUR SOLUTION =================
    static int aggressiveCows(int[] stalls, int cows) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", aggressiveCows(new int[]{1, 2, 4, 8, 9}, 3), 3);
        check("Example 2", aggressiveCows(new int[]{10, 1, 2, 7, 5}, 3), 4);
        check("Far apart", aggressiveCows(new int[]{5, 17, 100, 11}, 2), 95);
        check("Every stall used", aggressiveCows(new int[]{1, 2, 3}, 3), 1);
        check("Two stalls", aggressiveCows(new int[]{1, 5}, 2), 4);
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
