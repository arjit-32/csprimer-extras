import java.util.*;

/**
 * Time Based Key-Value Store                            [Medium]
 * Category : Binary Search (1D, Rotated & 2D)
 * Pattern  : Per-key list of (timestamp, value) + binary search for the latest timestamp <= t
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design a map that stores multiple values per key, each tagged with a
 * timestamp, and answers "what was the value of key at time t?".
 *
 *   set(key, value, timestamp)  store value for key at timestamp.
 *   get(key, timestamp)         return the value whose timestamp is the
 *                               largest one <= the given timestamp, or ""
 *                               if there is none.
 *
 * Timestamps passed to set for the same key are strictly increasing.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example
 *   set("foo", "bar", 1)
 *   get("foo", 1)  -> "bar"
 *   get("foo", 3)  -> "bar"      (latest timestamp <= 3 is 1)
 *   set("foo", "bar2", 4)
 *   get("foo", 4)  -> "bar2"
 *   get("foo", 5)  -> "bar2"
 *   get("foo", 0)  -> ""         (nothing stored at or before 0)
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= key.length, value.length <= 100
 * 1 <= timestamp <= 10^7
 * Up to 2 * 10^5 calls to set and get in total.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Keep a HashMap from key to the list of its (timestamp, value) entries.
 * 2. Because timestamps arrive in increasing order, each list is already sorted.
 * 3. For get, binary search for the last entry whose timestamp <= the query.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * set: O(1)    get: O(log n)    Space: O(total entries)
 *
 * Run: java TimeBasedKeyValueStore.java
 */
public class TimeBasedKeyValueStore {

    // ================= YOUR SOLUTION =================
    static class TimeMap {
        public TimeMap() {
            // TODO: initialise your data structures
        }

        public void set(String key, String value, int timestamp) {
            // TODO: write your solution here
        }

        public String get(String key, int timestamp) {
            // TODO: write your solution here
            return "#";
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        TimeMap tm = new TimeMap();
        tm.set("foo", "bar", 1);
        check("get foo@1", tm.get("foo", 1), "bar");
        check("get foo@3", tm.get("foo", 3), "bar");
        tm.set("foo", "bar2", 4);
        check("get foo@4", tm.get("foo", 4), "bar2");
        check("get foo@5", tm.get("foo", 5), "bar2");
        check("get foo@3 after 2nd set", tm.get("foo", 3), "bar");
        check("get foo@0 (too early)", tm.get("foo", 0), "");
        check("unknown key", tm.get("baz", 10), "");
        tm.set("baz", "x", 10);
        check("second key", tm.get("baz", 10), "x");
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
