import java.util.*;

/**
 * Permutation in String                                 [Medium]
 * Category : Sliding Window
 * Pattern  : Fixed-size window with character-count comparison
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Return true if s2 contains some permutation of s1 as a
 * contiguous substring, otherwise false.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s1 = "ab", s2 = "eidbaooo"
 *   Output: true
 *   Why   : s2 contains "ba", a permutation of "ab".
 *
 * Example 2
 *   Input : s1 = "ab", s2 = "eidboaoo"
 *   Output: false
 *   Why   : No window of length 2 has the letters a and b.
 *
 * Example 3
 *   Input : s1 = "adc", s2 = "dcda"
 *   Output: true
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s1.length(), s2.length() <= 10^4
 * s1 and s2 consist of lowercase English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Brute force: sort every length-|s1| substring of s2 and compare with
 *    sorted s1.
 * 2. A permutation has identical letter counts. Slide a window of size |s1|
 *    over s2.
 * 3. Update the 26-slot count by adding the entering char and removing the
 *    leaving one; compare counts (or track a matches counter).
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1)
 *
 * Run: java PermutationInString.java
 */
public class PermutationInString {

    // ================= YOUR SOLUTION =================
    static boolean checkInclusion(String s1, String s2) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", checkInclusion("ab", "eidbaooo"), true);
        check("Example 2", checkInclusion("ab", "eidboaoo"), false);
        check("Example 3", checkInclusion("adc", "dcda"), true);
        check("Edge 1", checkInclusion("abc", "ab"), false);
        check("Edge 2", checkInclusion("a", "a"), true);
        check("Edge 3", checkInclusion("hello", "ooolleoooleh"), false);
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
