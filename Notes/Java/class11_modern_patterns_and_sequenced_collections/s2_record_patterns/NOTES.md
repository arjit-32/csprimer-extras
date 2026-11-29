# Record Patterns & Deconstruction (Java 21 LTS)

## 1. First Principles & Motivation

In modern software development, data is predominantly modeled as immutable composites (DTOs, events, API payloads, domain events).
Java 16 introduced **Records** as concise, transparent carriers for immutable data:
```java
record Point(int x, int y) {}
```
Before Java 21, extracting data from a record still required procedural accessor calls:
```java
// Prior to Record Patterns:
if (obj instanceof Point p) {
    int x = p.x();  // manual extraction
    int y = p.y();  // manual extraction
    System.out.println("X=" + x + ", Y=" + y);
}
```

### The Java 21 Solution: Record Patterns (JEP 440)
Record patterns dismantle a record into its constituent components at the moment of matching:
```java
// Java 21 Record Pattern:
if (obj instanceof Point(int x, int y)) {
    // x and y are directly in scope!
    System.out.println("X=" + x + ", Y=" + y);
}
```

This pairs data **construction** with data **deconstruction**:
- Construction: `new Point(10, 20)`
- Deconstruction: `case Point(int x, int y)`

---

## 2. Core Features & Capabilities

### A. Nested Record Patterns (Deep Deconstruction)
Real-world systems compose records inside other records. Record patterns allow matching nested structures in a single concise expression:
```java
record Coordinates(double latitude, double longitude) {}
record Location(String name, Coordinates coords) {}
record Vehicle(String vin, Location location) {}

// Extract latitude directly without null checks or intermediate variables:
if (obj instanceof Vehicle(String vin, Location(String locName, Coordinates(double lat, double lon)))) {
    System.out.printf("Vehicle %s is at %s (Lat: %.4f, Lon: %.4f)%n", vin, locName, lat, lon);
}
```

### B. Type Inference with `var`
If component types are obvious, use `var` for brevity while retaining full compile-time type safety:
```java
if (obj instanceof Point(var x, var y)) {
    System.out.println(x + ", " + y);
}
```

### C. Synergy with `switch` and Guards
Record patterns can be combined with `switch` expressions and `when` clauses to implement complex domain state machines with zero boilerplate:
```java
String inspectTransaction(Transaction tx) {
    return switch (tx) {
        case Payment(var id, var amount, Currency.USD) when amount > 10_000 -> 
            "High-value USD transaction flagged for review: " + id;
        case Payment(var id, var amount, var curr) -> 
            "Standard " + curr + " payment: " + amount;
        case Refund(var id, var originalId, var reason) -> 
            "Refund " + id + " for " + originalId + " (" + reason + ")";
    };
}
```

---

## 3. Memory & Runtime Mechanics

1. **How the JVM Executes Deconstruction**:
   - The JVM performs a type check on the target object (`checkcast` / `instanceof`).
   - If the type matches, the record's **accessor methods** (`x()`, `y()`) are invoked to populate the component variables.
   - In HotSpot, accessor calls on records are trivially inlined by the JIT compiler (C2), resulting in near-zero runtime overhead compared to manual field reads.
2. **Null Semantics**:
   - If the outer record is `null`, `obj instanceof Point(var x, var y)` simply returns `false` without throwing `NullPointerException`.
   - However, if the outer record is non-null, but a nested component is `null`, matching `Location(var name, Coordinates coords)` succeeds with `coords == null`. But attempting to match the deeper nested pattern `Location(var name, Coordinates(var lat, var lon))` evaluates to `false` because the nested `Coordinates` is null!

---

## 4. Common Pitfalls

| Pitfall | Cause | Fix |
| :--- | :--- | :--- |
| **Component Count Mismatch** | `record Rect(Point p1, Point p2)` matched as `Rect(p1)`. | Record patterns must match the **exact arity** (number of components) defined by the record declaration. |
| **Component Order Confusion** | Swapping variable names when components have identical types (`record Range(int min, int max)`). | Pay attention to the canonical constructor argument order. |
| **Accessor Side Effects** | Implementing custom record accessors that mutate external state or throw exceptions. | Keep records pure: records should be immutable, transparent data carriers. |

---

## 5. Teaching Talking Points & Classroom Discussion

- **Ask Students**: *"How does Record Deconstruction compare to Destructuring in JavaScript/TypeScript (`const { x, y } = point`) or Python (`x, y = point`)?"*
  - *Key Distinction*: In JS/Python, destructuring happens unconditionally at runtime and can throw `TypeError` if undefined. In Java, Record Patterns are **type-safe patterns tested as part of conditional matching** (`instanceof` or `switch`).
- **Architectural Value**: Records + Sealed Interfaces + Pattern Matching provide Java with the full power of **Algebraic Data Types (ADTs)** found in languages like Haskell, Scala, and Rust.
