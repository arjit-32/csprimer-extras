# `static` and `final`

## `static` — belongs to the class, not to an object
**Memory model:** instance fields are stored in each object on the heap (one copy per `new`). A `static` field is stored once with the class itself (class metadata, created when the class is initialised) and is shared by everyone. Thus `static` = "this has nothing to do with any particular instance".

```java
class Order {
    private static int nextId = 1;   // one counter for all orders
    private final int id;            // one per order
    Order() { this.id = nextId++; }
}
```
`new Order()` twice → ids 1 and 2. Full demo: `StaticAndFinalDemo`.

| Member | Meaning | Gotcha |
|---|---|---|
| static field | shared state | **global mutable state**: hard to test, and not thread-safe (`nextId++` is read-modify-write; use `AtomicInteger`, class09) |
| static method | behaviour needing no instance | no `this`, can't touch instance fields; call as `Type.m()` |
| static block | one-time class setup | runs once at class initialisation (see class02 *Initialization*), before any instance |
| static import | use `sqrt(x)` instead of `Math.sqrt(x)` | hurts readability; use rarely |
| static nested class | nested class with no outer instance | class04 |

### Static methods are hidden, not overridden
Overriding = runtime dispatch on the *object*. Static methods have no object, so the call is bound at compile time by the **declared type**. A subclass static method with the same signature **hides** the parent's. `Notifier n = new EmailNotifier(); n.describe()` still uses `Notifier.channel()`. Calling static methods through an instance reference (`obj.staticMethod()`) compiles but is misleading; always use the class name.

### When static is the right tool
- **Utility class**: pure functions, no state (`Math`, `Collections`, `Objects`). Make it `final` with a `private` constructor so nobody instantiates it.
- **Static factory** instead of constructor: `Temperature.ofFahrenheit(212)`, `List.of(...)`, `Integer.valueOf(...)`. Gives names, validation, caching, the option to return a subtype.
- **Constants** (below).
- `main` is static because the JVM must call it before any object exists.

When in doubt, don't make it static: static state couples everything that touches it and makes tests order-dependent.

## `final` — "assigned once / not overridable / not extendable"

| Applied to | Effect |
|---|---|
| variable (field, local, parameter) | can be assigned only once |
| method | cannot be overridden (use when the algorithm's steps are a contract) |
| class | cannot be extended (`String`, `Integer`, `LocalDate`) — protects immutability/security |

- **Blank final**: declared without a value, assigned exactly once (constructor for fields; any single path for locals — `final int limit; if (...) limit = 10; else limit = 5;`). Compiler enforces **every constructor assigns it**.
- Final fields give the Java Memory Model's *safe publication* guarantee: after the constructor finishes, other threads see their values. Another reason immutable classes are thread-safe.

### final reference ≠ immutable object  (biggest misconception)
```java
private final List<String> items = new ArrayList<>();
items.add("mouse");          // fine! the LIST is mutable
items = new ArrayList<>();   // error: the REFERENCE is final
```
`final` freezes the **variable** (which object it points to), not the object's contents. A truly immutable class needs: all fields `final`, class `final` (or no overridable behaviour), no setters, and defensive copies of any mutable inputs/outputs (see `b_encapsulation`).

### Constants
`public static final double GST_RATE = 0.18;` — `static` (one copy), `final` (never changes), `UPPER_SNAKE_CASE`.
- Only constants of **primitive/String** type are truly constant. `static final List<String> NAMES = new ArrayList<>()` is a constant *reference* to a mutable list — wrap with `List.of(...)`.
- **Inlining gotcha**: a *compile-time constant* (`static final int MAX = 3;`, initialised with a constant expression) is copied into the bytecode of every class that uses it. If you change it in library A and recompile only A, class B still uses the old value. `static final int T = Integer.parseInt("500")` is not a constant expression, so it is read at runtime. Also only constant expressions can be `case` labels.
- For a *set of related constants* (days, order states), prefer an `enum` (class05) over `static final int/String`: type-safe, no invalid values, switch-friendly.

### final parameters and locals
Legal and sometimes useful (also required for older anonymous-class capture; lambdas only need *effectively final* — never reassigned). Many teams skip `final` on locals to cut noise; **use it on fields**, where it matters.

## Quick interview answers
- *Can you override a static method?* No, it's hidden; no runtime polymorphism.
- *Can a final method be overloaded?* Yes. Only overriding is blocked.
- *Can a constructor be final/static?* No.
- *`final` vs `finally` vs `finalize`?* keyword / try-block cleanup / deprecated-for-removal object hook; don't use `finalize`.
- *Why is `String` final?* Immutability underpins the string pool, hashing/caching, security (class names, file paths) and thread-safety; a subclass could break all of it.

```bash
# from Notes/Java/
javac -d out class03_encapsulation_and_packages/e_static_and_final/StaticAndFinalDemo.java
java -cp out class03_encapsulation_and_packages.e_static_and_final.StaticAndFinalDemo
```
