# Garbage Collection

## What & why
Java frees memory for you: the GC reclaims heap objects that your program can no longer reach. You can't
have dangling pointers or double-frees — but you **can** still run out of memory (leaks, below).
The cost: GC work and occasional **stop-the-world (STW)** pauses where application threads halt.

## "Garbage" = unreachable, not "unused" — GC roots
HotSpot does **tracing** (not reference counting, which can't collect cycles: A→B→A is garbage if nothing
else points in). Start from the **GC roots** and mark everything reachable; the rest is garbage.
GC roots: local variables/parameters in live stack frames, **static fields** (via `Class` objects), active
threads, JNI references, and monitors/classloaders the JVM itself holds.
```java
Order o = new Order();   // reachable: local 'o' is a root
o = null;                // unreachable -> *eligible* for collection (not collected immediately)
```
A cycle with no root path is collected; a small object held by a `static` map is **never** collected.

## Generational hypothesis → generational heap
Empirically *most objects die young* (request DTOs, loop temporaries). So the heap is split:
```
Young generation: Eden | Survivor S0 | S1      Old (tenured) generation
 new objects ──► minor GC copies survivors ──► survivors age ──► promoted after N survivals
```
- **Minor GC**: only the young gen; frequent and fast (cost ∝ *live* objects, not garbage).
- Objects that survive enough minor GCs (**tenuring threshold**, adaptive, **max 15** — the age is a
  4-bit field) or are too big (humongous) go to Old.
- **Major / Full GC**: old gen / whole heap — the expensive one. Many Full GCs = tuning or leak problem.
- G1 and ZGC are *region-based*, but the young/old idea (G1) still applies; ZGC and Shenandoah do most work concurrently.

## Which collector?
| Collector | Flag | Optimises for |
|---|---|---|
| Serial | `-XX:+UseSerialGC` | tiny heaps, single CPU, CLI tools |
| Parallel | `-XX:+UseParallelGC` | **throughput** (batch jobs) |
| **G1** | `-XX:+UseG1GC` (default since Java 9) | balanced; target pause `-XX:MaxGCPauseMillis=200` |
| **ZGC** | `-XX:+UseZGC` (generational by default in newer JDKs) | very low pause (sub-ms…few ms), huge heaps |
| Shenandoah | `-XX:+UseShenandoahGC` (some builds) | low pause, concurrent compaction |

Trade-off triangle: **throughput vs latency vs footprint** — pick two.

## Reference strengths (control *when* an object may be collected)
| Type | Collected when | Use |
|---|---|---|
| Strong (normal `=`) | never while reachable | default |
| `SoftReference` | memory is tight | memory-sensitive caches |
| `WeakReference` | next GC (if only weakly reachable) | canonicalising maps (`WeakHashMap`), metadata keyed by object |
| `PhantomReference` | after finalisation-ready; `get()` always null | post-mortem cleanup (`java.lang.ref.Cleaner`) |

## Memory leaks in a GC'd language
A leak = objects that are **reachable but no longer needed**. The GC can't know that. The usual suspects:
1. **Static collections** that only grow: `static Map<String, Session> CACHE` with no eviction. → bound it (LRU, Caffeine) or use weak/soft refs.
2. **Listeners / callbacks never unregistered** — the publisher keeps the subscriber alive.
3. **`ThreadLocal` in thread pools** — the pool thread lives forever, so the value (and its classloader!) does too. Always `remove()` in `finally`.
4. Inner classes / lambdas capturing `this` and stored somewhere long-lived.
5. Unclosed resources (streams, connections) — leak native memory/handles, not just heap. try-with-resources.
6. Classloader leaks on redeploy → `OutOfMemoryError: Metaspace`.

Diagnose: `jstat -gcutil` (Old doesn't shrink after Full GC), `jmap -histo:live`, heap dump → Eclipse MAT "dominator tree" / "path to GC roots".

## `System.gc()` and `finalize()`
- `System.gc()` is a **hint**; the JVM may ignore it (and `-XX:+DisableExplicitGC` makes it a no-op). Don't ship it.
- `Object.finalize()` is **deprecated for removal** (Java 18, JEP 421): unpredictable timing, can resurrect
  objects, slows GC. Use try-with-resources for deterministic cleanup, `Cleaner` as a safety net.

## See it
```bash
java -Xlog:gc -Xmx64m ...GarbageCollectionDemo
# [0.201s][info][gc] GC(3) Pause Young (Normal) (G1 Evacuation Pause) 30M->5M(64M) 2.1ms
#                                                          before->after(heap size)  pause time
```
`GarbageCollectionDemo` shows reachability, weak references, and a leak-by-static-cache you can watch grow.
