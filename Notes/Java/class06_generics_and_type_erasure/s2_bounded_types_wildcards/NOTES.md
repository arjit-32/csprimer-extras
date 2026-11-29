# Bounded Types, Wildcards & The PECS Principle

## 1. Bounded Type Parameters (`<T extends SuperType>`)
Sometimes you want to restrict the types allowed in a generic class or method:
```java
// T must be Number or a subclass of Number (Integer, Double, Float, etc.)
public static <T extends Number> double sum(T num1, T num2) {
    return num1.doubleValue() + num2.doubleValue();
}
```

---

## 2. Generic Invariance (The #1 Confusion for Beginners)
In Java arrays: `Integer[]` IS-A `Number[]` (arrays are **covariant**).
In Java Generics: `List<Integer>` is **NOT** a `List<Number>` (generics are **invariant**)!

### Why? Type Safety:
```java
List<Integer> intList = new ArrayList<>();
// If this were allowed:
List<Number> numList = intList; // COMPILE ERROR!
numList.add(Double.valueOf(3.14)); // Would pollute an Integer list with Double!
```

---

## 3. Wildcards (`?`) & The PECS Principle

To achieve polymorphism with generics, Java provides **Wildcards**:

### A. Upper Bounded Wildcard (`? extends T`):
- Read-only access ("Producer").
- Means: "Some unknown type that is a subtype of `T`".
- You can **GET** values safely as `T`.
- You **CANNOT ADD** values (except `null`), because the compiler cannot guarantee the concrete subtype!

### B. Lower Bounded Wildcard (`? super T`):
- Write-focused access ("Consumer").
- Means: "Some unknown type that is a supertype of `T`".
- You can **ADD** items of type `T` safely.

### The Sacred PECS Rule:
> **P**roducer **E**xtends, **C**onsumer **S**uper!
- If your method **reads** from a collection parameter $\to$ use `<? extends T>`.
- If your method **writes** to a collection parameter $\to$ use `<? super T>`.
- If your method both reads and writes $\to$ use exact type `<T>`.
