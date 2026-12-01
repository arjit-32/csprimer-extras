import java.util.*;

/**
 * Maximum Population Year                               [Easy]
 * Category : Difference Array & Sweep Line
 * Pattern  : Difference array over years (+1 at birth, -1 at death)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * logs[i] = [birth, death] describes a person alive in years birth up to
 * but NOT including death. Return the earliest year in which the number
 * of people alive is the highest.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : logs = [[1993, 1999], [2000, 2010]]
 *   Output: 1993
 *   Why   : Never overlap; both years peak at 1, earliest is 1993.
 *
 * Example 2
 *   Input : logs = [[1950, 1961], [1960, 1971], [1970, 1981]]
 *   Output: 1960
 *   Why   : Overlap at 1960 and 1970 (2 people); earliest is 1960.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= logs.length <= 100
 * 1950 <= birth < death <= 2050
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Counting the people alive for each year is O(years * n); fine here, but think bigger.
 * 2. Only birth (+1) and death (-1) events change the population.
 * 3. Mark +1 at birth and -1 at death in a difference array, then take a running sum and track the max.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n + years)    Space: O(years)
 *
 * Run: java MaximumPopulationYear.java
 */
public class MaximumPopulationYear {

    // ================= YOUR SOLUTION =================
    static int maximumPopulation(int[][] logs) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", maximumPopulation(new int[][]{{1993, 1999}, {2000, 2010}}), 1993);
        check("Example 2", maximumPopulation(new int[][]{{1950, 1961}, {1960, 1971}, {1970, 1981}}), 1960);
        check("Death year excluded", maximumPopulation(new int[][]{{2000, 2005}, {2005, 2010}}), 2000);
        check("Single person", maximumPopulation(new int[][]{{2020, 2021}}), 2020);
        check("Nested", maximumPopulation(new int[][]{{1950, 2050}, {1960, 1970}, {1965, 1975}}), 1965);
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
