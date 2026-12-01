import java.util.*;

/**
 * Group Anagrams                                        [Medium]
 * Category : Arrays & Hashing
 * Pattern  : HashMap keyed by a canonical form (sorted letters or count signature)
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an array of strings strs, group together the strings that are
 * anagrams of each other. Return the groups in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 *   Output: [["ate", "eat", "tea"], ["bat"], ["nat", "tan"]]
 *   Why   : Group order and order inside a group do not matter.
 *
 * Example 2
 *   Input : strs = [""]
 *   Output: [[""]]
 *
 * Example 3
 *   Input : strs = ["a"]
 *   Output: [["a"]]
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= strs.length <= 10^4
 * 0 <= strs[i].length <= 100
 * strs[i] consists of lowercase English letters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Comparing every pair of strings is O(n^2 * L).
 * 2. Anagrams share an identical canonical form, e.g. their letters sorted, or their 26 letter counts.
 * 3. Use a HashMap from canonical key to list of strings, then return the map values.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n * L log L) with sorting, O(n * L) with count keys    Space: O(n * L)
 *
 * Run: java GroupAnagrams.java
 */
public class GroupAnagrams {

    // ================= YOUR SOLUTION =================
    static List<List<String>> groupAnagrams(String[] strs) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"})), normalize(List.of(List.of("ate", "eat", "tea"), List.of("bat"), List.of("nat", "tan"))));
        check("Example 2", normalize(groupAnagrams(new String[]{""})), normalize(List.of(List.of(""))));
        check("Example 3", normalize(groupAnagrams(new String[]{"a"})), normalize(List.of(List.of("a"))));
        check("No anagrams", normalize(groupAnagrams(new String[]{"abc", "def"})), normalize(List.of(List.of("abc"), List.of("def"))));
        check("All same group", normalize(groupAnagrams(new String[]{"abc", "bca", "cab"})), normalize(List.of(List.of("abc", "bca", "cab"))));
        check("Duplicates", normalize(groupAnagrams(new String[]{"aa", "aa", "ab", "ba"})), normalize(List.of(List.of("aa", "aa"), List.of("ab", "ba"))));
        summary();
    }

    // group order and order inside a group are free, so normalise before comparing:
    // sort each inner list, then sort the groups by their joined text
    static List<List<String>> normalize(List<List<String>> groups) {
        List<List<String>> out = new ArrayList<>();
        for (List<String> g : groups) {
            List<String> c = new ArrayList<>(g);
            Collections.sort(c);
            out.add(c);
        }
        out.sort(Comparator.comparing(g -> String.join(",", g)));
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
