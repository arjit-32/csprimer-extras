# String Basics & Essential String Methods

## 1. What is a String in Java?
In Java, a `String` is **not a primitive type**; it is an object representing an immutable sequence of characters (`java.lang.String`).
- **Zero-Indexed**: The first character is at index `0`, and the last character is at `str.length() - 1`.
- **Immutable**: Once a `String` object is created in memory, its contents **cannot be altered**.
  ```java
  String greeting = "Hello";
  greeting.toUpperCase(); // Returns a NEW String "HELLO"
  System.out.println(greeting); // Still prints "Hello"! Original was NOT changed!
  ```

---

## 2. String Creation: Literal vs. `new String()`

1. **String Literal**:
   ```java
   String s1 = "Java"; // Stored in the String Constant Pool (SCP) in heap memory
   ```
2. **Using `new` Keyword**:
   ```java
   String s2 = new String("Java"); // Forces creation of a separate new heap object
   ```

---

## 3. The Sacred Rule: `==` vs. `.equals()`

- **`==` Operator**: Compares **memory addresses (references)**, NOT contents!
- **`.equals()` Method**: Compares the **actual characters (content)** of the strings.

```java
String a = "hello";
String b = new String("hello");

System.out.println(a == b);      // FALSE! Different memory addresses!
System.out.println(a.equals(b));  // TRUE! Exact same characters!
```

> **Golden Rule for Beginners**:
> **NEVER use `==` to compare strings!** Always use `str1.equals(str2)` or `str1.equalsIgnoreCase(str2)`.

---

## 4. Essential String Methods (Every Developer Must Know)

### A. Inspection & Sizing
- `int length()`: Returns total number of characters.
- `char charAt(int index)`: Returns the character at given index.
- `boolean isEmpty()`: Returns `true` if `length() == 0`.
- `boolean isBlank()` (Java 11+): Returns `true` if empty or contains only whitespace (`"   "`).

### B. Searching & Matching
- `boolean contains(CharSequence s)`: Checks if substring exists.
- `boolean startsWith(String prefix)` / `endsWith(String suffix)`.
- `int indexOf(String str)`: Returns index of first occurrence (or `-1` if not found).
- `int lastIndexOf(String str)`: Returns index of last occurrence.

### C. Extraction & Slicing
- `String substring(int beginIndex)`: From `beginIndex` to end.
- `String substring(int beginIndex, int endIndex)`: From `beginIndex` up to `endIndex` (exclusive).

### D. Transformation (Always returns a new String!)
- `String toUpperCase()` / `toLowerCase()`.
- `String trim()` / `strip()`: Removes leading and trailing whitespace.
- `String replace(oldChar, newChar)` / `replace(target, replacement)`.

### E. Splitting & Joining
- `String[] split(String regex)`: Splits string by delimiter into an array.
- `String.join(delimiter, elements...)`: Joins multiple strings with a separator.
- `String.format(format, args...)`: Formats text using `%s`, `%d`, `%.2f`.

---

## 5. Common Beginner Pitfalls

1. **Forgetting String Immutability**:
   Calling `str.trim()` without assigning:
   ```java
   String username = "  admin  ";
   username.trim(); // BUG: result is discarded!
   username = username.trim(); // CORRECT: reassign the returned string
   ```
2. **`StringIndexOutOfBoundsException`**:
   Calling `str.charAt(str.length())` instead of `str.length() - 1`.
3. **Null Pointer Exception on `.equals()`**:
   ```java
   String input = null;
   input.equals("ADMIN"); // Throws NullPointerException!

   // Safe idiom: Put known constant first!
   "ADMIN".equals(input); // Safely evaluates to false!
   ```
