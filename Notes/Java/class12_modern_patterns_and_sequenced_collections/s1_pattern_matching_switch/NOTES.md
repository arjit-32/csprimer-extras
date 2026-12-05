# Pattern Matching for `switch` (Java 21)

## 1. Why Pattern Matching in `switch`?
Old Java required verbose `if (obj instanceof Foo)` chains with manual casts, and `switch` only worked on primitives, wrappers, `String`, and `enum`s (and crashed on `null`).

Java 21 lets `switch` match **any object type**, bind a typed variable directly, handle `null`, and check boolean conditions with `when`.

---

## 2. Core Syntax

### Type Patterns & Arrow Syntax (`->`)
No `break` needed and no accidental fall-through:
```java
String formatValue(Object obj) {
    return switch (obj) {
        case null      -> "null";
        case Integer i -> "int: " + i;
        case Double d  -> String.format("double: %.2f", d);
        case String s  -> "String: " + s;
        default        -> obj.toString();
    };
}
```

### Guarded Patterns (`when`)
Add extra conditions directly on a case:
```java
String evaluateGrade(Object score) {
    return switch (score) {
        case Integer i when i >= 90 -> "Distinction: " + i;
        case Integer i when i >= 50 -> "Pass: " + i;
        case Integer i              -> "Fail: " + i;
        case String s when s.equalsIgnoreCase("absent") -> "Did not attend";
        default -> "Invalid score";
    };
}
```

---

## 3. Exhaustiveness with `sealed` Types
When switching over a `sealed` class or interface, the compiler verifies that **every permitted subtype** is handled — so **no `default` is needed**.
- If someone adds a new subtype later, the compiler flags every `switch` that forgot to handle it.

---

## 4. Common Pitfalls
| Pitfall | Problem | Fix |
|---|---|---|
| **Supertype before subtype** | `case Number n` before `case Integer i` makes `Integer` unreachable (compile error) | Put **most specific** types first |
| **Unguarded before guarded** | `case String s` before `case String s when s.isEmpty()` dominates it | Put `when` cases **before** the plain type pattern |
| **Forgetting `null`** | `switch (obj)` still throws `NullPointerException` if `obj` is `null` and there is no `case null` | Add `case null -> ...` (or `case null, default -> ...`) |
