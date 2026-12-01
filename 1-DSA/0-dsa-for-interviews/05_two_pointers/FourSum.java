import java.util.*;

/**
 * 4Sum                                                  [Medium]
 * Category : Two Pointers
 * Pattern  : Sort + two fixed elements + two pointers; generalises to kSum
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return all unique quadruplets [a, b, c, d] taken from distinct
 * indices of nums such that a + b + c + d equals target. No
 * duplicate quadruplets may appear; the order of quadruplets is up
 * to you.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 0, -1, 0, -2, 2], target = 0
 *   Output: [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]
 *   Why   : Three distinct quadruplets reach 0.
 *
 * Example 2
 *   Input : nums = [2, 2, 2, 2, 2], target = 8
 *   Output: [[2, 2, 2, 2]]
 *
 * Example 3
 *   Input : nums = [1, 2, 3], target = 6
 *   Output: []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 200
 * -10^9 <= nums[i] <= 10^9
 * -10^9 <= target <= 10^9
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force is O(n^4). Sorting lets you prune and dedupe.
 * 2. Fix the first two numbers with nested loops, then solve two-sum on the
 *    sorted remainder with two pointers.
 * 3. Watch for int overflow when summing four values (use long) and skip
 *    duplicates at every level.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^3)    Space: O(1) extra (ignoring output / sort)
 *
 * Run: java FourSum.java
 */
public class FourSum {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> fourSum(int[] nums, int target) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(fourSum(new int[]{1, 0, -1, 0, -2, 2}, 0)), normalize(List.of(List.of(-2, -1, 1, 2), List.of(-2, 0, 0, 2), List.of(-1, 0, 0, 1))));
        check("Example 2", normalize(fourSum(new int[]{2, 2, 2, 2, 2}, 8)), normalize(List.of(List.of(2, 2, 2, 2))));
        check("Example 3", normalize(fourSum(new int[]{1, 2, 3}, 6)), normalize(List.of()));
        check("Edge 1", normalize(fourSum(new int[]{1000000000, 1000000000, 1000000000, 1000000000}, -294967296)), normalize(List.of()));
        check("Edge 2", normalize(fourSum(new int[]{-3, -1, 0, 2, 4, 5}, 2)), normalize(List.of(List.of(-3, -1, 2, 4))));
        summary();
    }

    // ---- helper: order of quadruplets / elements is irrelevant, so sort before comparing ----
    static List<List<Integer>> normalize(List<List<Integer>> lists) {
        List<List<Integer>> out = new ArrayList<>();
        for (List<Integer> l : lists) { List<Integer> c = new ArrayList<>(l); Collections.sort(c); out.add(c); }
        out.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                int c = Integer.compare(a.get(i), b.get(i));
                if (c != 0) return c;
            }
            return Integer.compare(a.size(), b.size());
        });
        return out;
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
