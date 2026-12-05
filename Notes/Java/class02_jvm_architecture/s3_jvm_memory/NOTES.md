# JVM Memory: Stack, Heap & Metaspace

## 1. The 3 Memory Areas You Need to Know
| Area | Scope | What lives here | Cleaned by | When full |
|---|---|---|---|---|
| **Stack** | Per thread | Method call frames, local primitives, **references** to objects | Automatically popped when a method returns | `StackOverflowError` |
| **Heap** | Shared (all threads) | All objects (`new ...`), arrays, String pool | Garbage Collector (GC) | `OutOfMemoryError: Java heap space` |
| **Metaspace** | Shared (all threads) | Loaded class definitions/metadata (lives in native OS memory) | GC (rarely, on class unloading) | `OutOfMemoryError: Metaspace` |

---

## 2. How Stack & Heap Work Together
```java
public class Main {
    public static void main(String[] args) {
        int qty = 3;                              // (1) local primitive on Stack
        Order order = new Order("A-101", qty);    // (2) reference on Stack -> object on Heap
        double total = priceOf(order);            // (3) new Stack frame; reference is copied
    }

    static double priceOf(Order o) {              // (4) 'o' points to the SAME Order on Heap
        double unit = 19.99;
        return o.qty() * unit;
    }
}
```

```
 STACK (main thread)                       HEAP (shared)
 ┌───────────────────────┐
 │ priceOf:  o ─────────────────────┐
 │           unit = 19.99│          │     ┌──────────────────────┐
 ├───────────────────────┤          └────▶│ Order                │
 │ main:     qty = 3     │          ┌────▶│   id  ─▶ "A-101"     │
 │           order ─────────────────┘     │   qty = 3            │
 └───────────────────────┘                └──────────────────────┘
```

**Key takeaways from this picture:**
- **Stack is temporary:** When `priceOf` finishes, its frame (`o` and `unit`) is popped immediately. The `Order` stays on the Heap until the GC collects it.
- **Pass-by-value:** Passing `order` to `priceOf` copies the **reference** (address), not the object itself. Both `order` and `o` point to the same Heap object.
- **Thread safety:** Every thread gets its own Stack, so **local variables are naturally thread-safe**. The Heap is shared, so multiple threads mutating the same object need synchronization.
- **Primitive fields:** A primitive *local variable* (`qty`) lives on the Stack, while a primitive *field inside an object* (`o.qty`) lives inside that object on the Heap.

---

## 3. The Two Classic Memory Errors
1. **`StackOverflowError`:** Call stack runs out of space.
   - *Cause:* Missing base case in recursion, or infinite mutual calls (e.g., cyclic `toString()`).
   - *Fix:* Fix the recursion bug; increasing stack size only delays the crash.
2. **`OutOfMemoryError: Java heap space`:** Heap is full of objects that are still reachable.
   - *Cause:* Heap size too small for the workload, or a memory leak (e.g., an ever-growing list/cache).

---

## 4. Useful JVM Memory Flags
```bash
-Xms512m    # initial heap size
-Xmx2g      # maximum heap size (commonly set equal to -Xms on servers)
-Xss512k    # stack size per thread
```
> Note: Having 1,000 threads with a 1 MB stack uses ~1 GB of memory just for stacks (which is why Java 21 introduced lightweight Virtual Threads in Class 13).
