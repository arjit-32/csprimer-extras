package class06_generics_and_type_erasure.s3_type_erasure_pitfalls;

import java.util.ArrayList;
import java.util.List;

/**
 * TypeErasureDemo — Demonstrates runtime type erasure and its consequences.
 */
public class TypeErasureDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Proof of Runtime Type Erasure ===");
        List<String> stringList = new ArrayList<>();
        List<Integer> intList = new ArrayList<>();

        // Both refer to the identical java.util.ArrayList class at runtime!
        System.out.println("stringList class : " + stringList.getClass().getName());
        System.out.println("intList class    : " + intList.getClass().getName());
        System.out.println("Are runtime classes identical? : " + (stringList.getClass() == intList.getClass()));

        System.out.println("\n=== 2. Generic Array Creation Workaround ===");
        CustomArrayWrapper<String> wrapper = new CustomArrayWrapper<>(5);
        wrapper.set(0, "First Item");
        wrapper.set(1, "Second Item");
        System.out.println("Retrieved from generic array: " + wrapper.get(0));
        System.out.println("Retrieved from generic array: " + wrapper.get(1));
    }

    /**
     * Demonstrates how generic arrays are typically backed by Object[]
     * inside standard Java libraries (such as ArrayList).
     */
    static class CustomArrayWrapper<T> {
        private final Object[] elements;

        public CustomArrayWrapper(int capacity) {
            // this.elements = new T[capacity]; // COMPILE ERROR: Cannot create generic array
            this.elements = new Object[capacity]; // Standard idiom used by ArrayList
        }

        @SuppressWarnings("unchecked")
        public T get(int index) {
            return (T) elements[index]; // Compiler inserts safe cast here
        }

        public void set(int index, T value) {
            elements[index] = value;
        }
    }
}
