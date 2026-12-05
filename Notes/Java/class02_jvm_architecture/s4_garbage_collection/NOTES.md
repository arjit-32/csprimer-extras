# Garbage Collection (GC)

## 1. What & Why
In Java, you don't manually `free()` memory. The **Garbage Collector (GC)** automatically finds objects on the **Heap** that your program can no longer reach and reclaims their memory.
- **Benefit:** Prevents dangling pointers and double-free bugs.
- **Trade-off:** GC uses CPU and can cause brief **Stop-The-World (STW)** pauses where application threads pause while memory is cleaned/compacted.

---

## 2. How GC Knows What Is Garbage: Reachability
HotSpot uses **tracing** from **GC Roots** (not simple reference counting).
- **GC Roots** are starting points guaranteed to be alive:
  - Local variables and parameters in active method stacks
  - `static` fields
  - Active threads
- Anything reachable by following references from a GC Root is **alive**. Anything else is **unreachable (garbage)** and eligible for collection — even circular references (`A → B → A`) if nothing from a root points to them.

```java
Order o = new Order();   // reachable via local variable 'o'
o = null;                // now unreachable -> eligible for GC (collected later, not instantly)
```

---

## 3. Generational Heap: Young vs Old
Studies show **most objects die young** (loop variables, request DTOs, temporary strings). To avoid scanning the entire heap every time, the JVM splits the heap into generations:

```
┌───────────────────────────┐      ┌────────────────────────┐
│ Young Generation          │      │ Old (Tenured) Gen      │
│ [ Eden | Survivor 0 | S1 ]│ ───▶ │ Long-lived objects     │
└───────────────────────────┘      └────────────────────────┘
```

1. **New objects** are allocated in **Eden**.
2. When Eden fills up, a **Minor GC** runs. It is **fast** because most objects are dead and only survivors are copied to a Survivor space.
3. Objects that survive several Minor GCs are promoted to the **Old Generation**.
4. **Major / Full GC** cleans the Old Generation / whole heap. This is **slower** and causes longer pauses.

---

## 4. Main Garbage Collectors
| Collector | Flag | Best for |
|---|---|---|
| **G1 GC** | `-XX:+UseG1GC` (**default** since Java 9) | Balanced latency and throughput for most apps |
| **ZGC** | `-XX:+UseZGC` | Ultra-low pause times (sub-millisecond) on large heaps |
| **Parallel GC** | `-XX:+UseParallelGC` | Batch jobs where raw throughput matters more than pauses |

---

## 5. Can Java Still Have Memory Leaks?
**Yes.** A memory leak in Java means **objects are still reachable, even though your code will never use them again** — so the GC is not allowed to delete them.

Common causes:
1. **`static` collections that grow forever** (e.g., a `static Map` cache with no size limit or eviction).
2. **Unclosed resources** (file streams, DB connections) holding native memory/handles — always use `try-with-resources` (covered in Class 06).
3. **Listeners or callbacks** registered on a long-lived object and never removed.

> **`System.gc()`** is only a *suggestion* to the JVM, not an order. Avoid calling it in production code; let the JVM decide when to collect.
