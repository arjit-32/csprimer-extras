import java.util.*;

/**
 * Top K Frequent Elements                               [Medium]
 * Category : Arrays & Hashing
 * Pattern  : Frequency map + bucket sort (or heap)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums and an integer k, return the k values that
 * occur most often. The answer may be in any order. It is guaranteed the
 * set of k most frequent values is unique.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [1, 1, 1, 2, 2, 3], k = 2
 *   Output: [1, 2]
 *   Why   : 1 appears 3 times and 2 appears 2 times.
 *
 * Example 2
 *   Input : nums = [1], k = 1
 *   Output: [1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * -10^4 <= nums[i] <= 10^4
 * 1 <= k <= number of distinct values in nums
 * The answer is unique (no ties at the k-th place)
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Count frequencies, then sort the distinct values by count: O(n log n).
 * 2. A min-heap of size k gives O(n log k).
 * 3. A frequency is at most n, so bucket values by frequency and read from the top: O(n).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java TopKFrequentElements.java
 */
public class TopKFrequentElements {

    // ================= YOUR SOLUTION =================
    static int[] topKFrequent(int[] nums, int k) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", sorted(topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)), new int[]{1, 2});
        check("Example 2", sorted(topKFrequent(new int[]{1}, 1)), new int[]{1});
        check("Negatives", sorted(topKFrequent(new int[]{-1, -1, -2, -2, -2, 5}, 2)), new int[]{-2, -1});
        check("All distinct k=all", sorted(topKFrequent(new int[]{4, 5, 6}, 3)), new int[]{4, 5, 6});
        check("k = 1", sorted(topKFrequent(new int[]{7, 7, 8, 8, 8, 9}, 1)), new int[]{8});
        summary();
    }

    // result order is free, so sort before comparing
    static int[] sorted(int[] a) {
        int[] c = a.clone();
        Arrays.sort(c);
        return c;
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
