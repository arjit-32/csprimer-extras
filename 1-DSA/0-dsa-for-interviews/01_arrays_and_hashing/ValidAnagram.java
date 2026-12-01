import java.util.*;

/**
 * Valid Anagram                                         [Easy]
 * Category : Arrays & Hashing
 * Pattern  : Frequency counting (int[26] or HashMap)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given two strings s and t, return true if t is a rearrangement of the
 * letters of s (same letters, same counts), otherwise false.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : s = "anagram", t = "nagaram"
 *   Output: true
 *   Why   : Same letters, same counts.
 *
 * Example 2
 *   Input : s = "rat", t = "car"
 *   Output: false
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= s.length, t.length <= 5 * 10^4
 * s and t consist of lowercase English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Sorting both strings and comparing works, in O(n log n).
 * 2. Two strings are anagrams exactly when every letter has the same count in both.
 * 3. Count letters with a fixed-size array; add for s, subtract for t.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1) (26 letters)
 *
 * Run: java ValidAnagram.java
 */
public class ValidAnagram {

    // ================= YOUR SOLUTION =================
    static boolean isAnagram(String s, String t) {
        // TODO: write your solution here
        return false;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", isAnagram("anagram", "nagaram"), true);
        check("Example 2", isAnagram("rat", "car"), false);
        check("Different lengths", isAnagram("a", "ab"), false);
        check("Same counts diff letters", isAnagram("aab", "abb"), false);
        check("Single equal", isAnagram("z", "z"), true);
        check("Repeated letters", isAnagram("aacc", "ccac"), false);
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
