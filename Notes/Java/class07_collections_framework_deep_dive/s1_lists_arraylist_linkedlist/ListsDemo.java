package class07_collections_framework_deep_dive.s1_lists_arraylist_linkedlist;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * ListsDemo — Compares ArrayList and LinkedList performance and operations.
 */
public class ListsDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. ArrayList Operations ===");
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Kotlin");
        arrayList.add("Scala");
        arrayList.add(1, "Groovy"); // Shifts elements right

        System.out.println("ArrayList contents: " + arrayList);
        System.out.println("Fast O(1) random access at index 2: " + arrayList.get(2));

        System.out.println("\n=== 2. LinkedList as a Deque/List ===");
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Item 1");
        linkedList.add("Item 2");
        linkedList.addFirst("Header"); // O(1) prepend
        linkedList.addLast("Trailer");  // O(1) append

        System.out.println("LinkedList contents: " + linkedList);
        System.out.println("First element: " + linkedList.getFirst());
        System.out.println("Last element : " + linkedList.getLast());

        System.out.println("\n=== 3. Access Latency Benchmark (100,000 Elements) ===");
        int size = 100_000;
        List<Integer> al = new ArrayList<>(size);
        List<Integer> ll = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            al.add(i);
            ll.add(i);
        }

        // Benchmark ArrayList random access
        long startAl = System.nanoTime();
        int alVal = al.get(size / 2); // Middle element
        long alDuration = System.nanoTime() - startAl;

        // Benchmark LinkedList random access
        long startLl = System.nanoTime();
        int llVal = ll.get(size / 2); // Middle element
        long llDuration = System.nanoTime() - startLl;

        System.out.printf("ArrayList.get(middle)  : %d ns (Value=%d)%n", alDuration, alVal);
        System.out.printf("LinkedList.get(middle) : %,d ns (Value=%d)%n", llDuration, llVal);
        System.out.printf("ArrayList is ~%dx faster for random access!%n", Math.max(1, llDuration / Math.max(1, alDuration)));
    }
}
