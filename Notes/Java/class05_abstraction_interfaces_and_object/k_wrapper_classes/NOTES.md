# Wrapper Classes, Autoboxing & The Integer Cache Trap

## 1. Why Do Wrapper Classes Exist?
Java is an object-oriented language, but its 8 primitive types (`int`, `boolean`, `double`, etc.) are **not objects**—they are raw binary values for CPU performance.

However, many Java features require Objects:
1. **Java Collections Framework**: Cannot store primitives (`List<int>` is ILLEGAL; must use `List<Integer>`).
2. **Generics**: Type parameters only accept object reference types (`Box<Double>`).
3. **Nullability**: Primitives cannot be `null` to represent "missing" database values.

---

## 2. The 8 Wrapper Classes (`java.lang.*`)
`Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`, `Character`, `Boolean`.
All numeric wrapper classes extend `java.lang.Number`. All wrappers are **immutable** and **final**.

---

## 3. Autoboxing and Unboxing (Java 5+)
- **Autoboxing**: Automatic conversion that the Java compiler makes between the primitive types and their corresponding object wrapper classes:
  ```java
  Integer num = 42; // Compiler translates to: Integer.valueOf(42)
  ```
- **Unboxing**: Converting an object of a wrapper type to its corresponding primitive value:
  ```java
  int value = num; // Compiler translates to: num.intValue()
  ```

### The Unboxing NullPointerException Trap:
```java
Integer count = null; // Legal
int total = count + 5; // RUNTIME CRASH: NullPointerException on count.intValue()!
```

---

## 4. The Famous "Integer Cache Trap" (Interview Classic)

Look at this code:
```java
Integer a = 127;
Integer b = 127;
System.out.println(a == b); // TRUE!

Integer c = 128;
Integer d = 128;
System.out.println(c == d); // FALSE!
```

### Why?
By default, the JVM caches `Integer` instances for values between **`-128` and `127`** (the Java Language Specification standard).
- When autoboxing calls `Integer.valueOf(127)`, it returns a pre-cached singleton object from the `IntegerCache` array.
- For `128` and above, `Integer.valueOf()` allocates a **brand-new object** on the Heap!
- Because `==` checks reference identity, `a == b` is true, but `c == d` is false!

> **Golden Rule**:
> **Never compare boxed wrapper objects with `==`!** Always use `obj1.equals(obj2)` or unbox to primitives first!
