# Pattern Matching for switch (Java 21 LTS)

## 1. First Principles & Motivation

In traditional Java (Java 1.0–16), multi-branch polymorphic logic suffered from severe ceremony and fragility:
1. **The `instanceof` + Explicit Cast Anti-Pattern**:
   ```java
   // Legacy Java idiom (repetitive, error-prone, casts pollute bytecode)
   if (obj instanceof String) {
       String s = (String) obj; // redundant cast
       System.out.println(s.toLowerCase());
   } else if (obj instanceof Integer) {
       Integer i = (Integer) obj; // redundant cast
       System.out.println(i.doubleValue());
   }
   ```
2. **Traditional `switch` Limitations**:
   - Only accepted primitives (`byte`, `short`, `char`, `int`), boxed wrappers, `String`, and `enum`.
   - Prone to accidental fall-through when omitting `break`.
   - Threw `NullPointerException` immediately if the selector expression evaluated to `null`.
   - Could not inspect object types or test conditional expressions within cases.

### The Modern Solution
Java 21 finalizes **Pattern Matching for `switch` (JEP 441)**:
- Enables `switch` over **any object reference**.
- Introduces **Type Patterns** (`case String s -> ...`), binding the safely cast variable directly.
- Introduces **Guarded Patterns** with the `when` clause for fine-grained boolean conditions.
- Explicitly handles `null` in case labels (`case null -> ...`).
- Enforces **Exhaustiveness checking** when switching over sealed class hierarchies.

---

## 2. Core Concepts & Syntax

### A. Type Patterns & Arrow Syntax (`->`)
No fall-through risk, no `break` statements needed:
```java
String formatValue(Object obj) {
    return switch (obj) {
        case Integer i -> String.format("int %d", i);
        case Long l    -> String.format("long %d", l);
        case Double d  -> String.format("double %.2f", d);
        case String s  -> String.format("String '%s'", s);
        default        -> obj.toString();
    };
}
```

### B. Guarded Patterns (`when` clause)
Refine patterns with boolean conditions without nesting `if` checks:
```java
String evaluateGrade(Object score) {
    return switch (score) {
        case Integer i when i >= 90 -> "Distinction: " + i;
        case Integer i when i >= 50 -> "Pass: " + i;
        case Integer i              -> "Fail: " + i;
        case String s when s.equalsIgnoreCase("absent") -> "Did not attend";
        default -> "Invalid score format";
    };
}
```

### C. Direct `null` Handling
In legacy Java, `switch(obj)` threw NPE before checking any case. In Java 21, you can explicitly match `null`:
```java
switch (obj) {
    case null     -> System.out.println("Encountered null!");
    case String s -> System.out.println("String: " + s);
    default       -> System.out.println("Other object");
}
```
You can also combine `null` with `default`:
```java
case null, default -> System.out.println("Unknown or null");
```

### D. Exhaustiveness with Sealed Classes
When switching over a `sealed interface` or `sealed class`, the compiler mathematically guarantees whether all permitted subtypes are handled. If every subtype is covered, **no `default` clause is required**.

If a developer later adds a new permitted subclass to the sealed hierarchy, the compiler immediately produces a build error at the switch site:
```
[ERROR] the switch expression does not cover all possible input values
```
This turns subtle runtime oversights into instant compile-time guarantees.

---

## 3. Memory & Runtime Behavior (JVM / Bytecode)

1. **`SwitchBootstraps.typeSwitch`**:
   - Under the hood, modern pattern matching switch does *not* generate long chains of `instanceof` bytecode.
   - The compiler generates an `invokedynamic` call site targeting `java.lang.runtime.SwitchBootstraps.typeSwitch`.
   - HotSpot optimizes this call site at runtime using internal lookup tables and inline caches, achieving $O(1)$ to $O(K)$ dispatch depending on class hierarchy depth.
2. **Variable Scoping & Stack Frames**:
   - Pattern variables (e.g., `s` in `case String s`) exist **only** within their case arm. They are stored in local variable slots and are out of scope for subsequent cases, eliminating variable leakage.

---

## 4. Common Pitfalls & Compiler Rules

| Pitfall | Problem | Modern Solution |
| :--- | :--- | :--- |
| **Dominance Violation** | Placing a supertype case *before* a subtype case makes the subtype unreachable. Compiler fails: `this case label is dominated by a preceding case label`. | Always order patterns from **most specific** to **most general** (`Integer` before `Number`, `Number` before `Object`). |
| **Unguarded Dominance** | An unguarded `case String s` placed before `case String s when s.isEmpty()` dominates it. | Place guarded cases (`when`) **before** the unconditional type pattern. |
| **Missing Exhaustiveness** | Omitting a subtype in a sealed hierarchy or omitting `default` on an open type. | Implement all sealed subtypes or provide a meaningful fallback. |

---

## 5. Teaching Talking Points & Classroom Discussion

- **Ask Students**: *"Why does Java forbid `default` when all branches of a sealed hierarchy are already covered?"*
  - *Answer*: It doesn't strictly forbid it, but omitting `default` is a software engineering superpower: if someone adds a new subclass tomorrow, omitting `default` forces the compiler to alert you to handle the new case everywhere!
- **Contrast**: Compare how clean `when` is compared to Python 3.10 `match / case` guards and Rust `match` guards.
