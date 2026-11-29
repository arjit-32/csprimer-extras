package class07_collections_framework_deep_dive.s2_sets_hashset_treeset;

import java.util.*;

/**
 * SetsDemo — Demonstrates HashSet, LinkedHashSet, TreeSet, and Custom Comparators.
 */
public class SetsDemo {

    record Book(String isbn, String title, double price) implements Comparable<Book> {
        @Override
        public int compareTo(Book other) {
            return this.isbn.compareTo(other.isbn); // Natural order by ISBN
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Ordering Differences Across Set Implementations ===");
        List<String> rawData = List.of("Zebra", "Apple", "Mango", "Banana", "Apple");

        Set<String> hashSet = new HashSet<>(rawData);
        Set<String> linkedHashSet = new LinkedHashSet<>(rawData);
        Set<String> treeSet = new TreeSet<>(rawData);

        System.out.println("Raw Input Data     : " + rawData);
        System.out.println("HashSet (Arbitrary): " + hashSet);
        System.out.println("LinkedHashSet (Seq): " + linkedHashSet);
        System.out.println("TreeSet (Sorted)   : " + treeSet);

        System.out.println("\n=== 2. Custom Comparator with TreeSet ===");
        Book b1 = new Book("978-0134685991", "Effective Java", 45.00);
        Book b2 = new Book("978-0132350884", "Clean Code", 40.00);
        Book b3 = new Book("978-0596009205", "Head First Design Patterns", 38.00);

        // Natural sort by ISBN:
        Set<Book> byIsbn = new TreeSet<>(List.of(b1, b2, b3));
        System.out.println("Sorted by Natural ISBN:");
        byIsbn.forEach(b -> System.out.println("  " + b));

        // Custom sort by Price descending:
        Comparator<Book> byPriceDesc = Comparator.comparingDouble(Book::price).reversed();
        Set<Book> byPrice = new TreeSet<>(byPriceDesc);
        byPrice.addAll(List.of(b1, b2, b3));

        System.out.println("\nSorted by Price Descending (Custom Comparator):");
        byPrice.forEach(b -> System.out.printf("  $%.2f - %s%n", b.price(), b.title()));
    }
}
