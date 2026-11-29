# JVM Garbage Collection (GC) Fundamentals

## 1. What is Garbage Collection?
In languages like C and C++, developers must manually allocate and free memory (`malloc` / `free`), leading to memory leaks and dangling pointer crashes.
In Java, **Garbage Collection (GC)** is an automatic background process in the JVM that finds unreferenced objects on the Heap and reclaims their memory.

---

## 2. How Does the JVM Detect Dead Objects? (Reachability Analysis)
Java does **not** use naive reference counting (which fails on circular references).
Instead, HotSpot uses **Tracing Garbage Collection (Root Reachability)**:
- Starts from known **GC Roots**:
  1. Local variables and parameters in active thread stack frames.
  2. Static variables in Metaspace.
  3. Active JNI (native) references.
- An object is **alive** if there is an unbroken chain of references from at least one GC Root.
- Any object unreachable from any GC Root is deemed **garbage** and will be collected.

---

## 3. The Generational Hypothesis & Heap Architecture
Most allocated objects in software die very young (temporary variables, loop buffers, request DTOs).
To optimize performance, HotSpot splits the Java Heap into distinct generations:

```
┌─────────────────────────────────────────────────────────────┐
│                         Java Heap                           │
│  ┌───────────────────────────────┐ ┌─────────────────────┐  │
│  │       Young Generation        │ │   Old Generation    │  │
│  │ ┌──────────┐ ┌─────┐ ┌─────┐  │ │     (Tenured)       │  │
│  │ │   Eden   │ │ S0  │ │ S1  │  │ │                     │  │
│  │ └──────────┘ └─────┘ └─────┘  │ │                     │  │
│  └───────────────────────────────┘ └─────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

1. **Eden Space**: Newly instantiated objects (`new Object()`) are placed here.
2. **Survivor Spaces (S0 & S1)**: Objects that survive a **Minor GC** in Eden are copied to Survivor spaces. They alternate between S0 and S1 with an aging counter (Tenuring Threshold).
3. **Old Generation (Tenured)**: Objects that survive multiple collection rounds (default 15 cycles) are promoted here (e.g. database connection pools, caches).
4. **Minor GC vs. Full GC**:
   - **Minor GC**: Fast, cleans only the Young Generation.
   - **Major / Full GC**: Cleans the entire Heap; causes longer Stop-The-World (STW) pauses.

---

## 4. Modern Garbage Collectors Overview
- **Serial GC** (`-XX:+UseSerialGC`): Single-threaded; for small CLI tools.
- **Parallel GC** (`-XX:+UseParallelGC`): Multi-threaded throughput collector for batch processing.
- **G1 GC** (`-XX:+UseG1GC`): Default in Java 9+; divides heap into hundreds of dynamic regions to meet target pause times.
- **ZGC** (`-XX:+UseZGC`): Ultra-low latency collector (sub-millisecond pause times even on terabyte-sized heaps).

> **Important**: `System.gc()` is merely a **request/hint** to the JVM. The JVM is free to ignore it!
