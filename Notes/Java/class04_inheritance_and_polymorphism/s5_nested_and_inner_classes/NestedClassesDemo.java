package class04_inheritance_and_polymorphism.s5_nested_and_inner_classes;

import java.util.Iterator;
import java.util.NoSuchElementException;

/** Static nested vs inner classes using a tiny linked list, plus capture and Outer.this. */
public class NestedClassesDemo {

    // A simple singly linked list of Strings.
    static class NameList implements Iterable<String> {

        // static nested: a Node needs no list state -> no hidden outer reference
        private static class Node {
            final String value;
            Node next;
            Node(String value) { this.value = value; }
        }

        private Node head, tail;
        private int size;
        private final String label = "list";

        void add(String v) {
            Node n = new Node(v);
            if (head == null) head = tail = n; else { tail.next = n; tail = n; }
            size++;
        }

        @Override public Iterator<String> iterator() { return new Itr(); }

        // member inner class: reads the outer list's head via the hidden reference
        private class Itr implements Iterator<String> {
            private Node cursor = head;              // outer field, accessed directly
            private final String label = "itr";

            @Override public boolean hasNext() { return cursor != null; }
            @Override public String next() {
                if (cursor == null) throw new NoSuchElementException();
                String v = cursor.value;
                cursor = cursor.next;
                return v;
            }
            String labels() { return label + " / " + this.label + " / " + NameList.this.label; } // shadowing
        }
    }

    public static void main(String[] args) {
        NameList names = new NameList();
        names.add("Asha"); names.add("Ravi"); names.add("Meera");

        for (String n : names) System.out.print(n + " ");   // Asha Ravi Meera
        System.out.println();

        // Itr is created inside iterator() (implicitly this.new Itr()); a Node needs no outer instance at all:
        NameList.Node probe = new NameList.Node("x");       // static nested: no outer instance needed
        System.out.println(probe.value);                    // x

        // Anonymous class capturing an effectively final local
        int threshold = 4;                                   // never reassigned => effectively final
        Runnable check = new Runnable() {
            @Override public void run() {
                for (String n : names) if (n.length() >= threshold) System.out.print(n + " ");
                System.out.println();                         // Asha Ravi Meera (lengths 4, 4, 5 are all >= 4)
            }
        };
        check.run();

        // Same thing today: a lambda
        Runnable lambda = () -> System.out.println("lambda sees threshold " + threshold);   // lambda sees threshold 4
        lambda.run();
    }
}
