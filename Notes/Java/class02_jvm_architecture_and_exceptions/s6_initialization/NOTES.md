# Initialization — Static Init, Instance Init, and When They Run

## Class initialization (once per class, per loader)
The JVM runs the class's **`<clinit>`**: every `static` field initializer and `static { }` block,
**in textual (source) order**, top to bottom — interleaved, *not* "all variables, then all blocks".
```java
class Example {
    static int x = 10;                 // 1. x = 10
    static { x = 20; }                 // 2. x = 20
    static int y = x + 5;              // 3. y = 25
    static { System.out.println(y); }  // 4. prints 25
}
```
If you swap lines 1 and 2, the block runs first and sees the Preparation default `0` (s5), then `x = 10`
overwrites it. **Order in the file is behaviour.**

Rules:
- Runs **once**, thread-safely (the JVM locks the class; other threads wait).
- **Superclass is initialised first**, then the subclass. (Interfaces only if they declare default methods.)
- It is **lazy** — triggered by the first *active use*: `new X()`, calling a static method, reading/writing
  a static field, `Class.forName("X")`, initialising a subclass, running `main` of X.
- **Not triggered by**: declaring a variable of that type, `X.class`, creating an array `new X[3]`,
  or reading a **compile-time constant** (`static final int/String` with a constant expression) —
  javac inlines the value, so the class isn't even touched. Great trick question.

## Instance initialization (every `new`)
Order for `new Child()`:
1. Class init of `Parent`, then `Child` (only the first time).
2. Allocate object, all fields = defaults.
3. **Parent**: instance field initialisers + `{ }` blocks (textual order) → Parent constructor body.
4. **Child**: instance field initialisers + `{ }` blocks → Child constructor body.

`super(...)` is the first thing a constructor does (implicit if you omit it) — that's why the parent's
construction finishes before the child's fields are even assigned.

### Classic trap: calling an overridable method from a constructor
```java
class Report {
    Report() { render(); }                 // runs BEFORE Child's field initialisers
    void render() { }
}
class SalesReport extends Report {
    private String title = "Sales";
    @Override void render() { System.out.println(title.length()); }  // title is still null → NPE
}
```
Never call overridable methods from constructors (or make them `final`/`private`).

## When initialization fails
If a static initializer throws, the JVM wraps it in **`ExceptionInInitializerError`** and marks the class
as erroneous. Every later use gives **`NoClassDefFoundError: Could not initialize class X`** — often the
confusing second line in a production log; the *first* error holds the real cause.
Typical cause: a static `Config` that loads a missing file.

## Practical guidance
- Keep static initialisers cheap and failure-free. Lazy-holder idiom for expensive singletons:
  ```java
  class Registry { private static class Holder { static final Registry I = new Registry(); }
                   static Registry get() { return Holder.I; } }   // initialised on first get(), thread-safe
  ```
- Prefer instance-initialisation in constructors; initialiser blocks are rarely clearer.
- Don't depend on static-init order *across* classes (cyclic static dependencies see half-initialised state).

`InitializationDemo` prints every step so you can verify the order above.
