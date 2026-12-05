# Encapsulation

## 1. What Encapsulation Really Is
Encapsulation means **hiding internal data (`private`) and exposing safe methods** that protect the object's rules (invariants — e.g., `balance >= 0`).
- **Fake encapsulation:** Making a field `private` and adding a blind `setBalance(x)` that accepts anything. That is no safer than a `public` field.
- **Real encapsulation:** Hiding `balance` and exposing `deposit(amount)` and `withdraw(amount)` that enforce validation rules.

| Design | Example | Problem / Benefit |
|---|---|---|
| `public double balance` | `acc.balance = -500;` | Anyone can corrupt state |
| `private` + blind setter | `acc.setBalance(-500);` | Same bug, just more typing |
| `private` + behavior methods | `acc.withdraw(500);` | Invalid state is impossible |

---

## 2. Fail Loudly on Bad Input
Never silently ignore bad input (`if (amount > 0)` with no `else`) — callers won't know an operation failed.
- Throw `IllegalArgumentException` when an argument is invalid (`amount <= 0`).
- Throw `IllegalStateException` when the object's state prevents the action (withdrawing more than `balance`).
- **Validate in the constructor too** so an invalid object can never be created.

---

## 3. Immutability (Strongest Protection)
An **immutable** object cannot change after creation (`String`, `LocalDate`, `BigDecimal`, `ImmutableMoneyDemo`):
- Make fields `private final`, provide no setters, and return a **new object** for updates.
- Benefits: safe to share anywhere and naturally thread-safe.

---

## 4. Watch Out for Mutable Fields (Defensive Copies)
`private final List<String> holdings` only stops reassigning the reference — callers can still mutate the list if you expose it directly!

```java
// Leaky:
public List<String> getHoldings() { return holdings; }   // caller can call .clear()!

// Safe:
this.holdings = new ArrayList<>(inputHoldings);          // copy on the way IN
public List<String> getHoldings() {
    return List.copyOf(holdings);                        // unmodifiable copy on the way OUT
}
```

---

## Demos in This Folder
- `BadVsFakeEncapsulationDemo.java` — public field vs blind setter vs proper methods
- `BankAccount.java` / `BankAccountDemo.java` — real encapsulation with validation
- `LeakyAccountDemo.java` — defensive copying for mutable lists
- `ImmutableMoneyDemo.java` — immutable class design
