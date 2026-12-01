import java.util.*;

/**
 * Walls and Gates                                       [Medium]
 * Category : Graphs (BFS, DFS & Topological Sort)
 * Pattern  : Multi-source BFS from all gates at once
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * A grid of rooms contains -1 (wall), 0 (gate) and INF = 2147483647
 * (empty room). Fill each empty room with the number of steps to its
 * nearest gate (moving up/down/left/right, never through walls). If a
 * room cannot reach any gate, leave it as INF. Modify the grid in place.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : rooms = [[INF,-1,0,INF],
 *                    [INF,INF,INF,-1],
 *                    [INF,-1,INF,-1],
 *                    [0,-1,INF,INF]]
 *   Output: [[3,-1,0,1],
 *            [2,2,1,-1],
 *            [1,-1,2,-1],
 *            [0,-1,3,4]]
 *
 * Example 2
 *   Input : rooms = [[0,INF,INF]]
 *   Output: [[0,1,2]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= rows, cols <= 250
 * rooms[i][j] is -1, 0 or 2147483647
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Running a BFS from every empty room is O(cells^2). Reverse it.
 * 2. Start from the gates instead; the first time BFS reaches a room is its shortest distance.
 * 3. Push all gates into one queue, expand level by level, only enter cells still equal to INF.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(rows * cols)    Space: O(rows * cols)
 *
 * Run: java WallsAndGates.java
 */
public class WallsAndGates {

    // ================= YOUR SOLUTION =================
    static void wallsAndGates(int[][] rooms) {
        // TODO: write your solution here (modify rooms in place)
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        int[][] r1 = {{INF, -1, 0, INF}, {INF, INF, INF, -1}, {INF, -1, INF, -1}, {0, -1, INF, INF}};
        wallsAndGates(r1);
        check("Example 1", r1, new int[][]{{3, -1, 0, 1}, {2, 2, 1, -1}, {1, -1, 2, -1}, {0, -1, 3, 4}});

        int[][] r2 = {{0, INF, INF}};
        wallsAndGates(r2);
        check("Example 2", r2, new int[][]{{0, 1, 2}});

        int[][] r3 = {{INF, -1}, {-1, INF}};
        wallsAndGates(r3);
        check("Unreachable stays INF", r3, new int[][]{{INF, -1}, {-1, INF}});
        summary();
    }

    static final int INF = 2147483647;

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
