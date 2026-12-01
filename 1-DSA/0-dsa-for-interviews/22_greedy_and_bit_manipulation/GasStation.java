import java.util.*;

/**
 * Gas Station                                           [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Greedy with running tank: if total gas >= total cost, restart after any failure
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Gas stations are arranged in a circle. Station i offers gas[i] units and
 * the trip from station i to station i+1 costs cost[i] units. The tank
 * starts empty. Return the index of the station from which you can drive
 * once around the full circle, or -1 if impossible. A valid answer, when
 * it exists, is unique.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : gas = [1,2,3,4,5], cost = [3,4,5,1,2]
 *   Output: 3
 *   Why   : Start at 3: the tank never goes negative around the loop.
 *
 * Example 2
 *   Input : gas = [2,3,4], cost = [3,4,3]
 *   Output: -1
 *   Why   : Total gas 9 < total cost 10.
 *
 * Example 3
 *   Input : gas = [5], cost = [4]
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == gas.length == cost.length
 * 1 <= n <= 10^5
 * 0 <= gas[i], cost[i] <= 10^4
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Trying every start while simulating the loop is O(n^2).
 * 2. If total gas < total cost the answer is -1; otherwise some start works.
 * 3. Sweep once: if the tank goes negative at station i, no start in [start, i] works, so set start = i + 1 and reset the tank.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java GasStation.java
 */
public class GasStation {

    // ================= YOUR SOLUTION =================
    static int canCompleteCircuit(int[] gas, int[] cost) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}), 3);
        check("Example 2", canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}), -1);
        check("Example 3", canCompleteCircuit(new int[]{5}, new int[]{4}), 0);
        check("Single, not enough", canCompleteCircuit(new int[]{4}, new int[]{5}), -1);
        check("Late start", canCompleteCircuit(new int[]{5, 1, 2, 3, 4}, new int[]{4, 4, 1, 5, 1}), 4);
        check("Exact balance", canCompleteCircuit(new int[]{3, 3, 4}, new int[]{3, 4, 3}), 2);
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
