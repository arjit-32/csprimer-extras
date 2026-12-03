# Exception Handling

## What problem does it solve?
Without exceptions every call returns an error code you must remember to check (C style), and the error
information is lost as it passes up layers. Exceptions give you: **(1)** a way to separate the happy path
from error handling, **(2)** automatic propagation up the call stack until someone who can deal with it,
**(3)** a stack trace that records *where* it went wrong.

## Hierarchy
```
Throwable
├── Error                      JVM/system problems — don't catch: OutOfMemoryError, StackOverflowError, VerifyError
└── Exception
    ├── (checked)              IOException, SQLException, your InsufficientBalanceException ...
    └── RuntimeException       (unchecked) NullPointerException, IllegalArgumentException,
                               IllegalStateException, IndexOutOfBounds, ArithmeticException, ClassCastException
```
**Checked** = the compiler forces you to `catch` it or declare `throws`. **Unchecked** (`RuntimeException`
and `Error`) = no compiler enforcement.

## Checked vs unchecked — the design reasoning (not just "compile-time vs runtime")
Both are thrown at runtime. The difference is *who is expected to fix it*:
- **Checked**: a *recoverable, expected* failure outside the caller's control — file missing, network down,
  payment declined. The API says "this can fail; you must decide what to do" (retry, fall back, tell the user).
- **Unchecked**: a *programming error* (bug) — null where non-null was required, index out of range, illegal
  argument. The right response is to **fix the code**, not to catch and carry on.

Rule of thumb: *"Could a correct caller reasonably recover?"* Yes → checked. No → unchecked.
Modern practice (Spring, most libraries) leans towards unchecked domain exceptions because checked
exceptions leak through every layer and don't work well with lambdas/streams — but know both sides; it's a
frequent interview debate.

## try / catch / finally
```java
try {
    account.withdraw(500);
} catch (InsufficientBalanceException e) {      // most specific first
    notifyUser(e.getShortfall());
} catch (IllegalArgumentException | IllegalStateException e) {   // multi-catch: unrelated types only
    log.warn("bad request", e);
} finally {
    audit.record();                              // runs on success, on exception, on return
}
```
- **Order matters**: first matching `catch` wins; a *subclass after its superclass* is a compile error
  (unreachable).
- Catch the **narrowest** type you can actually handle. `catch (Exception e)` at a low level hides bugs;
  never `catch (Throwable)`/`Error` (you'd swallow `OutOfMemoryError`). Only a top-level boundary
  (request handler, thread's `run`) should catch broadly — and it must log.
- **`finally` semantics**: always runs *except* when the JVM dies (`System.exit()`, crash, infinite loop,
  daemon thread killed). Traps:
  ```java
  static int bad() { try { return 1; } finally { return 2; } }   // returns 2 — and swallows any exception!
  ```
  Never `return`/`throw` from `finally`; it overrides the real outcome. Use `finally` only for cleanup — and
  for resources prefer try-with-resources:

## try-with-resources (Java 7+)
Anything implementing `AutoCloseable` is closed automatically, in **reverse** order of declaration, even if
the body throws:
```java
try (var in = new FileReader(path); var out = new FileWriter(target)) {
    ...
}   // out.close() then in.close()
```
**Suppressed exceptions**: if the body throws *and* `close()` throws, the body's exception is the primary one
and the `close()` failure is attached via `e.getSuppressed()` — a hand-written `finally` would have *lost* the
original. Always prefer this over `try/finally { close() }`.

## throw vs throws
- `throw new X(...)` — *statement*: actually raises an exception object now.
- `throws X` — *method signature*: declares a checked exception that may escape.
- Overriding: an overriding method may throw **no new/broader checked exceptions** than the parent's
  (it may throw fewer, or any unchecked). Otherwise callers programmed against the parent type would break.

## Custom exceptions
Create one when callers need to *distinguish* the failure and may act on it. Carry useful data.
```java
public class InsufficientBalanceException extends Exception {     // checked: caller can top up / reject
    private final double shortfall;
    public InsufficientBalanceException(String accountId, double shortfall) {
        super("Account " + accountId + " is short by " + shortfall);
        this.shortfall = shortfall;
    }
    public double getShortfall() { return shortfall; }
}
```
Name them for the problem, end in `Exception`, extend `RuntimeException` instead if it is a bug/ API-misuse.

## Chaining — keep the root cause
When you translate a low-level failure into a higher-level one, **pass the original as the cause**:
```java
try { repository.save(order); }
catch (SQLException e) { throw new OrderProcessingException("Could not save order " + id, e); }
```
Forgetting `e` produces logs with no clue what really failed. Log **or** rethrow — not both (duplicate
noise). Never leave a `catch` block empty — at minimum log it, with the exception object, not just
`e.getMessage()`.

## Reading a stack trace
```
Exception in thread "main" OrderProcessingException: Could not save order 42     ← what, top-level
    at OrderService.place(OrderService.java:31)                                    ← where: top = where thrown
    at Main.main(Main.java:9)                                                      ← callers below
Caused by: java.sql.SQLException: Connection refused                               ← ROOT CAUSE: read this first
    at Repository.save(Repository.java:18)
    ... 1 more
```
Read the **last `Caused by`** first, then the first line of *your* package in that trace.

## Anti-patterns (interview favourites)
1. **Swallowing**: `catch (Exception e) { }` — bug disappears, system continues in a wrong state.
2. **Exceptions for control flow**: parsing with `try { Integer.parseInt } catch` in a hot loop, or ending
   a loop by catching `ArrayIndexOutOfBounds`. Exceptions are slow (stack-trace capture) and obscure intent.
   Validate first (`if (s.matches...)`, `Optional`).
3. **Catching `NullPointerException`** to handle null — check for null / fail fast instead.
4. **Fail fast**: validate arguments at the start and throw `IllegalArgumentException` /
   `NullPointerException` via `Objects.requireNonNull(x, "x")` — an error at the boundary is easier to debug
   than a mysterious one 10 calls later.
5. **Losing the stack trace**: `throw new RuntimeException(e.getMessage())` drops the cause — use `(msg, e)`.
6. Using generic `throws Exception` on everything — it forces callers to handle nothing specific.

## Demos in this folder
| File | Shows |
|---|---|
| `ExceptionHandlingDemo` | common unchecked exceptions, catch order, multi-catch, fail-fast |
| `CheckedExceptionDemo` | checked exceptions, `throws`, chaining/wrapping with cause |
| `FinallyAndResourcesDemo` | finally semantics, return-in-finally trap, try-with-resources + suppressed |
| `BankingExceptionDemo` | custom checked exception with data, domain flow |
