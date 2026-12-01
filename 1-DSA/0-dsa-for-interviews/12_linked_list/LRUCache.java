import java.util.*;

/**
 * LRU Cache                                             [Medium]
 * Category : Linked List
 * Pattern  : HashMap + doubly linked list for O(1) get / put with recency order
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design a cache with a fixed capacity that evicts the Least Recently
 * Used entry when full.
 *
 *   LRUCache(capacity)  create the cache.
 *   get(key)            return the value, or -1 if absent; counts as a use.
 *   put(key, value)     insert or update the key (counts as a use). If the
 *                       cache then exceeds capacity, evict the entry that
 *                       was used longest ago.
 *
 * Both get and put must run in O(1) average time.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example
 *   LRUCache(2)
 *   put(1, 1), put(2, 2)
 *   get(1)    -> 1
 *   put(3, 3)            (evicts key 2)
 *   get(2)    -> -1
 *   put(4, 4)            (evicts key 1)
 *   get(1)    -> -1
 *   get(3)    -> 3
 *   get(4)    -> 4
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= capacity <= 3000
 * 0 <= key <= 10^4, 0 <= value <= 10^5
 * At most 2 * 10^5 calls to get and put.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. A hash map gives O(1) lookup but knows nothing about recency.
 * 2. Keep entries in a doubly linked list ordered by use: move to front on every access, evict from the back.
 * 3. Map key -> list node. Sentinel head/tail nodes make insertion and removal branch-free. (LinkedHashMap also works if the interviewer allows it.)
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * get / put: O(1)    Space: O(capacity)
 *
 * Run: java LRUCache.java
 */
public class LRUCache {

    // ================= YOUR SOLUTION =================
    // The class itself is the design: implement the stubs below.
    public LRUCache(int capacity) {
        // TODO: initialise your data structures
    }

    public int get(int key) {
        // TODO: write your solution here
        return -1;
    }

    public void put(int key, int value) {
        // TODO: write your solution here
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        LRUCache c = new LRUCache(2);
        c.put(1, 1);
        c.put(2, 2);
        check("get 1", c.get(1), 1);
        c.put(3, 3);
        check("get 2 (evicted)", c.get(2), -1);
        c.put(4, 4);
        check("get 1 (evicted)", c.get(1), -1);
        check("get 3", c.get(3), 3);
        check("get 4", c.get(4), 4);

        LRUCache d = new LRUCache(1);
        d.put(2, 1);
        d.put(2, 2);
        check("update existing key", d.get(2), 2);
        d.put(3, 3);
        check("capacity 1 evicts", d.get(2), -1);
        check("capacity 1 keeps newest", d.get(3), 3);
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
