import java.util.*;

/**
 * Encode and Decode Strings                             [Medium]
 * Category : Arrays & Hashing
 * Pattern  : Length-prefix encoding (delimiter-safe serialisation)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design encode(List<String>) -> String and decode(String) -> List<String>
 * so that decode(encode(list)) returns exactly the original list. The
 * strings can contain ANY characters (including your delimiter), and may
 * be empty. The list may be empty too. Do not use any serialisation library.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : strs = ["hello", "world"]
 *   Output: decode(encode(strs)) == ["hello", "world"]
 *   Why   : The encoded form is up to you.
 *
 * Example 2
 *   Input : strs = [""]
 *   Output: decode(encode(strs)) == [""]
 *   Why   : A list holding one empty string is not an empty list.
 *
 * Example 3
 *   Input : strs = []
 *   Output: decode(encode(strs)) == []
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 0 <= strs.length <= 200
 * 0 <= strs[i].length <= 200
 * strs[i] may contain any of the 256 ASCII characters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Joining with a special character breaks when a string contains it.
 * 2. Store each string's length before it, so you know exactly how many characters to read.
 * 3. Format like len + '#' + string; when decoding, parse the number up to '#', then take that many chars.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(total characters)    Space: O(total characters)
 *
 * Run: java EncodeAndDecodeStrings.java
 */
public class EncodeAndDecodeStrings {

    // ================= YOUR SOLUTION =================
    static String encode(List<String> strs) {
        // TODO: write your solution here
        return "";
    }

    static List<String> decode(String s) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        roundTrip("Example 1", List.of("hello", "world"));
        roundTrip("Example 2", List.of(""));
        roundTrip("Empty list", List.of());
        roundTrip("Delimiter chars inside", List.of("a#b", "4#abc", ":;", "#"));
        roundTrip("Empty strings among others", List.of("", "x", "", ""));
        roundTrip("Digits and spaces", List.of("12", "3 4", "007"));
        summary();
    }

    // encode then decode must give back the original list
    static void roundTrip(String name, List<String> original) {
        List<String> back = decode(encode(original));
        check(name, back, original);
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
