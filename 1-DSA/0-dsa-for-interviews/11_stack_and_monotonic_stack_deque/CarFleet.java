import java.util.*;

/**
 * Car Fleet                                             [Medium]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Sort by position, compute arrival times, count strictly increasing times with a stack
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Cars drive along a single lane toward a destination at miles = target.
 * position[i] and speed[i] describe car i. A car cannot pass the car in
 * front: it catches up and then travels at the slower car's speed, forming
 * a fleet (fleets arriving together count as one). A car that catches a
 * fleet exactly at the destination still joins it. Return the number of
 * distinct fleets that arrive at the destination.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : target = 12, position = [10, 8, 0, 5, 3], speed = [2, 4, 1, 1, 3]
 *   Output: 3
 *   Why   : fleets are {10, 8}, {5, 3} and {0}.
 *
 * Example 2
 *   Input : target = 10, position = [3], speed = [3]
 *   Output: 1
 *
 * Example 3
 *   Input : target = 100, position = [0, 2, 4], speed = [4, 2, 1]
 *   Output: 1
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * n == position.length == speed.length, 1 <= n <= 10^5
 * 0 < target <= 10^6
 * 0 <= position[i] < target, all positions distinct
 * 0 < speed[i] <= 10^6
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Process cars from the one closest to the target backwards.
 * 2. Compute each car's time to reach the target alone: (target - pos) / speed (use double).
 * 3. A car whose time is <= the time of the fleet ahead joins it; otherwise it starts a new fleet. A stack (or a single "slowest so far" value) tracks this.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n log n)    Space: O(n)
 *
 * Run: java CarFleet.java
 */
public class CarFleet {

    // ================= YOUR SOLUTION =================
    static int carFleet(int target, int[] position, int[] speed) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", carFleet(12, new int[]{10, 8, 0, 5, 3}, new int[]{2, 4, 1, 1, 3}), 3);
        check("Example 2", carFleet(10, new int[]{3}, new int[]{3}), 1);
        check("Example 3", carFleet(100, new int[]{0, 2, 4}, new int[]{4, 2, 1}), 1);
        check("Never catch up", carFleet(10, new int[]{6, 8}, new int[]{3, 2}), 2);
        check("Same speed, no merging", carFleet(20, new int[]{0, 4, 8}, new int[]{1, 1, 1}), 3);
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
