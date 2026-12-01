import java.util.*;

/**
 * Subsets                                               [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking: include / exclude each element
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an array of UNIQUE integers, return all possible subsets
 * (the power set), including the empty subset and the full array.
 * The subsets may be returned in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 3]
 *   Output: [[], [1], [2], [3], [1,2], [1,3], [2,3], [1,2,3]]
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
 * All elements are unique
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. There are 2^n subsets: every element is either in or out.
 * 2. Recurse over the index: branch on "skip nums[i]" and "take nums[i]".
 * 3. Backtrack: add the element, recurse, remove it. Record the current list when you reach the end.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * 2^n)    Space: O(n) recursion (excluding output)
 *
 * Run: java Subsets.java
 */
public class Subsets {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> subsets(int[] nums) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(subsets(new int[]{1, 2, 3})), normalize(List.of(List.of(), List.of(1), List.of(2), List.of(3), List.of(1, 2), List.of(1, 3), List.of(2, 3), List.of(1, 2, 3))));
        check("Example 2", normalize(subsets(new int[]{0})), normalize(List.of(List.of(), List.of(0))));
        check("Two elements", normalize(subsets(new int[]{5, -5})), normalize(List.of(List.of(), List.of(5), List.of(-5), List.of(5, -5))));
        check("Negatives", normalize(subsets(new int[]{-1, 0, 2, -3})), normalize(List.of(List.of(), List.of(-1), List.of(0), List.of(2), List.of(-3), List.of(-1, 0), List.of(-1, 2), List.of(-1, -3), List.of(0, 2), List.of(0, -3), List.of(2, -3), List.of(-1, 0, 2), List.of(-1, 0, -3), List.of(-1, 2, -3), List.of(0, 2, -3), List.of(-1, 0, 2, -3))));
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
