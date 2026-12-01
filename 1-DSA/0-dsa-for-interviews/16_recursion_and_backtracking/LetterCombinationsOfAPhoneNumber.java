import java.util.*;

/**
 * Letter Combinations of a Phone Number                 [Medium]
 * Category : Recursion & Backtracking
 * Pattern  : Backtracking over digit positions (cartesian product)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given a string of digits 2-9, return every letter combination it
 * could represent on a classic phone keypad (2=abc, 3=def, 4=ghi, 5=jkl,
 * 6=mno, 7=pqrs, 8=tuv, 9=wxyz). An empty input gives an empty list.
 * Any order is fine.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : digits = "23"
 *   Output: ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"]
 *
 * Example 2
 *   Input : digits = ""
 *   Output: []
 *
 * Example 3
 *   Input : digits = "2"
 *   Output: ["a", "b", "c"]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= digits.length <= 4
 * digits[i] is in the range 2..9
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Each digit contributes exactly one letter to the result.
 * 2. Recurse by position: for the current digit, loop over its letters.
 * 3. Append a letter, recurse on the next digit, remove the letter. Record at full length.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(4^n * n)    Space: O(n) recursion
 *
 * Run: java LetterCombinationsOfAPhoneNumber.java
 */
public class LetterCombinationsOfAPhoneNumber {

    // ================= YOUR SOLUTION =================
    static List<String> letterCombinations(String digits) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(letterCombinations("23")), normalize(List.of("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf")));
        check("Example 2", normalize(letterCombinations("")), normalize(List.of()));
        check("Example 3", normalize(letterCombinations("2")), normalize(List.of("a", "b", "c")));
        check("Four-letter digits", normalize(letterCombinations("79")), normalize(List.of("pw", "px", "py", "pz", "qw", "qx", "qy", "qz", "rw", "rx", "ry", "rz", "sw", "sx", "sy", "sz")));
        check("Three digits", normalize(letterCombinations("234")), normalize(List.of("adg", "adh", "adi", "aeg", "aeh", "aei", "afg", "afh", "afi", "bdg", "bdh", "bdi", "beg", "beh", "bei", "bfg", "bfh", "bfi", "cdg", "cdh", "cdi", "ceg", "ceh", "cei", "cfg", "cfh", "cfi")));
        summary();
    }

    // ---- helper: the order of results is unspecified, so sort before comparing ----
    static List<String> normalize(List<String> list) {
        List<String> c = new ArrayList<>(list);
        Collections.sort(c);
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
