# Record Patterns & Deconstruction (Java 21)

## 1. What Are Record Patterns?
With `record Point(int x, int y) {}`, earlier Java required matching the type and then calling `p.x()` and `p.y()` manually. **Record patterns** unpack a record's fields directly in `instanceof` or `switch`:

```java
// Before:
if (obj instanceof Point p) {
    System.out.println(p.x() + ", " + p.y());
}

// Java 21 Record Pattern:
if (obj instanceof Point(int x, int y)) {
    System.out.println(x + ", " + y);   // x and y are directly in scope
}
```
You can also use `var` to infer component types: `Point(var x, var y)`.

---

## 2. Nested Record Patterns
Records inside records can be unpacked in one step:
```java
record Coordinates(double lat, double lon) {}
record Location(String name, Coordinates coords) {}
record Vehicle(String vin, Location location) {}

if (obj instanceof Vehicle(var vin, Location(var locName, Coordinates(var lat, var lon)))) {
    System.out.printf("%s at %s (%.4f, %.4f)%n", vin, locName, lat, lon);
}
```

---

## 3. Using Record Patterns in `switch`
Combined with `sealed` interfaces and `when` guards, `switch` becomes very expressive:
```java
String inspect(Transaction tx) {
    return switch (tx) {
        case Payment(var id, var amt, Currency.USD) when amt > 10_000 ->
            "High-value USD payment: " + id;
        case Payment(var id, var amt, var curr) ->
            "Payment " + id + ": " + amt + " " + curr;
        case Refund(var id, var origId, var reason) ->
            "Refund " + id + " (" + reason + ")";
    };
}
```

---

## 4. Null Behavior & Pitfalls
- **Outer `null`:** `null instanceof Point(var x, var y)` safely evaluates to `false` (no NPE).
- **Nested `null`:** If `location.coords()` is `null`, a nested pattern `Location(var name, Coordinates(var lat, var lon))` simply fails to match (`false`).
- **Exact field count:** A record pattern must list **all** components of the record in the exact declaration order.
