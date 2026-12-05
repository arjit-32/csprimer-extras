# Sealed Classes & Interfaces (Java 17 LTS+)

## 1. The Problem with Unrestricted Inheritance
Historically in Java, class inheritance was either:
1. **Completely Open**: Anyone can extend a public class or implement an interface anywhere in any package.
2. **Completely Closed**: Marking a class `final` forbids any extension whatsoever.

There was no middle ground to declare:
> *"I want this class to be extendable, but ONLY by a strictly controlled set of known subclasses."*

Without sealed classes, domain models leaked: users could accidentally create unsupported subclasses, forcing developers to litter their code with defensive `else` branches and `IllegalArgumentException` throws.

---

## 2. The Solution: `sealed` and `permits`
A **sealed class or interface** restricts which other classes or interfaces may extend or implement it:

```java
public sealed interface Shape permits Circle, Rectangle, Triangle {}
```

### Constraints on Permitted Subclasses:
Every permitted subclass must explicitly declare one of three modifiers:
1. **`final`**: Cannot be extended any further.
2. **`sealed`**: Further sealed, permitting only its own subset of subclasses.
3. **`non-sealed`**: Open for unrestricted inheritance by anyone.

```java
// Option 1: Closed
public final class Circle implements Shape {}

// Option 2: Further sealed
public sealed class Rectangle implements Shape permits Square {}
public final class Square extends Rectangle {}

// Option 3: Opened back up
public non-sealed class Triangle implements Shape {}
```

## 3. Why Sealed Classes Matter
1. **Domain Modeling**: Perfect for modeling closed business domains (e.g. `PaymentResult = Success | Pending | Failure`).
2. **Closed Set of Variants**: Combined with `record`s, sealed types cleanly represent a fixed set of data shapes.
3. **Exhaustive Pattern Matching**: The compiler knows every possible implementation (covered with `switch` in Class 12).
