# Inheritance

## The question to ask first: "is-a" or "has-a"?
- **is-a** → inheritance (`SavingsAccount` *is a* `BankAccount`)
- **has-a** → composition (a `Car` *has an* `Engine`; it is not an engine)

Inheritance means: *every* operation valid on the parent must stay valid and sensible on the child
(Liskov Substitution Principle). If you can't promise that, don't use `extends`.

```java
class SavingsAccount extends BankAccount {   // child gets the parent's non-private members
    void addInterest() { ... }               // and may add or override behaviour
}
```

## What is actually inherited?
- Object layout: a `SavingsAccount` object in the heap **contains** all parent fields, including `private` ones.
  The child just cannot *name* them (compile-time access rule). Use parent's getters.
- Public/protected/package(same package) methods are inherited and can be overridden.
- **Constructors are NOT inherited** – but every child constructor must call one (see `s3_this_and_super`).
- Every class implicitly `extends Object` → `toString()`, `equals()`, `hashCode()` come from there.

## When inheritance goes wrong
| Smell | Example | Why it hurts |
|---|---|---|
| LSP violation | `Square extends Rectangle` – `setWidth()` must also change height | Code written against `Rectangle` breaks |
| Forced behaviour | `Penguin extends Bird` where `Bird.fly()` exists | Child must throw/ignore parent's contract |
| Fragile base class | `Stack extends Vector` (real JDK mistake) | Stack exposes `insertElementAt()`, breaking stack discipline |
| Reuse-only | `Report extends ArrayList` just to get `add()` | A Report *is not* a list; API leaks |

**Prefer composition**: hold the thing and expose only what you need.
```java
class Stack<T> {
    private final Deque<T> items = new ArrayDeque<>();   // has-a, hidden
    void push(T t) { items.push(t); }
    T pop()        { return items.pop(); }
}
```
Rule of thumb: *"Favor composition over inheritance."* Use inheritance for genuine type hierarchies,
composition for code reuse.

## Types of inheritance
| Shape | Java? |
|---|---|
| Single (B extends A) | Yes |
| Multilevel (C → B → A) | Yes |
| Hierarchical (B, C both extend A) | Yes |
| Multiple (extends A, B) | **No for classes** |
| Hybrid | Only the legal combos above; multiple *type* inheritance is achieved through interfaces |

### Why no multiple class inheritance? The diamond problem
If `D extends B, C` and both override `A.move()`, which one does `D` get? Also two copies of A's state?
Java avoids it: a class has one parent. A class may `implements` many interfaces (type, not state),
and if two interfaces supply the same `default` method the class **must** override and choose
(`B.super.move()`). Covered in class05.

## Pitfalls / interview points
- `private` members aren't inherited *for access*, but exist in memory.
- `final class` can't be extended (`String`); `final` method can't be overridden.
- Inheritance is a compile-time, permanent coupling: changing the parent can silently break every child.
- Don't call overridable methods from constructors (see `s3_this_and_super`).

Run: `InheritanceDemo.java`
