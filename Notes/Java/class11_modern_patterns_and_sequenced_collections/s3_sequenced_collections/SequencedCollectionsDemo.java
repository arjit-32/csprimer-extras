package class11_modern_patterns_and_sequenced_collections.s3_sequenced_collections;

import java.util.*;

/**
 * SequencedCollectionsDemo — Java 21 LTS Sequenced Collections (JEP 431).
 *
 * Demonstrates:
 * 1. Unified SequencedCollection interface across Lists and Deques.
 * 2. SequencedSet with LinkedHashSet (finally direct first/last and reverse access!).
 * 3. In-place reversed() views with bi-directional synchronization.
 * 4. SequencedMap operations (firstEntry, lastEntry, putFirst, pollFirstEntry).
 * 5. Practical Implementation: A clean LRU (Least Recently Used) Cache.
 * 6. Edge cases and UnsupportedOperationException with sorted structures.
 */
public class SequencedCollectionsDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Unified SequencedCollection API (List & Deque) ===");
        demonstrateSequencedList();

        System.out.println("\n=== 2. SequencedSet with LinkedHashSet ===");
        demonstrateSequencedSet();

        System.out.println("\n=== 3. Bi-directional Synchronization of reversed() Views ===");
        demonstrateReversedViewSemantics();

        System.out.println("\n=== 4. SequencedMap Operations ===");
        demonstrateSequencedMap();

        System.out.println("\n=== 5. Practical LRU Cache using SequencedMap ===");
        demonstrateLruCache();

        System.out.println("\n=== 6. Expected Pitfall: Sorted Collections & addFirst() ===");
        demonstrateSortedSetPitfall();
    }

    /**
     * Demonstrates unified getFirst(), getLast(), addFirst(), addLast() on standard List.
     */
    static void demonstrateSequencedList() {
        SequencedCollection<String> pipeline = new ArrayList<>();
        pipeline.addLast("Step 2: Processing");
        pipeline.addFirst("Step 1: Ingestion");
        pipeline.addLast("Step 3: Persistence");

        System.out.println("Pipeline elements in encounter order: " + pipeline);
        System.out.println("First element : " + pipeline.getFirst());
        System.out.println("Last element  : " + pipeline.getLast());

        String removedFirst = pipeline.removeFirst();
        String removedLast = pipeline.removeLast();
        System.out.println("Removed first : " + removedFirst);
        System.out.println("Removed last  : " + removedLast);
        System.out.println("Remaining     : " + pipeline);
    }

    /**
     * Demonstrates LinkedHashSet behaving as a full SequencedSet.
     * Before Java 21, getting the last element of a LinkedHashSet required a full loop!
     */
    static void demonstrateSequencedSet() {
        SequencedSet<String> uniqueTags = new LinkedHashSet<>();
        uniqueTags.add("java");
        uniqueTags.add("concurrency");
        uniqueTags.add("virtual-threads");
        uniqueTags.add("patterns");

        System.out.println("Encounter order: " + uniqueTags);
        System.out.println("First tag      : " + uniqueTags.getFirst());
        System.out.println("Last tag       : " + uniqueTags.getLast());

        // Reverse view
        System.out.println("Reversed tags  : " + uniqueTags.reversed());
    }

    /**
     * Demonstrates that reversed() produces an active VIEW, not a defensive copy.
     */
    static void demonstrateReversedViewSemantics() {
        SequencedCollection<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
        SequencedCollection<Integer> revView = numbers.reversed();

        System.out.println("Original: " + numbers);
        System.out.println("Reversed: " + revView);

        // Mutating the view mutates the underlying collection
        System.out.println("Adding 5 to the beginning of the REVERSED view...");
        revView.addFirst(5);

        System.out.println("Original after revView.addFirst(5): " + numbers);
        System.out.println("Reversed view after modification  : " + revView);
    }

    /**
     * Demonstrates SequencedMap capabilities with LinkedHashMap.
     */
    static void demonstrateSequencedMap() {
        SequencedMap<String, Integer> scoreBoard = new LinkedHashMap<>();
        scoreBoard.putLast("Alice", 85);
        scoreBoard.putLast("Bob", 92);
        scoreBoard.putLast("Charlie", 78);

        System.out.println("Scoreboard: " + scoreBoard);
        System.out.println("First entry: " + scoreBoard.firstEntry());
        System.out.println("Last entry : " + scoreBoard.lastEntry());

        // Prepending a leader to the front of the map
        scoreBoard.putFirst("SuperAdmin", 100);
        System.out.println("Scoreboard after putFirst(SuperAdmin): " + scoreBoard);

        // Polling oldest entry
        Map.Entry<String, Integer> polled = scoreBoard.pollFirstEntry();
        System.out.println("Polled first entry: " + polled);
        System.out.println("Scoreboard remaining: " + scoreBoard);
    }

    /**
     * Modern LRU Cache implementation using SequencedMap.
     */
    static class SimpleLruCache<K, V> {
        private final int capacity;
        private final SequencedMap<K, V> map = new LinkedHashMap<>();

        public SimpleLruCache(int capacity) {
            this.capacity = capacity;
        }

        public synchronized V get(K key) {
            V value = map.get(key);
            if (value != null) {
                // Move accessed entry to the most recently used (end)
                map.putLast(key, value);
            }
            return value;
        }

        public synchronized void put(K key, V value) {
            if (map.containsKey(key)) {
                map.remove(key);
            } else if (map.size() >= capacity) {
                // Evict the least recently used element (first entry)
                Map.Entry<K, V> evicted = map.pollFirstEntry();
                System.out.printf("[CACHE EVICT] Evicted key: %s%n", evicted.getKey());
            }
            map.putLast(key, value);
        }

        @Override
        public synchronized String toString() {
            return map.toString();
        }
    }

    static void demonstrateLruCache() {
        SimpleLruCache<String, String> cache = new SimpleLruCache<>(3);
        cache.put("user1", "Profile 1");
        cache.put("user2", "Profile 2");
        cache.put("user3", "Profile 3");
        System.out.println("Cache full: " + cache);

        // Access user1 -> should become most recently used
        System.out.println("Accessing user1: " + cache.get("user1"));
        System.out.println("Cache state after accessing user1: " + cache);

        // Add user4 -> capacity exceeded, should evict user2 (oldest)
        System.out.println("Adding user4 (triggers eviction)...");
        cache.put("user4", "Profile 4");
        System.out.println("Cache state after adding user4: " + cache);
    }

    /**
     * Demonstrates why addFirst/addLast on TreeSet throws UnsupportedOperationException.
     */
    static void demonstrateSortedSetPitfall() {
        SequencedSet<Integer> sortedNumbers = new TreeSet<>(List.of(30, 10, 50, 20));
        System.out.println("TreeSet natural sorted order: " + sortedNumbers);
        System.out.println("getFirst() on TreeSet: " + sortedNumbers.getFirst());
        System.out.println("getLast() on TreeSet : " + sortedNumbers.getLast());

        try {
            System.out.println("Attempting sortedNumbers.addFirst(99)...");
            sortedNumbers.addFirst(99);
        } catch (UnsupportedOperationException ex) {
            System.out.println("CAUGHT EXPECTED EXCEPTION: " + ex.getClass().getSimpleName());
            System.out.println("Reason: A sorted collection dictates element placement strictly by comparison,");
            System.out.println("so positional insertions (addFirst / addLast) are prohibited.");
        }
    }
}
