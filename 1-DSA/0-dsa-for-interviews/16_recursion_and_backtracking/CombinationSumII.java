import java.util.*;

/**
 * Combination Sum II                                    [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking: each element once, skip duplicates at the same level
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Candidates may contain duplicates. Return all UNIQUE combinations
 * whose values sum to target. Each candidate (each array position)
 * may be used at most once. Combinations must not repeat.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : candidates = [10, 1, 2, 7, 6, 1, 5], target = 8
 *   Output: [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]
 *
 * Example 2
 *   Input : candidates = [2, 5, 2, 1, 2], target = 5
 *   Output: [[1, 2, 2], [5]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= candidates.length <= 100
 * 1 <= candidates[i] <= 50
 * 1 <= target <= 30
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Like Combination Sum, but move to i + 1 after choosing candidates[i].
 * 2. Sort first so equal numbers are adjacent.
 * 3. Skip candidates[i] if i > start and it equals candidates[i-1]; prune once the sum exceeds target.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(2^n)    Space: O(n) recursion
 *
 * Run: java CombinationSumII.java
 */
public class CombinationSumII {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8)), normalize(List.of(List.of(1, 7), List.of(2, 6), List.of(1, 2, 5), List.of(1, 1, 6))));
        check("Example 2", normalize(combinationSum2(new int[]{2, 5, 2, 1, 2}, 5)), normalize(List.of(List.of(1, 2, 2), List.of(5))));
        check("No combination", normalize(combinationSum2(new int[]{1}, 2)), normalize(List.of()));
        check("Single element used once", normalize(combinationSum2(new int[]{3, 1, 3, 5, 1, 1}, 8)), normalize(List.of(List.of(1, 1, 1, 5), List.of(1, 1, 3, 3), List.of(3, 5))));
        check("Target is one candidate", normalize(combinationSum2(new int[]{4, 4, 4}, 4)), normalize(List.of(List.of(4))));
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
