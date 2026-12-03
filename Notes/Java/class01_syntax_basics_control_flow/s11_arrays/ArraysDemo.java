package class01_syntax_basics_control_flow.s11_arrays;

import java.util.Arrays;

/**
 * ArraysDemo — arrays are objects: defaults, aliasing, shallow copies, covariance.
 */
public class ArraysDemo {

    public static void main(String[] args) {

        System.out.println("=== 1. Defaults ===");
        int[] counts = new int[3];
        String[] names = new String[2];
        System.out.println(Arrays.toString(counts));          // [0, 0, 0]
        System.out.println(Arrays.toString(names));           // [null, null]
        System.out.println("Direct print: " + (counts.toString().startsWith("[I@")));   // true: use Arrays.toString

        System.out.println("\n=== 2. Traversal and average ===");
        int[] scores = {92, 78, 85, 96, 88};
        int sum = 0;
        for (int s : scores) sum += s;
        System.out.printf("Average: %.2f%n", (double) sum / scores.length);   // 87.80

        System.out.println("\n=== 3. Sorting and binary search (sorted input only) ===");
        int[] data = {45, 12, 89, 23, 7, 56};
        Arrays.sort(data);
        System.out.println(Arrays.toString(data));                              // [7, 12, 23, 45, 56, 89]
        System.out.println("index of 23: " + Arrays.binarySearch(data, 23));    // 2
        System.out.println("missing 30 : " + Arrays.binarySearch(data, 30));    // -(insertion point) - 1 = -4

        System.out.println("\n=== 4. Alias vs copy ===");
        int[] original = {1, 2, 3};
        int[] alias = original;
        int[] copy = Arrays.copyOf(original, original.length);
        alias[0] = 99;
        System.out.println("original: " + Arrays.toString(original));           // [99, 2, 3]  (alias)
        System.out.println("copy    : " + Arrays.toString(copy));               // [1, 2, 3]
        System.out.println("== alias: " + (original == alias) + ", == copy: " + (original == copy)); // true, false
        int[] x = {1, 2}, y = {1, 2};
        System.out.println("Arrays.equals(x, y): " + Arrays.equals(x, y));    // true  (content)
        System.out.println("x.equals(y)        : " + x.equals(y));            // false (identity)

        System.out.println("\n=== 5. 2D arrays: shallow vs deep copy ===");
        int[][] grid = { {1, 2, 3}, {4, 5, 6} };
        int[][] shallow = grid.clone();
        shallow[0][0] = 99;                                   // rows are shared!
        System.out.println(Arrays.deepToString(grid));        // [[99, 2, 3], [4, 5, 6]]

        int[][] deep = new int[grid.length][];
        for (int r = 0; r < grid.length; r++) deep[r] = grid[r].clone();
        deep[1][1] = -1;
        System.out.println(Arrays.deepToString(grid));        // unchanged: [[99, 2, 3], [4, 5, 6]]

        int[][] ragged = new int[3][];                        // rows may differ in length
        ragged[0] = new int[1];
        ragged[1] = new int[2];
        ragged[2] = new int[3];
        System.out.println(Arrays.deepToString(ragged));      // [[0], [0, 0], [0, 0, 0]]

        System.out.println("\n=== 6. Covariance -> ArrayStoreException ===");
        Object[] things = new String[2];                      // compiles: String[] is an Object[]
        try {
            things[0] = 42;                                   // compiles, fails at runtime
        } catch (ArrayStoreException e) {
            System.out.println("ArrayStoreException: " + e.getMessage());   // java.lang.Integer
        }

        System.out.println("\n=== 7. 'Resizing' means copying ===");
        String[] langs = {"Java", "Python", "C++"};
        String[] bigger = Arrays.copyOf(langs, 5);            // padded with null
        bigger[3] = "Rust";
        System.out.println(Arrays.toString(bigger));          // [Java, Python, C++, Rust, null]
    }
}
