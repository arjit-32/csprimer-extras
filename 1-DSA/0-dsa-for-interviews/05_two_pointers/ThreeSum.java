import java.util.*;

/**
 * 3Sum                                                  [Medium]
 * Category : Two Pointers
 * Pattern  : Sort + fix one element, then two pointers (skip duplicates)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return every unique triplet [a, b, c] from nums whose elements
 * are at different indices and sum to zero. The result must not
 * contain duplicate triplets; triplets and their order inside the
 * answer may come in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [-1, 0, 1, 2, -1, -4]
 *   Output: [[-1, -1, 2], [-1, 0, 1]]
 *   Why   : Triplets are [-1,-1,2] and [-1,0,1].
 *
 * Example 2
 *   Input : nums = [0, 1, 1]
 *   Output: []
 *   Why   : No three elements sum to 0.
 *
 * Example 3
 *   Input : nums = [0, 0, 0]
 *   Output: [[0, 0, 0]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 3 <= nums.length <= 3000
 * -10^5 <= nums[i] <= 10^5
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: three nested loops, dedupe with a set: O(n^3).
 * 2. Sort the array. Fix nums[i]; the rest is a two-sum problem on a sorted
 *    range.
 * 3. Use two pointers for the remainder and skip equal neighbours for i,
 *    left and right to avoid duplicate triplets.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n^2)    Space: O(1) extra (ignoring output / sort)
 *
 * Run: java ThreeSum.java
 */
public class ThreeSum {

    // ================= YOUR SOLUTION =================
    static List<List<Integer>> threeSum(int[] nums) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(threeSum(new int[]{-1, 0, 1, 2, -1, -4})), normalize(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1))));
        check("Example 2", normalize(threeSum(new int[]{0, 1, 1})), normalize(List.of()));
        check("Example 3", normalize(threeSum(new int[]{0, 0, 0})), normalize(List.of(List.of(0, 0, 0))));
        check("Edge 1", normalize(threeSum(new int[]{0, 0, 0, 0})), normalize(List.of(List.of(0, 0, 0))));
        check("Edge 2", normalize(threeSum(new int[]{-2, 0, 1, 1, 2})), normalize(List.of(List.of(-2, 0, 2), List.of(-2, 1, 1))));
        check("Edge 3", normalize(threeSum(new int[]{1, 2, -2, -1})), normalize(List.of()));
        summary();
    }

    // ---- helper: order of triplets / elements is irrelevant, so sort before comparing ----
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
