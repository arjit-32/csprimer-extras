import java.util.*;

/**
 * Combination Sum                                       [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking with unlimited reuse of each candidate
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given distinct positive integers (candidates) and a target, return
 * every UNIQUE combination of candidates that sums to target. A
 * candidate may be used any number of times. Two combinations are
 * different if some value is used a different number of times.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : candidates = [2, 3, 6, 7], target = 7
 *   Output: [[2, 2, 3], [7]]
 *
 * Example 2
 *   Input : candidates = [2, 3, 5], target = 8
 *   Output: [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
 *
 * Example 3
 *   Input : candidates = [2], target = 1
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= candidates.length <= 30
 * 2 <= candidates[i] <= 40, all distinct
 * 1 <= target <= 40
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. At each step you choose a candidate; reuse is allowed, so stay on the same index after choosing.
 * 2. To avoid duplicate combinations such as [2,3] and [3,2], only choose candidates at index >= current.
 * 3. Stop when the remaining sum is 0 (record) or negative (prune).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(N^(T/M)) worst case    Space: O(T/M) recursion depth
 *
 * Run: java CombinationSum.java
 */
public class CombinationSum {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> combinationSum(int[] candidates, int target) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(combinationSum(new int[]{2, 3, 6, 7}, 7)), normalize(List.of(List.of(2, 2, 3), List.of(7))));
        check("Example 2", normalize(combinationSum(new int[]{2, 3, 5}, 8)), normalize(List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5))));
        check("No combination", normalize(combinationSum(new int[]{2}, 1)), normalize(List.of()));
        check("Single candidate reused", normalize(combinationSum(new int[]{3}, 9)), normalize(List.of(List.of(3, 3, 3))));
        check("Target equals candidate", normalize(combinationSum(new int[]{7, 3, 2}, 7)), normalize(List.of(List.of(7), List.of(3, 2, 2))));
        check("Several answers", normalize(combinationSum(new int[]{2, 3, 4}, 6)), normalize(List.of(List.of(2, 2, 2), List.of(2, 4), List.of(3, 3))));
        summary();
    }

    // ---- helper: the order of results is unspecified, so sort each inner list, then the outer list ----
    static List<List<Integer>> normalize(List<List<Integer>> lists) {
        List<List<Integer>> res = new ArrayList<>();
        for (List<Integer> l : lists) {
            List<Integer> c = new ArrayList<>(l);
            Collections.sort(c);
            res.add(c);
        }
        res.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++)
                if (!a.get(i).equals(b.get(i))) return Integer.compare(a.get(i), b.get(i));
            return Integer.compare(a.size(), b.size());
        });
        return res;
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
