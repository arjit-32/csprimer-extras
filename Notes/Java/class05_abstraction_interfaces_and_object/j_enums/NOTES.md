# Java Enums: Typesafe Enumerations

## 1. Why `enum`?
Before Java 5, developers used "Integer/String Constant Patterns":
```java
// Legacy Anti-Pattern:
public static final int ORDER_PENDING = 1;
public static final int ORDER_SHIPPED = 2;

void process(int status) { ... }
process(999); // Bug: compiler allows invalid numbers!
```

### The Java `enum` Solution:
An `enum` is a specialized class whose instances are fixed, predefined constants:
```java
public enum OrderStatus {
    PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}
```
- **100% Type-Safe**: You cannot pass an invalid status.
- **Singleton by Design**: Enum constants are instantiated once by the JVM (`==` reference comparison is completely safe!).

---

## 2. Advanced Enum Capabilities

In Java, enums are full-featured classes:
1. **Can Have Fields and Constructors**:
   ```java
   public enum Severity {
       LOW(10), MEDIUM(50), HIGH(100);

       private final int code;
       Severity(int code) { this.code = code; } // Constructor is implicitly private
       public int getCode() { return code; }
   }
   ```
2. **Can Implement Interfaces**: Enums can implement contracts polymorphically.
3. **Built-in Methods**:
   - `values()`: Returns an array of all enum constants in declaration order.
   - `valueOf(String)`: Parses string to enum constant.
   - `name()`: Exact constant identifier.
   - `ordinal()`: Zero-based declaration index (avoid relying on this in business logic).
4. **Specialized High-Performance Collections**:
   - `EnumSet`: Backed by a bit-vector (ultra-fast, zero heap overhead).
   - `EnumMap`: Backed by an array indexed by enum ordinal.
