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

## 2. Quick Recap: Strings (`String`, Pool & `StringBuilder`)
*(Covered in detail in Class 01 `s12_strings` and `s13_stringbuilder_stringbuffer` — quick recap here alongside `Object`.)*
- **`String` is immutable:** methods like `.toLowerCase()` return a new `String`.
- **String Constant Pool:** literals (`"hello"`) are reused from the pool (`s1 == s2` is `true`), whereas `new String("hello")` creates a separate heap object (`s1 == s3` is `false`). Always compare content with `.equals()`.
- **Mutable building & multiline text:** use `StringBuilder` inside loops and text blocks (`"""`) for multiline strings.
