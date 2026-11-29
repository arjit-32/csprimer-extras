package class01_syntax_basics_control_flow.s11_arrays;

import java.util.Arrays;

/**
 * ArraysDemo — Demonstrates single-dimensional arrays, multidimensional arrays,
 * bounds checking, and java.util.Arrays utilities.
 */
public class ArraysDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Array Allocation & Traversal ===");
        int[] scores = { 92, 78, 85, 96, 88 };
        System.out.println("Array length: " + scores.length);
        System.out.println("Printed via Arrays.toString(): " + Arrays.toString(scores));

        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        double avg = (double) sum / scores.length;
        System.out.printf("Average score: %.2f%n", avg);

        System.out.println("\n=== 2. Sorting and Binary Search ===");
        int[] data = { 45, 12, 89, 23, 7, 56 };
        System.out.println("Before sorting: " + Arrays.toString(data));
        Arrays.sort(data);
        System.out.println("After sorting : " + Arrays.toString(data));

        int searchKey = 23;
        int foundIndex = Arrays.binarySearch(data, searchKey);
        System.out.printf("Value %d found at sorted index: %d%n", searchKey, foundIndex);

        System.out.println("\n=== 3. Multidimensional & Ragged Arrays ===");
        int[][] matrix = {
            { 1, 2, 3 },
            { 4, 5, 6 },
            { 7, 8, 9 }
        };
        System.out.println("Matrix printed via Arrays.deepToString(): " + Arrays.deepToString(matrix));

        System.out.println("\n=== 4. Copying and Resizing Arrays ===");
        String[] original = { "Java", "Python", "C++" };
        String[] expanded = Arrays.copyOf(original, 5);
        expanded[3] = "Rust";
        expanded[4] = "Go";
        System.out.println("Expanded array: " + Arrays.toString(expanded));
    }
}
