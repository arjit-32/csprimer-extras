# Exception Handling

## 1. Why Exceptions Exist
Instead of returning cryptic error codes (`-1`, `null`) from every method, exceptions let you:
1. Keep the **happy path** separate from error-handling logic.
2. Let errors **propagate** up the call stack to a place that knows how to handle them.
3. Get a **stack trace** showing exactly where and why the failure happened.

---

## 2. Exception Hierarchy
```
Throwable
├── Error                JVM/system failures — do NOT catch (OutOfMemoryError, StackOverflowError)
└── Exception
    ├── Checked          Must handle with try-catch or declare 'throws' (IOException, SQLException)
    └── RuntimeException Unchecked — compiler does NOT force handling
                         (NullPointerException, IllegalArgumentException, IndexOutOfBoundsException)
```

### Checked vs Unchecked — When to use which
- **Checked (`extends Exception`):** Recoverable, external failures a caller can realistically handle (missing file, network timeout, insufficient balance).
- **Unchecked (`extends RuntimeException`):** Programming bugs or invalid usage (passing `null`, negative quantity, index out of bounds). Fix the bug instead of catching it.

> **Modern practice:** Many frameworks (like Spring) prefer unchecked domain exceptions so `throws` doesn't clutter every method signature, though both are important to understand.

---

## 3. `try / catch / finally`
```java
try {
    account.withdraw(500);
} catch (InsufficientBalanceException e) {            // specific first
    System.out.println("Short by " + e.getShortfall());
} catch (IllegalArgumentException | IllegalStateException e) { // multi-catch (unrelated types)
    System.out.println("Invalid request: " + e.getMessage());
} finally {
    System.out.println("Always runs (cleanup)");      // runs on success OR exception
}
```
- **Order matters:** Put **more specific** exception classes before general ones (`NumberFormatException` before `IllegalArgumentException` / `Exception`), otherwise it won't compile.
- **Catch narrowly:** Avoid `catch (Exception e)` everywhere, and never catch `Throwable` or `Error`.
- **Never `return` or `throw` inside `finally`:** It silently overrides the real return value or exception!

---

## 4. `try-with-resources` (Always Prefer for Cleanup)
Any resource implementing `AutoCloseable` (files, scanners, DB connections) is closed **automatically** when the block exits — in **reverse order** of opening, even if an exception is thrown:

```java
try (var reader = new FileReader("data.txt");
     var writer = new FileWriter("out.txt")) {
    // use reader and writer
}   // writer.close() runs, then reader.close()
```

---

## 5. `throw`, `throws`, Custom Exceptions & Chaining
- **`throw`** actually throws an exception object: `throw new IllegalArgumentException("bad age");`
- **`throws`** goes in a method signature to warn callers about checked exceptions: `void read() throws IOException`

### Creating a custom exception & keeping the root cause
```java
public class InsufficientBalanceException extends Exception {
    private final double shortfall;

    public InsufficientBalanceException(String msg, double shortfall) {
        super(msg);
        this.shortfall = shortfall;
    }

    public double getShortfall() { return shortfall; }
}
```
When wrapping a low-level exception into a higher-level one, **always pass the original exception `e` as the cause** so you don't lose the stack trace:
```java
try {
    repo.save(order);
} catch (SQLException e) {
    throw new OrderException("Failed to save order", e);  // keep 'e'!
}
```

---

## 6. Reading a Stack Trace
```
Exception in thread "main" OrderException: Failed to save order
    at OrderService.place(OrderService.java:31)
    at Main.main(Main.java:9)
Caused by: java.sql.SQLException: Connection refused    <-- Read the LAST "Caused by" first!
    at Repository.save(Repository.java:18)
```
Read the **last `Caused by:`** first to find the root problem, then look at the first line from *your* code.

---

## 7. Common Mistakes to Avoid
1. **Empty `catch` block:** `catch (Exception e) { }` hides bugs silently. Always handle or log.
2. **Using exceptions for normal control flow:** Don't use `try { Integer.parseInt(s); } catch` in a loop when an `if` check works. Exceptions are expensive because capturing stack traces is slow.
3. **Fail fast:** Validate inputs at the start of a method (`Objects.requireNonNull`, `IllegalArgumentException`) rather than letting bad data fail 10 methods later.

---

## Demos in This Folder
| File | What it shows |
|---|---|
| `ExceptionBasicsDemo.java` | Common unchecked exceptions, catch order, multi-catch, checked `throws` |
| `TryWithResourcesDemo.java` | `finally` cleanup vs `try-with-resources` (`AutoCloseable`) |
| `CustomExceptionDemo.java` | Custom checked exception, fail-fast validation, wrapping cause |
