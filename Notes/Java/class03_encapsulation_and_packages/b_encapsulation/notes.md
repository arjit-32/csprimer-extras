# Encapsulation

## What it really is
Encapsulation is **protecting an object's invariants by hiding its representation** and exposing behaviour instead. "private fields + getters/setters" is only the *mechanism*; if the setter lets callers do anything, nothing is encapsulated.

- **Invariant**: a rule that must always be true for the object (`balance >= 0`, name not blank, `end >= start`).
- **Representation**: how the data is stored (a `double`, a `List`, a `Map`). Hidden, so you can change it later (e.g. `double` -> `BigDecimal`) without breaking any caller.
- Benefit: there is **one place** to look when an invariant breaks — inside the class — not every caller in the code base.

## Three designs (`BadVsFakeEncapsulationDemo`)
| Design | What callers can do | Verdict |
|---|---|---|
| `public double balance` | set it to -1,000,000 | no protection |
| `private` + `getBalance()` + `setBalance()` | still set it to -1,000,000; each caller reimplements "withdraw" | **fake** encapsulation — a public field with extra typing |
| `deposit()` / `withdraw()` only (`BankAccount`) | only valid transitions | real |

Rule of thumb: **tell, don't ask.** Callers say *what* they want (`withdraw(50)`); the object decides *how* and whether it is allowed. Don't add a setter just because the field exists. Ask "who should be allowed to change this, and under what rules?" Often the answer is "nobody — it's set once in the constructor".

## Validate by failing loudly
Silently ignoring bad input (`if (amount > 0) {...}` and nothing else) hides bugs — the caller believes the deposit worked. Prefer:
- `IllegalArgumentException` — the argument itself is bad (`amount <= 0`, blank name)
- `IllegalStateException` — valid argument, wrong state right now (`withdraw` more than the balance)

Validate in the **constructor too**, so an object can never exist in an invalid state. (`BankAccountDemo` shows each rejection.)

## Immutability = the strongest form
`final` fields, no setters, "changes" return a new object (`ImmutableMoneyDemo`, `String`, `LocalDate`, `BigDecimal`). Immutable objects can be shared freely, are thread-safe, and can't be corrupted after construction. Default to immutable; add mutability only when you must. Java 16+ `record` generates this boilerplate (class05 onwards).

## The leak: private is not enough for mutable fields
`private final List<String> items` only means the *reference* can't change — the list's contents can. If a getter returns it (or the constructor stores the caller's list), the outside world shares your internals:

```java
leaky.getHoldings().clear();        // caller wipes your private state
```
Memory picture: two references (yours and the caller's) point to **one** heap object. Fixes (`LeakyAccountDemo`):
- **Copy in**: `this.holdings = new ArrayList<>(holdings)` — don't keep the caller's object.
- **Copy/view out**: `Collections.unmodifiableList(holdings)` (live read-only view) or `List.copyOf(holdings)` (snapshot). Arrays: `arr.clone()`.
- Or store immutable types (`String`, `LocalDate`, `List.of(...)`) and there's nothing to copy.

Same trap for old `java.util.Date` fields — prefer `java.time` (immutable).

## Interview gotchas
- "Is a class with getters and setters for every field encapsulated?" No — see fake encapsulation above.
- "`final` field of type `List` — is the object immutable?" No. Only the reference is fixed.
- Encapsulation vs abstraction: encapsulation *hides data/representation* (how it's stored); abstraction *hides complexity* behind a simple interface (what it does). Related, not identical.
- Getters returning primitives or immutable types (`int`, `String`) are safe; returning mutable objects is where leaks happen.

## Files
- `BankAccount.java` — the reference design (invariants, no `setBalance`, history view)
- `BankAccountDemo.java` — valid and rejected operations
- `BadVsFakeEncapsulationDemo.java` — public field vs getter/setter vs behaviour
- `LeakyAccountDemo.java` — defensive copies, failing-then-fixed
- `ImmutableMoneyDemo.java` — immutability

```bash
# from Notes/Java/
javac -d out class03_encapsulation_and_packages/b_encapsulation/*.java
java -cp out class03_encapsulation_and_packages.b_encapsulation.BankAccountDemo
```
