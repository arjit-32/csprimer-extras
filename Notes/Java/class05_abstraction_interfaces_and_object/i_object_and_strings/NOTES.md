# Object Mechanics, equals/hashCode Contract & Strings

## 1. The `java.lang.Object` Superclass
Every class in Java implicitly extends `java.lang.Object`. The two most critical methods to master are:
- `boolean equals(Object obj)`: Defines logical equivalence (identity vs equality).
- `int hashCode()`: Returns an integer hash code used by hashing data structures (`HashMap`, `HashSet`, `Hashtable`).

### The Sacred `equals()` and `hashCode()` Contract
1. **Consistency with equals**: If `a.equals(b)` is `true`, then `a.hashCode()` **MUST** equal `b.hashCode()`.
2. **Reverse is NOT required**: If `a.hashCode() == b.hashCode()`, `a.equals(b)` does **not** have to be true (hash collision).
3. **If `equals()` is overridden, `hashCode()` MUST be overridden**:
   - If you override `equals()` to compare fields, but forget `hashCode()`, two logically equal objects will produce different hash codes.
   - When added to a `HashSet` or used as a key in `HashMap`, the second object will be looked up in the wrong hash bucket and will **never be found**, corrupting collection lookups!

---

## 2. String Mechanics & The String Constant Pool (SCP)

1. **Immutability**:
   - Once a `String` is created on the heap, its character array cannot be modified.
   - Methods like `.toLowerCase()` or `.replace()` return a **new** `String` object.
2. **The String Constant Pool (SCP)**:
   - A special memory region in the Java Heap managed by the JVM.
   - String literals (e.g. `String s = "hello"`) are automatically cached in the pool.
   - Reusing identical literals references the exact same memory address (`s1 == s2` is `true`).
   - Using `new String("hello")` forces creation of a separate new heap object outside the pool (`s1 == s3` is `false`).
3. **`StringBuilder` vs `StringBuffer`**:
   - `StringBuilder`: Fast, non-thread-safe, heap buffer for mutable string building (use by default).
   - `StringBuffer`: Legacy, synchronized methods, slower due to lock overhead (avoid unless legacy API requires it).
4. **Modern Text Blocks (`"""`)**:
   - Multiline strings preserving indentation without tedious `\n` concatenations.
