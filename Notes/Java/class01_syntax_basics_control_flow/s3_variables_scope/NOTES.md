# Variables and Scope — Where a Variable Lives and Who Can See It

Two separate questions: **scope** (which code can name it) and **lifetime/storage** (how long it exists and where).

## The three kinds
| | Local | Instance field | Static field |
|---|---|---|---|
| Declared | in a method/block | in class body | in class body with `static` |
| Created when | the line executes | each `new` | class is initialized (once) |
| Dies when | block ends | object is garbage collected | class is unloaded (practically: app exit) |
| Lives in | the thread's **stack frame** | inside the **object on the heap** | in the class's `Class` object (heap in modern HotSpot; metadata in Metaspace) |
| Default value | **none — must assign** | `0` / `false` / `null` | `0` / `false` / `null` |

> Older notes say "static variables live in the Method Area". Since Java 8 HotSpot keeps class
> *metadata* in Metaspace, but static *values* sit in the `java.lang.Class` object on the heap.
> What matters: exactly **one copy per class**, regardless of how many objects exist.

## Mental model
```
Stack (per thread)              Heap                              Class (once)
main(): s1 ─────────────▶ [name="Alice", xp=120]                  totalLearners = 2
        s2 ─────────────▶ [name="Bob",   xp=95 ]  ◀── each object has its own copy of fields
```

## Locals must be definitely assigned
```java
int bonus;
if (xp > 100) bonus = 10;
System.out.println(bonus);   // compile error: might not have been initialized
```
The compiler does flow analysis; this prevents the "garbage value" bugs of C.

## Block scope and shadowing
- A local lives only inside the nearest `{ }`. A `for (int i...)` counter is gone after the loop.
- A local **cannot** redeclare another local in an enclosing block (compile error).
- A local or parameter **can shadow a field** — and that's the classic bug:
```java
Learner(String name) { name = name; }        // assigns the parameter to itself! field stays null
Learner(String name) { this.name = name; }   // correct
```

## When is a static field the right tool?
- Constants (`static final`), counters shared by all objects (`totalLearners`), caches.
- Wrong when it is really per-object data, or mutable global state used from many threads
  (it is shared by all of them — you'll hit the race conditions in class 9).
- Access with the **class name** (`Learner.total`); `obj.total` compiles but lies about what it does.
