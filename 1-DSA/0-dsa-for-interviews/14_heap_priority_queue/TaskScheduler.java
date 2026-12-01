import java.util.*;

/**
 * Task Scheduler                                        [Medium]
 * Category : Heap / Priority Queue
 * Pattern  : Greedy by frequency (max-heap or counting formula)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Each task is a letter and takes one time unit. Two runs of the SAME
 * task must be separated by at least n units (idle time is allowed).
 * Return the minimum total time needed to finish all tasks. Tasks may
 * run in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : tasks = [A, A, A, B, B, B], n = 2
 *   Output: 8
 *   Why   : A B idle A B idle A B
 *
 * Example 2
 *   Input : tasks = [A, A, A, B, B, B], n = 0
 *   Output: 6
 *
 * Example 3
 *   Input : tasks = [A,A,A,A,A,A,B,C,D,E,F,G], n = 2
 *   Output: 16
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= tasks.length <= 10^4
 * tasks[i] is an uppercase English letter
 * 0 <= n <= 100
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. The most frequent task decides the skeleton of the schedule.
 * 2. Simulate with a max-heap of counts and a cooldown queue.
 * 3. Or count: (maxFreq - 1) * (n + 1) + (number of tasks with max frequency), but never less than tasks.length.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(T) counting / O(T log 26) heap    Space: O(1)
 *
 * Run: java TaskScheduler.java
 */
public class TaskScheduler {

    // ================= YOUR SOLUTION =================
    static int leastInterval(char[] tasks, int n) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2), 8);
        check("No cooldown", leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 0), 6);
        check("Many distinct fillers", leastInterval(new char[]{'A', 'A', 'A', 'A', 'A', 'A', 'B', 'C', 'D', 'E', 'F', 'G'}, 2), 16);
        check("Single task", leastInterval(new char[]{'A'}, 5), 1);
        check("Idle slots needed", leastInterval(new char[]{'A', 'A'}, 2), 4);
        check("Tasks fill all gaps", leastInterval(new char[]{'A', 'A', 'B', 'B', 'C', 'C'}, 1), 6);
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
