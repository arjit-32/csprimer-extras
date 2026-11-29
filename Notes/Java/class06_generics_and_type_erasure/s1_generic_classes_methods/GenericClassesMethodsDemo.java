package class06_generics_and_type_erasure.s1_generic_classes_methods;

import java.util.Arrays;

/**
 * GenericClassesMethodsDemo — Demonstrates generic classes, pairs, and generic methods.
 */
public class GenericClassesMethodsDemo {

    // Generic Class with single type parameter
    public static class Container<T> {
        private T value;

        public Container(T value) {
            this.value = value;
        }

        public T getValue() { return value; }
        public void setValue(T value) { this.value = value; }

        @Override
        public String toString() {
            return "Container[" + value + "]";
        }
    }

    // Generic Pair with two type parameters
    public static class Pair<K, V> {
        private final K key;
        private final V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }

        @Override
        public String toString() {
            return "(" + key + " -> " + value + ")";
        }
    }

    // Generic utility method
    public static <T> void swap(T[] array, int i, int j) {
        if (i < 0 || i >= array.length || j < 0 || j >= array.length) {
            throw new IndexOutOfBoundsException();
        }
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Generic Container ===");
        Container<String> textContainer = new Container<>("Modern Java 21");
        System.out.println("Stored text: " + textContainer.getValue().toUpperCase());

        Container<Integer> intContainer = new Container<>(42);
        System.out.println("Stored integer doubled: " + (intContainer.getValue() * 2));

        System.out.println("\n=== 2. Multi-Type Generic Pair ===");
        Pair<String, Double> stockPrice = new Pair<>("AAPL", 225.50);
        System.out.printf("Stock: %s | Price: $%.2f%n", stockPrice.getKey(), stockPrice.getValue());

        System.out.println("\n=== 3. Generic Method Swap Demo ===");
        String[] languages = { "Java", "Python", "Rust", "Go" };
        System.out.println("Before swap: " + Arrays.toString(languages));
        swap(languages, 0, 2);
        System.out.println("After swapping indices 0 and 2: " + Arrays.toString(languages));
    }
}
