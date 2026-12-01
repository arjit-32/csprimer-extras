import java.util.*;

/**
 * Detect Squares                                        [Medium]
 * Category : Matrix & Grid Simulation
 * Pattern  : Hash map of point counts; use a diagonal point to find the other two corners
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design a structure that receives a stream of points on the plane
 * (duplicates allowed). add(point) stores a point. count(point)
 * returns how many ways you can pick three stored points which,
 * together with the query point, form an axis-aligned square with
 * positive area. Duplicate points count as different choices.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : add [3,10], add [11,2], add [3,2], count [11,10]
 *   Output: 1
 *   Why   : Points (3,10), (11,2), (3,2) and (11,10) form a square of side 8.
 *
 * Example 2
 *   Input : ... count [14,8]
 *   Output: 0
 *   Why   : No square has (14,8) as a corner.
 *
 * Example 3
 *   Input : ... add [11,2] again, count [11,10]
 *   Output: 2
 *   Why   : The duplicate (11,2) gives a second distinct choice of points.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * point = [x, y]
 * 0 <= x, y <= 1000
 * At most 3000 calls to add and count in total
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: for each query try every triple of stored points, O(n^3).
 * 2. Squares are axis-aligned, so the query point and a stored DIAGONAL
 *    point (same |dx| == |dy|, dx != 0) determine the other two corners.
 * 3. Keep a map point -> count; for each diagonal candidate multiply counts
 *    of the two other corners and the candidate itself.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * add: O(1)    count: O(n) over stored distinct points    Space: O(n)
 *
 * Run: java DetectSquares.java
 */
public class DetectSquares {

    // ================= YOUR SOLUTION =================
    // (named DetectSquaresImpl because a nested class cannot share its outer class's name)
    static class DetectSquaresImpl {
        DetectSquaresImpl() {
            // TODO: initialise your data structures here
        }

        /** Add a point [x, y]. Duplicates are allowed and counted separately. */
        void add(int[] point) {
            // TODO: write your solution here
        }

        /** Number of ways to pick 3 stored points that, with `point`, form an axis-aligned square of positive area. */
        int count(int[] point) {
            // TODO: write your solution here
            return 0;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        DetectSquaresImpl ds = new DetectSquaresImpl();
        ds.add(new int[]{3, 10});
        ds.add(new int[]{11, 2});
        ds.add(new int[]{3, 2});
        check("count [11, 10]", ds.count(new int[]{11, 10}), 1);
        check("count [14, 8]", ds.count(new int[]{14, 8}), 0);
        ds.add(new int[]{11, 2});
        check("count [11, 10]", ds.count(new int[]{11, 10}), 2);
        check("count [3, 2]", ds.count(new int[]{3, 2}), 0);
        ds.add(new int[]{3, 10});
        check("count [11, 10]", ds.count(new int[]{11, 10}), 4);
        ds.add(new int[]{5, 5});
        check("count [5, 5]", ds.count(new int[]{5, 5}), 0);
        check("count [100, 100]", ds.count(new int[]{100, 100}), 0);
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
