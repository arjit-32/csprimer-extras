import java.util.*;

/**
 * Subsets II                                            [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking + sort, skip equal values at the same depth
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * The array may contain DUPLICATE integers. Return all possible
 * subsets, but the result must not contain two subsets with the same
 * multiset of values. Any order is fine.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 2]
 *   Output: [[], [1], [2], [1,2], [2,2], [1,2,2]]
 *
 * Example 2
 *   Input : nums = [0]
 *   Output: [[], [0]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10
 * -10 <= nums[i] <= 10
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Same as Subsets, but [1,2] built from the first 2 or the second 2 would repeat.
 * 2. Sort the array so equal values are adjacent.
 * 3. In the loop-based backtrack, skip nums[i] when i > start and nums[i] == nums[i-1].
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * 2^n)    Space: O(n) recursion
 *
 * Run: java SubsetsII.java
 */
public class SubsetsII {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> subsetsWithDup(int[] nums) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(subsetsWithDup(new int[]{1, 2, 2})), normalize(List.of(List.of(1, 2), List.of(2), List.of(1), List.of(1, 2, 2), List.of(2, 2), List.of())));
        check("Example 2", normalize(subsetsWithDup(new int[]{0})), normalize(List.of(List.of(0), List.of())));
        check("All equal", normalize(subsetsWithDup(new int[]{4, 4, 4})), normalize(List.of(List.of(4, 4), List.of(4, 4, 4), List.of(), List.of(4))));
        check("Mixed duplicates", normalize(subsetsWithDup(new int[]{4, 4, 4, 1, 4})), normalize(List.of(List.of(4, 4), List.of(1, 4, 4, 4, 4), List.of(1, 4, 4), List.of(4, 4, 4, 4), List.of(1, 4), List.of(4), List.of(4, 4, 4), List.of(1), List.of(1, 4, 4, 4), List.of())));
        check("Unsorted input", normalize(subsetsWithDup(new int[]{2, 1, 2})), normalize(List.of(List.of(1, 2), List.of(2), List.of(1), List.of(1, 2, 2), List.of(2, 2), List.of())));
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
