import java.util.*;

/**
 * Partition Labels                                      [Medium]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Greedy intervals: extend the current part to the last occurrence of each letter
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Cut a string into as many parts as possible such that each letter appears
 * in at most one part. Return the sizes of the parts, in order. Joining
 * the parts back together must give the original string.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "ababcbacadefegdehijhklij"
 *   Output: [9, 7, 8]
 *   Why   : "ababcbaca", "defegde", "hijhklij".
 *
 * Example 2
 *   Input : s = "eccbbbbdec"
 *   Output: [10]
 *   Why   : Letter e spans the whole string.
 *
 * Example 3
 *   Input : s = "abc"
 *   Output: [1, 1, 1]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length <= 500
 * Lowercase English letters only.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. First record the last index at which every letter occurs.
 * 2. Scan left to right and keep 'end' = the largest last-index of any letter seen in the current part.
 * 3. When the scan index reaches end, the part is complete: record its length and start the next one.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1) (26 letters)
 *
 * Run: java PartitionLabels.java
 */
public class PartitionLabels {

    // ================= YOUR SOLUTION =================
    static List<Integer> partitionLabels(String s) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", partitionLabels("ababcbacadefegdehijhklij"), List.of(9, 7, 8));
        check("Example 2", partitionLabels("eccbbbbdec"), List.of(10));
        check("Example 3", partitionLabels("abc"), List.of(1, 1, 1));
        check("Single char", partitionLabels("a"), List.of(1));
        check("Repeated letter", partitionLabels("aaaa"), List.of(4));
        check("Nested", partitionLabels("abcab"), List.of(5));
        check("Two groups", partitionLabels("abacbdd"), List.of(5, 2));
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
