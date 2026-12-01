import java.util.*;

/**
 * Course Schedule II                                    [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Topological sort (Kahn's BFS or DFS post-order)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * There are numCourses courses labelled 0..numCourses-1. Each pair
 * [a, b] in prerequisites means course b must be taken before course a.
 * Return one valid order in which to take all courses. If no valid order
 * exists (the graph has a cycle), return an empty array.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : numCourses = 2, prerequisites = [[1,0]]
 *   Output: [0,1]
 *
 * Example 2
 *   Input : numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
 *   Output: [0,1,2,3] or [0,2,1,3]
 *   Why   : 0 first, 3 last; 1 and 2 can swap.
 *
 * Example 3
 *   Input : numCourses = 2, prerequisites = [[1,0],[0,1]]
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= numCourses <= 2000
 * 0 <= prerequisites.length <= numCourses * (numCourses - 1)
 * All pairs are distinct
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. This is Course Schedule, but you must also produce the order.
 * 2. Courses with no remaining prerequisites can be taken now; taking one unlocks its dependants.
 * 3. Kahn's algorithm: append nodes as their in-degree hits 0; if fewer than numCourses are output, there is a cycle.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(V + E)    Space: O(V + E)
 *
 * Run: java CourseScheduleII.java
 */
public class CourseScheduleII {

    // ================= YOUR SOLUTION =================
    static int[] findOrder(int numCourses, int[][] prerequisites) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        // Several orders can be valid, so validate the returned order instead of comparing it.
        int[][] p1 = {{1, 0}};
        check("Example 1", isValidOrder(2, p1, findOrder(2, p1)), true);
        int[][] p2 = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        check("Example 2", isValidOrder(4, p2, findOrder(4, p2)), true);
        check("Example 3 (cycle)", findOrder(2, new int[][]{{1, 0}, {0, 1}}), new int[0]);
        check("Single course", findOrder(1, new int[][]{}), new int[]{0});
        int[][] p3 = {{0, 1}, {1, 2}, {2, 3}};
        check("Chain", findOrder(4, p3), new int[]{3, 2, 1, 0});
        check("Independent courses", isValidOrder(3, new int[][]{}, findOrder(3, new int[][]{})), true);
        summary();
    }

    // ---- helper: an order is valid if it is a permutation and respects every prerequisite ----
    static boolean isValidOrder(int n, int[][] prereqs, int[] order) {
        if (order == null || order.length != n) return false;
        int[] pos = new int[n];
        Arrays.fill(pos, -1);
        for (int i = 0; i < n; i++) {
            if (order[i] < 0 || order[i] >= n || pos[order[i]] != -1) return false;
            pos[order[i]] = i;
        }
        for (int[] p : prereqs) if (pos[p[1]] > pos[p[0]]) return false;
        return true;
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
