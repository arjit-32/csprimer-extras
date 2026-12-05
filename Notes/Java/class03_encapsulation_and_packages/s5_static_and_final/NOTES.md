# `static` and `final`

## 1. `static` — Belongs to the Class, Not an Object
- **Instance members** belong to each object (`new Order()` creates a separate copy).
- **`static` members** belong to the class itself — shared across all instances.

```java
class Order {
    private static int nextId = 1;   // shared counter across all orders
    private final int id;            // unique per order
    Order() { this.id = nextId++; }
}
```

| Member | Meaning | Rule / Gotcha |
|---|---|---|
| `static` field | Shared class-level state | Avoid mutable global state; not thread-safe without `AtomicInteger` (Class 10) |
| `static` method | Needs no object (`Math.max`) | Has no `this`; cannot directly access instance fields |
| `static { }` block | One-time class setup | Runs once when the class loads (Class 02) |

- **Static methods are hidden, not overridden:** calling `static` methods uses the declared class name (`Order.count()`), not runtime polymorphism.
- **Common uses:** stateless utility classes (`Math`, `Collections`), constants, `main()`, and named factory methods (`List.of(...)`).

---

## 2. `final` — Cannot Be Reassigned / Overridden / Extended
| Applied to | Effect |
|---|---|
| **Variable / field** | Can be assigned **only once** (must be set at declaration or in every constructor) |
| **Method** | Cannot be overridden by subclasses |
| **Class** | Cannot be extended (e.g., `String`, `Integer`) |

### `final` reference ≠ immutable object
```java
private final List<String> items = new ArrayList<>();
items.add("mouse");          // Allowed! The list's contents can still change
items = new ArrayList<>();   // Compile error! The reference cannot be reassigned
```
To make an object truly immutable, make the class and fields `final`, remove setters, and use immutable collections (`List.of(...)`) or defensive copies (`s2_encapsulation`).

---

## 3. Constants
```java
public static final double GST_RATE = 0.18;
```
- Use `UPPER_SNAKE_CASE` for `static final` constants.
- For a fixed set of choices (e.g., `PENDING`, `SHIPPED`), prefer an `enum` (Class 05) over `int` or `String` constants.

---

## Demo
Run `StaticAndFinalDemo.java` to see shared counters, `final` behavior, and static utilities in action.
