# `java.util.Optional<T>`: Eradicating NullPointerExceptions

## 1. The "Billion-Dollar Mistake"
Sir Tony Hoare, inventor of null references, famously called it his billion-dollar mistake:
```java
// Fragile code with unpredictable runtime crashes:
User user = getUserById("123");
String city = user.getAddress().getCity().toUpperCase(); // Potential NullPointerException at 3 places!
```

---

## 2. What is `Optional<T>`?
Introduced in Java 8, `Optional<T>` is a single-element container object that **either contains a non-null value of type `T`, or is completely empty**.
- Forces API consumers to explicitly handle the absence of a value at compile-time.
- Turns silent runtime crashes into deliberate, self-documenting code.

---

## 3. Creating Optionals
```java
// 1. When value is guaranteed non-null (throws NPE immediately if null)
Optional<String> opt1 = Optional.of("Hello");

// 2. When value may or may not be null (Best practice for wrapping unknown data)
Optional<String> opt2 = Optional.ofNullable(maybeNullValue);

// 3. Explicitly empty
Optional<String> empty = Optional.empty();
```

---

## 4. Modern Functional Transformations

### The Anti-Pattern (Don't do this!):
```java
// ANTI-PATTERN: This is just verbose null-checking!
if (opt.isPresent()) {
    System.out.println(opt.get());
}
```

### The Idiomatic Functional Approach:
```java
// 1. Consume if present:
opt.ifPresent(System.out::println);

// 2. Consume if present or handle alternate:
opt.ifPresentOrElse(
    val -> System.out.println("Found: " + val),
    () -> System.out.println("Not found!")
);

// 3. Fallback default:
String name = opt.orElse("Guest User");

// 4. Lazy fallback calculation (Supplier):
String config = opt.orElseGet(() -> loadExpensiveDefaultConfig());

// 5. Throw custom domain exception if missing:
User user = opt.orElseThrow(() -> new UserNotFoundException("ID not found"));

// 6. Monadic chaining (map, filter):
String city = Optional.ofNullable(user)
    .map(User::getAddress)
    .map(Address::getCity)
    .filter(c -> !c.isBlank())
    .orElse("Unknown City");
```

---

## 5. Design Rules (Where to Use `Optional`?)
- **DO**: Use `Optional<T>` as the **return type** of methods that might return no result (e.g., `findById()`, `findFirst()`).
- **DO NOT**: Use `Optional<T>` as method parameters or class fields (creates unnecessary heap allocations and breaks serialization).
