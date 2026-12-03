# Arrays — Fixed-Size Objects on the Heap

## What an array really is
```java
int[] scores = new int[3];
```
```
stack            heap
scores ──▶ [ length=3 | 0 | 0 | 0 ]      one object: a header, a length, then contiguous slots
```
- An array is an **object** (it has `.length`, can be `null`, passed by reference — s2/s8), even `int[]`.
- Elements sit side by side, so `a[i]` is a single address calculation: **O(1)** access.
- Length is fixed at creation. "Resizing" always means *allocate a new array and copy* (`Arrays.copyOf`);
  that is what `ArrayList` does for you (class 7).
- Bounds are checked on every access: bad index → `ArrayIndexOutOfBoundsException`, never memory corruption.

## Default values
Allocation zeroes the slots: `0`, `0.0`, `false`, `'\u0000'`, and **`null` for object arrays**.
`new String[5]` is five `null`s, not five empty strings — `names[0].length()` throws NPE.

## Arrays of arrays (2D)
Java has no real matrix: `int[][]` is an array whose elements are **references to other arrays**.
```
grid ──▶ [ ●, ●, ● ]
           │  │  └─▶ [7, 8, 9]
           │  └────▶ [4, 5, 6]
           └───────▶ [1, 2, 3]
```
So rows can differ in length (`new int[3][]` then assign rows) and `grid[1]` is itself an `int[]`.

## Copying — shallow vs deep
`int[] b = a;` copies the **handle**: `a` and `b` are one array.
`a.clone()` / `Arrays.copyOf(a, n)` make a new array — but only **one level deep**:
```java
int[][] copy = grid.clone();       // new outer array, SAME row arrays
copy[0][0] = 99;                   // grid[0][0] is now 99 too!
```
For arrays of objects, the copy holds the same objects. For a real deep copy, copy each row/element yourself.

## Covariance: legal at compile time, fails at runtime
`String[]` is a subtype of `Object[]`, so this compiles:
```java
Object[] things = new String[2];
things[0] = 42;                    // ArrayStoreException at runtime — the array remembers it holds Strings
```
Generics (class 6) were designed to avoid this: `List<String>` is *not* a `List<Object>`.

## `java.util.Arrays` you'll use constantly
`toString`, `deepToString` (nested), `sort` (O(n log n); dual-pivot quicksort for primitives, TimSort for objects),
`binarySearch` (**sorted input only**, otherwise undefined), `copyOf` / `copyOfRange`, `equals` / `deepEquals`,
`fill`. Note `==` and `.equals()` on arrays compare *identity*; use `Arrays.equals`.
Printing an array directly gives `[I@6d06d69c` — use `Arrays.toString`.

## When not to use an array
When size changes or you need `add`/`remove`/`contains`: use `List`. Arrays are for fixed, performance-sensitive
data and for `main(String[] args)`.
