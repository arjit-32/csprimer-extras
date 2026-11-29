# Nested & Inner Classes in Java

## 1. What are Nested Classes?
A class defined within another enclosing class:
```java
class OuterClass {
    ...
    class NestedClass {
        ...
    }
}
```

Nested classes fall into two broad categories:
1. **Static Nested Classes**: Declared with `static`.
2. **Inner Classes (Non-Static)**:
   - Member Inner Classes
   - Local Inner Classes (declared inside a method)
   - Anonymous Inner Classes (declared and instantiated inline)

---

## 2. Comparison & Behavior

| Class Type | Has reference to outer `this`? | Instantiation Syntax | Common Purpose |
| :--- | :--- | :--- | :--- |
| **Static Nested Class** | **No** (behaves like a top-level class scoped to Outer) | `new Outer.StaticNested()` | Helper classes, DTOs, Builders (`Map.Entry`) |
| **Member Inner Class** | **Yes** (tied to an instance of `Outer`) | `outerInstance.new Inner()` | Event listeners, internal data structure iterators |
| **Local Inner Class** | **Yes** (scoped strictly to method body) | Inside method body | Method-scoped temporary logic |
| **Anonymous Inner Class** | **Yes** (no name, implements interface inline) | `new Interface() { ... }` | Quick one-off callbacks (historically before Lambdas) |
