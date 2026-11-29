# Arrays in Java

## 1. What is an Array?
An array is a fixed-size, contiguous block of memory on the heap that stores multiple elements of the **same data type**.
- Zero-indexed: Elements range from index `0` to `array.length - 1`.
- Fast random access: $O(1)$ lookup time via memory address offset.
- Fixed length: Once created on the heap, an array's length **cannot be resized**.

---

## 2. Declaration, Allocation & Initialization

```java
// 1. Declaration & separate allocation (default values: 0, 0.0, false, null)
int[] numbers = new int[5]; // Allocates 5 ints initialized to 0

// 2. Direct initialization with values
String[] fruits = { "Apple", "Mango", "Banana" };

// 3. Anonymous array initialization
printArray(new double[]{ 1.5, 2.8, 3.9 });
```

---

## 3. Multidimensional Arrays (Arrays of Arrays)
In Java, multidimensional arrays are implemented as **arrays of array references** (ragged/jagged arrays):
```java
int[][] matrix = {
    { 1, 2, 3 },
    { 4, 5, 6 },
    { 7, 8, 9 }
};

// Ragged array:
int[][] ragged = new int[2][];
ragged[0] = new int[2];
ragged[1] = new int[4];
```

---

## 4. Crucial `java.util.Arrays` Utility Methods
- `Arrays.toString(arr)`: Pretty-prints single-dimensional arrays.
- `Arrays.deepToString(arr)`: Pretty-prints multidimensional arrays.
- `Arrays.sort(arr)`: Sorts elements using Dual-Pivot Quicksort ($O(n \log n)$).
- `Arrays.binarySearch(arr, key)`: Fast $O(\log n)$ search (requires array to be sorted first).
- `Arrays.copyOf(arr, newLength)`: Creates a new resized array with copied elements.
- `Arrays.equals(arr1, arr2)`: Compares elements for content equality.
