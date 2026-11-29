# Java Generics: Classes, Interfaces & Methods

## 1. Why Generics?
Prior to Java 5, collections stored raw `Object` references:
```java
// Legacy Java 1.4: Raw types and dangerous runtime ClassCastException
List list = new ArrayList();
list.add("Hello");
list.add(Integer.valueOf(42)); // Accidental bug allowed!

String s = (String) list.get(1); // RUNTIME CRASH: ClassCastException
```

### The Three Core Benefits of Generics:
1. **Compile-time Strong Type Checking**: Bugs are caught at compile-time rather than crashing production.
2. **Elimination of Casts**: No manual `(String) obj` casting required.
3. **Generic Algorithm Implementation**: Write algorithms once that work across types safely.

---

## 2. Syntax & Mechanics

### Generic Class:
```java
public class Box<T> {
    private T content;
    public void set(T content) { this.content = content; }
    public T get() { return content; }
}
```

### Generic Interface:
```java
public interface Transformer<I, O> {
    O transform(I input);
}
```

### Generic Method:
Type parameters declared before the return type:
```java
public static <T> void swap(T[] array, int i, int j) {
    T temp = array[i];
    array[i] = array[j];
    array[j] = temp;
}
```

## Standard Type Parameter Naming Conventions:
- `E` - Element (used extensively by the Java Collections Framework)
- `K` - Key (used in Maps)
- `V` - Value (used in Maps)
- `N` - Number
- `T` - Type
- `S, U, V` - 2nd, 3rd, 4th types
