import java.util.*;

/**
 * Course Schedule                                       [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Cycle detection in a directed graph (Kahn's topological sort / DFS colors)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * There are numCourses courses labelled 0..numCourses-1. Each pair
 * [a, b] in prerequisites means you must take course b before course a.
 * Return true if it is possible to finish all courses, i.e. the
 * prerequisite graph has no cycle.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : numCourses = 2, prerequisites = [[1,0]]
 *   Output: true
 *   Why   : take 0, then 1.
 *
 * Example 2
 *   Input : numCourses = 2, prerequisites = [[1,0],[0,1]]
 *   Output: false
 *   Why   : each course needs the other first.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= numCourses <= 2000
 * 0 <= prerequisites.length <= 5000
 * All pairs are distinct
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Model courses as nodes and prerequisites as directed edges.
 * 2. Finishing everything is possible exactly when the graph is acyclic.
 * 3. Kahn's algorithm: repeatedly remove nodes with in-degree 0; or DFS with visiting/visited states.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(V + E)    Space: O(V + E)
 *
 * Run: java CourseSchedule.java
 */
public class CourseSchedule {

    // ================= YOUR SOLUTION =================
    static boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", canFinish(2, new int[][]{{1, 0}}), true);
        check("Example 2", canFinish(2, new int[][]{{1, 0}, {0, 1}}), false);
        check("No prerequisites", canFinish(1, new int[][]{}), true);
        check("Self loop", canFinish(1, new int[][]{{0, 0}}), false);
        check("Diamond", canFinish(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}), true);
        check("Three-cycle", canFinish(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}), false);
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
