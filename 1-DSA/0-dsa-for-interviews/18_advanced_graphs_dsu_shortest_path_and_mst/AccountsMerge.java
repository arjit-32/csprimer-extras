import java.util.*;

/**
 * Accounts Merge                                        [Medium]
 * Category : Advanced Graphs (DSU, Shortest Path & MST)
 * Pattern  : Union-Find (or graph DFS) over emails shared between accounts
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Each account is a list: the first element is the owner's name, the
 * rest are email addresses. Two accounts belong to the same person if
 * they share at least one email (people can share a name without being
 * the same person). Merge accounts of the same person and return them as
 * lists: the name, followed by the account's distinct emails in sorted
 * order. The accounts themselves may be returned in any order.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : accounts = [["John","johnsmith@mail.com","john_newyork@mail.com"],
 *                       ["John","johnsmith@mail.com","john00@mail.com"],
 *                       ["Mary","mary@mail.com"],
 *                       ["John","johnnybravo@mail.com"]]
 *   Output: [["John","john00@mail.com","john_newyork@mail.com","johnsmith@mail.com"],
 *            ["Mary","mary@mail.com"],
 *            ["John","johnnybravo@mail.com"]]
 *
 * Example 2
 *   Input : accounts = [["A","a@x"],["A","b@x"]]
 *   Output: [["A","a@x"],["A","b@x"]]
 *   Why   : same name, no shared email -> different people.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= accounts.length <= 1000
 * 2 <= accounts[i].length <= 10
 * Emails of one account may repeat; names are 1-10 characters
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Names are NOT identifiers; emails are. Link accounts through shared emails.
 * 2. Treat every email as a node and union all emails within one account.
 * 3. Group emails by root, remember each root's owner name, sort each group's emails.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(N log N) where N = total emails    Space: O(N)
 *
 * Run: java AccountsMerge.java
 */
public class AccountsMerge {

    // ================= YOUR SOLUTION =================
    static List<List<String>> accountsMerge(List<List<String>> accounts) {
        // TODO: write your solution here
        return new ArrayList<>();
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", normalize(accountsMerge(List.of(
                acc("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                acc("John", "johnsmith@mail.com", "john00@mail.com"),
                acc("Mary", "mary@mail.com"),
                acc("John", "johnnybravo@mail.com")))),
                normalize(List.of(
                        acc("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
                        acc("Mary", "mary@mail.com"),
                        acc("John", "johnnybravo@mail.com"))));
        check("Example 2 (same name, different people)", normalize(accountsMerge(List.of(
                acc("A", "a@x"), acc("A", "b@x")))),
                normalize(List.of(acc("A", "a@x"), acc("A", "b@x"))));
        check("Chain merge", normalize(accountsMerge(List.of(
                acc("A", "a", "b"), acc("A", "c", "d"), acc("A", "b", "c")))),
                normalize(List.of(acc("A", "a", "b", "c", "d"))));
        summary();
    }

    // ---- helpers: build an account; normalize = sort emails inside each account, then sort accounts ----
    static List<String> acc(String... items) { return new ArrayList<>(Arrays.asList(items)); }

    static List<List<String>> normalize(List<List<String>> accounts) {
        List<List<String>> out = new ArrayList<>();
        for (List<String> a : accounts) {
            List<String> copy = new ArrayList<>(a);
            Collections.sort(copy.subList(1, copy.size()));
            out.add(copy);
        }
        out.sort((x, y) -> x.toString().compareTo(y.toString()));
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
