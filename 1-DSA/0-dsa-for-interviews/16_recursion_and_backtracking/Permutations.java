import java.util.*;

/**
 * Permutations                                          [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking with a "used" marker per element
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an array of distinct integers, return all possible orderings
 * (permutations) of its elements, in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 2, 3]
 *   Output: [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
 *
 * Example 2
 *   Input : nums = [0, 1]
 *   Output: [[0, 1], [1, 0]]
 *
 * Example 3
 *   Input : nums = [1]
 *   Output: [[1]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 6
 * -10 <= nums[i] <= 10
 * All elements are unique
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. There are n! results; build each one position by position.
 * 2. For each position, try every element not yet used in the current path.
 * 3. Use a boolean[] used (or swap elements in place) and undo the choice after recursing.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * n!)    Space: O(n) recursion (excluding output)
 *
 * Run: java Permutations.java
 */
public class Permutations {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> permute(int[] nums) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(permute(new int[]{1, 2, 3})), normalize(List.of(List.of(1, 2, 3), List.of(1, 3, 2), List.of(2, 1, 3), List.of(2, 3, 1), List.of(3, 1, 2), List.of(3, 2, 1))));
        check("Two elements", normalize(permute(new int[]{0, 1})), normalize(List.of(List.of(0, 1), List.of(1, 0))));
        check("Single element", normalize(permute(new int[]{1})), normalize(List.of(List.of(1))));
        check("Four elements", normalize(permute(new int[]{4, -1, 2, 7})), normalize(List.of(List.of(4, -1, 2, 7), List.of(4, -1, 7, 2), List.of(4, 2, -1, 7), List.of(4, 2, 7, -1), List.of(4, 7, -1, 2), List.of(4, 7, 2, -1), List.of(-1, 4, 2, 7), List.of(-1, 4, 7, 2), List.of(-1, 2, 4, 7), List.of(-1, 2, 7, 4), List.of(-1, 7, 4, 2), List.of(-1, 7, 2, 4), List.of(2, 4, -1, 7), List.of(2, 4, 7, -1), List.of(2, -1, 4, 7), List.of(2, -1, 7, 4), List.of(2, 7, 4, -1), List.of(2, 7, -1, 4), List.of(7, 4, -1, 2), List.of(7, 4, 2, -1), List.of(7, -1, 4, 2), List.of(7, -1, 2, 4), List.of(7, 2, 4, -1), List.of(7, 2, -1, 4))));
        summary();
    }

    // ---- helper: the order of results is unspecified, so sort the outer list ----
    static List<List<Integer>> normalize(List<List<Integer>> lists) {
        List<List<Integer>> res = new ArrayList<>();
        for (List<Integer> l : lists) {
            List<Integer> c = new ArrayList<>(l);
            // (ordering inside each permutation matters, so inner lists stay as they are)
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
