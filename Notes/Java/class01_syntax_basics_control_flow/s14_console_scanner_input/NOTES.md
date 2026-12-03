# Console Input with `Scanner`

## Mental model: a cursor over a stream of text
`Scanner` reads a stream (`System.in`, a `String`, a file) and moves a **cursor** forward.
- `next()`, `nextInt()`, `nextDouble()` read one **token** — they skip leading whitespace and stop
  *before* the next whitespace. They leave the delimiter (including the `\n` from Enter) unread.
- `nextLine()` reads **everything up to and including the next `\n`**, returns it without the `\n`.

## The newline trap
```
User types:   25⏎Asha⏎            stream: "25\nAsha\n"
nextInt()  →  25                  cursor now sits at  "\nAsha\n"
nextLine() →  ""                  consumes just the leftover "\n"  ← your "skipped input"
nextLine() →  "Asha"
```
Fixes, in order of preference:
1. **Read every line with `nextLine()` and parse yourself** — one rule, no mixed-mode surprises:
   ```java
   int age = Integer.parseInt(scanner.nextLine().trim());
   ```
2. Call a throw-away `scanner.nextLine()` after each `nextInt()`/`nextDouble()`.

## Validate before you trust
Users type `abc` for numbers. `nextInt()` throws `InputMismatchException` and — important — **does not consume
the bad token**, so a naive retry loop spins forever on the same text.
```java
while (!scanner.hasNextInt()) {          // peek without consuming
    System.out.println("Please enter a whole number.");
    scanner.next();                      // discard the bad token
}
int age = scanner.nextInt();
scanner.nextLine();                      // clear the newline
```
Or the line-based version: `try { Integer.parseInt(line) } catch (NumberFormatException e) { ... }`.
Also: `hasNextLine()` / `hasNext()` guard against end-of-input (`NoSuchElementException`).

## Closing
`Scanner` is `AutoCloseable`. For files/strings use try-with-resources:
```java
try (Scanner in = new Scanner(path)) { ... }       // closed automatically, even on exceptions
```
Caution: **closing a Scanner on `System.in` closes `System.in` itself** — later `new Scanner(System.in)` fails with
`NoSuchElementException`. Create one Scanner for the console, share it, and close it only at program end.

## Notes
- Locale matters for `nextDouble()` (`1,5` vs `1.5`); prefer `Double.parseDouble` for fixed formats.
- For anything bigger than a toy, input comes from files, HTTP, or frameworks — but the same ideas
  (tokenise, validate, never trust) apply.
- Tests don't need a keyboard: `new Scanner("42\nAsha\n")` simulates input (the demo does this).
