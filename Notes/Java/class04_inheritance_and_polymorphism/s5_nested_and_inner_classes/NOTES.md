# Nested & Inner Classes

A class declared inside another class. Reason to do it: the inner type only makes sense *together with*
its outer type, so keep it next to it (and hide it with `private`).

```
Nested
├── static nested class      – just a namespaced top-level class
└── inner (non-static)
    ├── member inner class   – needs an outer instance
    ├── local class          – declared inside a method
    └── anonymous class      – local class without a name
```

## The one distinction that matters: is there an outer instance?
- **Static nested**: no. It cannot touch the outer's instance fields. Create with `new Outer.Nested()`.
- **Inner (member/local/anonymous)**: yes. The compiler gives every instance a **hidden reference** to the outer
  object (`Outer.this`). Create with `outer.new Inner()`.

## When to use which
| Need | Use | Example |
|---|---|---|
| Helper/value type tied to outer, no outer state | **static nested** (default choice) | `Map.Entry`, `Builder` for a class, `Node` in a list |
| Needs the outer instance's state | **member inner** | an `Iterator` over the outer collection |
| One-off implementation of an interface | **anonymous** – but today use a **lambda** if it's a functional interface | `Comparator`, `Runnable` |
| Small class used within one method | **local** (rare; records/lambdas often better) | |

Rule: **make nested classes `static` unless you truly need the outer instance.**

## Hidden reference = memory-leak risk
An inner object keeps its outer alive. If a small inner/anonymous object (listener, task, iterator) outlives
the outer (stored in a static registry, cache or thread pool), the whole outer object graph can't be GC'd.
Static nested classes don't have this problem.

## Capturing locals: effectively final
Local and anonymous classes (and lambdas) may use local variables only if they are `final` or **effectively
final** (never reassigned). They capture a *copy* of the value, so allowing mutation would produce
confusing, out-of-sync state.
```java
int limit = 10;
// limit++;   // if uncommented the capture below fails to compile
Runnable r = new Runnable() { public void run() { System.out.println(limit); } };
```

## `Outer.this` and shadowing
Names resolve innermost-first. Use `this.x` (inner), `Outer.this.x` (outer) to disambiguate.

## Example in the demo: LinkedList with Node and Iterator
- `Node` is **static nested** (needs no list state).
- `Itr` is a **member inner** class (reads the list's `head`) – exactly how `ArrayList`/`LinkedList` are built.
- A `for-each` loop works because the list implements `Iterable`.

## Pitfalls
- `new Inner()` from a `static` method fails: *"non-static variable this cannot be referenced"* – you need `outer.new Inner()`.
- Inner classes can't declare static members before Java 16; since 16 they can.
- Serialising an inner class drags the outer along.

Run: `NestedClassesDemo.java`
