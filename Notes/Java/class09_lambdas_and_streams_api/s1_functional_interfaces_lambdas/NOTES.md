# Functional Interfaces, Lambdas & Method References

## 1. What is a Functional Interface?
An interface with **exactly one abstract method** (SAM - Single Abstract Method).
- Can contain any number of `default` or `static` methods.
- Annotated with `@FunctionalInterface` to instruct the compiler to enforce the SAM rule.

---

## 2. Standard Built-in Functional Interfaces (`java.util.function`)

| Interface | Method Signature | Purpose | Example |
| :--- | :--- | :--- | :--- |
| **`Predicate<T>`** | `boolean test(T t)` | Evaluates a boolean condition | `s -> s.length() > 5` |
| **`Function<T, R>`** | `R apply(T t)` | Transforms input `T` into output `R` | `s -> s.toUpperCase()` |
| **`Consumer<T>`** | `void accept(T t)` | Consumes input (side-effect, returns void) | `System.out::println` |
| **`Supplier<T>`** | `T get()` | Generates/supplies a value with no input | `() -> UUID.randomUUID()` |
| **`BiFunction<T, U, R>`**| `R apply(T t, U u)` | Transforms 2 inputs into 1 output | `(a, b) -> a + b` |

---

## 3. Lambda Expressions & Method References

### Lambda Syntax:
```java
(parameters) -> expression
(parameters) -> { statements; return value; }
```

### The 4 Kinds of Method References (`::` operator):
1. **Reference to a static method**: `Math::max` equivalent to `(a, b) -> Math.max(a, b)`
2. **Reference to an instance method of an existing object**: `System.out::println` equivalent to `x -> System.out.println(x)`
3. **Reference to an instance method of an arbitrary object of a particular type**: `String::toUpperCase` equivalent to `s -> s.toUpperCase()`
4. **Reference to a constructor**: `ArrayList::new` equivalent to `() -> new ArrayList<>()`
