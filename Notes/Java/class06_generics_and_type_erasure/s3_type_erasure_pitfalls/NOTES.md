# Type Erasure & Generic Pitfalls

## 1. What is Type Erasure?
Generics were introduced to Java in 2004 (Java 5) with a strict constraint: **they had to maintain 100% backward binary compatibility with legacy pre-Java 5 JVM bytecode.**

To achieve this without changing JVM bytecode architecture:
- Java implements generics strictly through **Type Erasure** in the compiler (`javac`).
- The compiler checks all generic types at compile time.
- Once verified, the compiler **erases** all type parameters and replaces them with:
  - `Object` (for unbounded type parameters `<T>`).
  - The upper bound (e.g. `Number` for `<T extends Number>`).
- The compiler inserts explicit casts in bytecode automatically where needed.

```java
// What you write:
public class Box<T> {
    private T value;
    public T get() { return value; }
}

// What the JVM actually sees in bytecode after Type Erasure:
public class Box {
    private Object value;
    public Object get() { return value; }
}
```

---

## 2. Fundamental Generic Limitations & Pitfalls

Because generic type information is erased at runtime:

1. **No Primitive Type Arguments**:
   - `List<int>` is ILLEGAL. Must use boxed wrappers (`List<Integer>`).
2. **Cannot Instantiate Generic Type Directly**:
   - `new T()` is ILLEGAL (the JVM doesn't know what concrete class `T` represents at runtime).
3. **Cannot Create Generic Arrays**:
   - `new T[10]` is ILLEGAL. Must use `(T[]) new Object[10]` or `Array.newInstance(Class<T>, size)`.
4. **Cannot Use `instanceof` with Generic Type Parameters**:
   - `if (obj instanceof List<String>)` is ILLEGAL. Only raw type checks `if (obj instanceof List<?>)` are permitted.
5. **Static Fields Cannot Reference Class Type Parameters**:
   - `private static T sharedValue;` is ILLEGAL (static members are shared across all instances of the class).
