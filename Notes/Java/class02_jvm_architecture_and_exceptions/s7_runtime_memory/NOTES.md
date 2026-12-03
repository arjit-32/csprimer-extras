# JVM Runtime Memory — Stack vs Heap (and the rest)

## Shared vs per-thread
| Area | Scope | Holds | Fails with |
|---|---|---|---|
| **Heap** | all threads | objects, arrays, String pool, `Class` mirrors (incl. static fields) | `OutOfMemoryError: Java heap space` |
| **Metaspace** (method area) | all threads | class metadata, bytecode, runtime constant pool; *native memory* | `OutOfMemoryError: Metaspace` |
| **Java stack** | per thread | one *frame* per active call: locals, operand stack | `StackOverflowError` |
| **PC register** | per thread | address of the next bytecode instruction | — |
| **Native method stack** | per thread | frames for native (JNI) code | `StackOverflowError` / OOM |

## A concrete trace
```java
public class Main {
    public static void main(String[] args) {
        int qty = 3;                                   // (1)
        Order order = new Order("A-101", qty);         // (2)
        double total = priceOf(order);                 // (3)
    }
    static double priceOf(Order o) {                   // (4)
        double unit = 19.99;
        return o.qty() * unit;
    }
}
```
```
 STACK (main thread)                       HEAP
 ┌───────────────────────┐
 │ priceOf  o ──────────────────────┐
 │          unit = 19.99  │         │      ┌─────────────────────┐
 ├───────────────────────┤         └─────▶│ Order               │
 │ main     args ─▶ [String[]]      ┌────▶│  id  ─▶ "A-101"      │
 │          qty = 3       │         │     │  qty = 3             │
 │          order ────────────────────┘    └─────────────────────┘
 │          total         │
 └───────────────────────┘
```
- (1) `qty` is a primitive **local**: the value 3 sits in `main`'s frame.
- (2) `new` allocates the `Order` **object on the heap**; `order` (in the frame) holds only a *reference*.
- (3)/(4) Calling `priceOf` pushes a new frame; **the reference is copied, the object is not** — this is
  why Java is "pass-by-value, where the value of an object variable is a reference".
- When `priceOf` returns, its frame is popped instantly — `unit` and `o` vanish. The `Order` stays on the
  heap until the GC finds it unreachable (s12). Stack memory needs no GC; it is freed by popping.

Consequences worth remembering:
- Local variables are thread-safe by construction (each thread has its own stack); heap objects are not.
- A *field* of primitive type lives in its object on the heap, not on the stack.
- Static fields: in the `Class` object on the heap (HotSpot), reachable via Metaspace metadata.

## The two classic errors
**StackOverflowError** — call depth exceeds the thread stack (default ~512 KB–1 MB). Cause: runaway
recursion (missing base case, cyclic `toString()`/`equals()`/JSON serialisation). Fix the recursion;
`-Xss2m` only buys time.
```java
static int depth(int n) { return depth(n + 1); }   // each call = 1 frame → SOE after ~10-20k calls
```
**OutOfMemoryError: Java heap space** — live (reachable) data exceeds `-Xmx`. Usually a leak (unbounded
cache/list) or loading too much (`SELECT *` into a `List`). `OutOfMemoryError: Metaspace` — too many
classes (classloader leaks on redeploy, runaway dynamic proxies/bytecode generation).

## Sizing flags
```
-Xms512m -Xmx2g     initial / max heap (set equal in servers to avoid resize pauses)
-Xss512k            stack size per thread  → 1000 threads × 1 MB = ~1 GB of stack!
-XX:MaxMetaspaceSize=256m   (unbounded by default)
-XX:+HeapDumpOnOutOfMemoryError   always enable in production; analyse with Eclipse MAT / VisualVM
```
Containers: modern JVMs respect cgroup limits; default max heap ≈ 25% of container memory
(`-XX:MaxRAMPercentage` to tune).

## Interview gotchas
- "Strings live in the heap, not the stack" — only the *reference* `s` is on the stack.
- Escape analysis can let the JIT avoid heap allocation altogether (stack/scalar replacement) — "all
  objects are on the heap" is the *model*, not a guarantee of the optimiser.
- More threads ≠ more heap; each adds a stack outside the heap (hence virtual threads in class 12).
