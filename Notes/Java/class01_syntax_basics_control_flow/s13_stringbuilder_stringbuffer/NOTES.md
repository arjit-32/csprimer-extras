# StringBuilder (and StringBuffer) — Building Strings Efficiently

## Why `+` in a loop is slow
`String` is immutable (s12), so every `s += x` allocates a new string and **copies all previous characters**.
```java
String s = "";
for (int i = 0; i < n; i++) s += i;     // copies 1 + 2 + ... + n chars → O(n²) time, lots of garbage
```
Misconception to avoid: modern javac (Java 9+) compiles a *single* `a + b + c` expression to an efficient
`invokedynamic` call (`StringConcatFactory`), so one-off concatenation is fine and often optimal.
It does **not** fix concatenation across loop iterations — each iteration is a separate expression
producing a new full-length string.

## The fix: a mutable buffer
```java
StringBuilder sb = new StringBuilder();
for (int i = 0; i < n; i++) sb.append(i).append(',');   // amortised O(1) per append
String result = sb.toString();                          // one copy at the end → O(n) total
```
Internally: a `char`/`byte` array with spare capacity and a `length` counter.
- `append` writes into spare space; if full, it allocates a bigger array and copies (like `ArrayList`).
- Growth: `newCapacity = oldCapacity * 2 + 2` (or the required size if larger).
  Starting at 16: 16 → 34 → 70 → ... so copies happen only O(log n) times — that's why it's *amortised* O(1).
- `new StringBuilder("Java")` has capacity `16 + 4 = 20`. If you know the size, pre-size with
  `new StringBuilder(expected)` to avoid regrowth.

## StringBuilder vs StringBuffer
| | `StringBuilder` (Java 5) | `StringBuffer` (Java 1.0) |
|---|---|---|
| Synchronised | No | Yes — every method locks |
| Speed | Faster | Slower (lock overhead) |
| Use | Default | Legacy code only |

`StringBuffer`'s thread safety is also **narrower than it looks**: two threads each calling `append` are safe,
but a compound action ("check length then append") is not atomic. In practice a buffer is local to one method,
so you don't need it. If threads really share text, use proper synchronisation (class 10).

## Everyday methods
`append`, `insert(i, x)`, `delete(start, end)` (end exclusive), `deleteCharAt`, `reverse`, `setCharAt`,
`setLength(0)` to reuse, `length`, `charAt`, and `toString` to get an immutable `String`.
Method chaining works because each returns `this`.

## When to use what
- A single expression or a couple of `+` → just use `+` / `String.format`.
- Building text in a loop, or many appends → `StringBuilder`.
- Joining a collection with a delimiter → `String.join(", ", items)` or `Collectors.joining` (class 9).
- Reversing a string, palindromes, in-place edits → `StringBuilder`.

## Gotcha
`StringBuilder` does not override `equals`/`hashCode`: `sb1.equals(sb2)` is identity. Compare `sb1.toString()`
or use `contentEquals` / `compareTo`.
