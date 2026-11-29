# StringBuilder and StringBuffer: Mutable String Buffers

## 1. The Problem with String Concatenation (`+`)
Because `String` is **immutable**, concatenating strings in a loop creates thousands of discarded intermediate objects on the Java heap:
```java
// SEVERE PERFORMANCE ANTI-PATTERN:
String s = "";
for (int i = 0; i < 10_000; i++) {
    s += i; // Allocates a NEW String on every single iteration!
}
// Time Complexity: O(N^2) | Millions of bytes wasted on Heap!
```

---

## 2. The Solution: `StringBuilder` vs. `StringBuffer`

Both classes maintain an internal mutable character/byte buffer that can be modified in-place:

| Feature | `StringBuilder` (Java 5) | `StringBuffer` (Java 1.0) |
| :--- | :--- | :--- |
| **Mutability** | **Mutable** (modifies in place) | **Mutable** (modifies in place) |
| **Thread Safety** | **Not thread-safe** (no synchronization) | **Thread-safe** (all methods are `synchronized`) |
| **Speed / Performance** | **Extremely Fast** (Zero lock overhead) | **Slower** due to synchronization locks |
| **Recommended Use** | **Default choice for 99% of code** | Only when multiple threads share the same buffer |

---

## 3. Buffer Capacity & Resizing Formula

- **Default Initial Capacity**: **16 characters**.
- **Expansion Formula**: When the buffer exceeds its current capacity, it expands according to:
  $$\text{newCapacity} = (\text{oldCapacity} \times 2) + 2$$
  (Or larger if the required string exceeds that).
- **Optimization Tip**: If you know the final text will be large, pre-allocate the capacity to avoid internal array copies:
  ```java
  StringBuilder sb = new StringBuilder(1024); // Reserves 1 KB upfront
  ```

---

## 4. Key Methods
- `append(value)`: Appends text, primitives, or objects to the end.
- `insert(offset, value)`: Inserts characters at a specific index.
- `delete(start, end)`: Removes characters between `start` (inclusive) and `end` (exclusive).
- `reverse()`: Reverses characters in-place.
- `setCharAt(index, ch)`: Mutates a single character.
- `toString()`: Produces the final immutable `String`.
