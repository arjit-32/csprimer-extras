package class12_modern_patterns_and_sequenced_collections.s3_sequenced_collections;

import java.util.*;

/**
 * SequencedCollectionsDemo — unified first/last/reversed API across ordered collections.
 */
public class SequencedCollectionsDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. SequencedCollection (List) ===");
        SequencedCollection<String> steps = new ArrayList<>();
        steps.addLast("Process");
        steps.addFirst("Ingest");
        steps.addLast("Save");
        System.out.println("Order : " + steps);
        System.out.println("First : " + steps.getFirst() + " | Last: " + steps.getLast());

        System.out.println("\n=== 2. SequencedSet (LinkedHashSet) ===");
        SequencedSet<String> tags = new LinkedHashSet<>(List.of("java", "loom", "patterns"));
        System.out.println("Last tag : " + tags.getLast());
        System.out.println("Reversed : " + tags.reversed());

        System.out.println("\n=== 3. Live reversed() View (Not a Copy) ===");
        SequencedCollection<Integer> nums = new ArrayList<>(List.of(10, 20, 30));
        SequencedCollection<Integer> rev = nums.reversed();
        rev.addFirst(99);   // updates 'nums' too!
        System.out.println("Original: " + nums);
        System.out.println("Reversed: " + rev);

        System.out.println("\n=== 4. SequencedMap (LinkedHashMap) ===");
        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.putLast("Alice", 85);
        scores.putLast("Bob", 92);
        scores.putFirst("Admin", 100);
        System.out.println("First: " + scores.firstEntry() + " | Last: " + scores.lastEntry());
        System.out.println("Polled first: " + scores.pollFirstEntry() + " -> remaining: " + scores);

        System.out.println("\n=== 5. Pitfall: Sorted Collections Reject addFirst() ===");
        SequencedSet<Integer> sorted = new TreeSet<>(List.of(30, 10, 20));
        System.out.println("TreeSet: " + sorted + " | First: " + sorted.getFirst());
        try {
            sorted.addFirst(99);
        } catch (UnsupportedOperationException e) {
            System.out.println("Caught expected: " + e.getClass().getSimpleName());
        }
    }
}
