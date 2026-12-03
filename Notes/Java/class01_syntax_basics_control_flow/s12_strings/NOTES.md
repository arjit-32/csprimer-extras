# Strings — Immutable Objects and the Pool

## Immutability, and *why* it was chosen
`String` has no method that changes it in place; every "modifier" returns a **new** string.
```java
String s = "Java";
s.toUpperCase();          // result discarded — s is still "Java"
s = s.toUpperCase();      // correct: rebind the variable
```
Immutability is a deliberate design:
1. **String pool is safe.** Many variables can share one object without one caller corrupting another's.
2. **Safe as map keys.** `hashCode()` is computed once and cached; the key can't change after insertion.
3. **Security.** A file path or class name validated once can't be altered by another thread before use.
4. **Thread-safe for free.** Nothing to synchronise on read-only data.

## The string pool (and `==`)
A **literal** is interned: the JVM keeps one object per distinct literal in the pool (inside the heap).
```java
String a = "hello";
String b = "hello";               // same pooled object
String c = new String("hello");   // forced NEW object outside the pool
a == b            // true   (same reference)
a == c            // false  (different objects)
a.equals(c)       // true   (same characters)
a == c.intern()   // true   (intern() returns the pooled instance)
```
Mental model: `==` asks "same object?", `.equals()` asks "same content?". **Compare strings with `equals`.**
`==` "works" for literals by accident of the pool and then fails in production on input read from a user/file/DB.

### Compile-time constants are folded
```java
String x = "hel" + "lo";          // javac folds to "hello" → same pooled object: x == "hello" is true
String p = "hel";
String y = p + "lo";              // computed at runtime → NEW object: y == "hello" is false
final String q = "hel";
String z = q + "lo";              // q is a compile-time constant → folded: z == "hello" is true
```
Good interview question; the lesson is never to rely on it.

## Null-safe comparison
```java
input.equals("ADMIN");            // NPE if input is null
"ADMIN".equals(input);            // false — safe
Objects.equals(a, b);             // safe for both sides
```

## Methods worth knowing (concepts, not an API list)
- Indexing is 0-based; `substring(begin, end)` is **end-exclusive**; `charAt(length())` throws.
- `strip()` (Unicode-aware, Java 11) over `trim()`; `isBlank()` vs `isEmpty()`.
- `split(regex)` takes a **regex**: `"a.b".split(".")` returns an empty array; use `split("\\.")`.
- `replace` replaces all literal occurrences; `replaceAll` takes a regex.
- `String.format` / `formatted` for output; `String.join` for delimiters.
- `char` is a UTF-16 unit: `length()` counts those, so `"😀".length()` is 2 (see s2).
- `equalsIgnoreCase`, `compareTo` (lexicographic, for sorting), `contains`, `indexOf`.

## Switch on strings and text blocks
`switch` accepts strings (via `hashCode` + `equals`), so it is content-based, unlike `==`.
Text blocks (Java 15+) keep multi-line text readable:
```java
String json = """
        {"name": "Asha", "xp": 120}
        """;                      // indentation is stripped relative to the closing delimiter
```

## Pitfalls
- Concatenating in a loop is O(n²) — use `StringBuilder` (s13).
- Discarding the return value of a "modifying" method.
- Using `==` on strings, or `switch` on a possibly-null string.
- `new String("x")` is almost never right; it wastes memory and breaks `==` expectations.
