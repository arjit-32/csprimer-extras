# Polymorphism

## The one idea
> The **reference type** decides *what you may call* (checked by the compiler).
> The **object's actual type** decides *which implementation runs* (chosen by the JVM at runtime).

```java
PaymentMethod pm = new UpiPayment();   // reference: PaymentMethod, object: UpiPayment
pm.pay(500);                           // compiles because PaymentMethod has pay(); runs UpiPayment.pay
pm.scanQr();                           // ✘ compile error: not on PaymentMethod
```
Mental model: each class has a method table (*vtable*); every object points to its class. An instance
method call looks up the slot in the object's real class → **virtual dispatch**. This is why you can add
`CardPayment` tomorrow without touching the code that calls `pm.pay()`.

## Why it matters: no if-else chains
```java
// before: every new type edits this method
if (type.equals("UPI")) ... else if (type.equals("CARD")) ... else if (type.equals("WALLET")) ...
// after: open for extension, closed for modification
for (PaymentMethod m : methods) m.pay(amount);
```

## Compile-time polymorphism = overloading
Same name, different parameter lists. Resolved by the compiler **using the declared (static) types**.
Return type alone can't differ; `throws` and modifiers don't count.

Resolution order (first phase with a match wins; ambiguity → compile error):
1. exact / **widening** primitive (`int → long → float → double`)
2. **boxing** / unboxing (`int → Integer`)
3. **varargs** (`int...`)

Gotchas
- `show(Object)` vs `show(String)` with `null` → most specific (`String`). With `String` and `Integer` overloads → ambiguous.
- `show(1L)` with `show(Integer)`/`show(Long)`: exact boxing to `Long` (see `Sample.java`; `int` literal would **not** convert to `Long`).
- Overloads are chosen by the **static type**: `Object o = "hi"; print(o)` calls `print(Object)`, never `print(String)`.

## Runtime polymorphism = overriding. Rules
- Same name and parameter types; **always write `@Override`** (the compiler catches typos).
- Return type: same or **covariant** (a subtype).
- Visibility: same or **wider** (can't narrow `public` → `protected`).
- Checked exceptions: same, narrower, or none – never broader.
- `static` methods are **hidden**, not overridden (resolved by reference type).
- **Fields**, `private` and `final` methods are *not* polymorphic.

## Upcasting, downcasting
- Upcast (child → parent): implicit, always safe.
- Downcast (parent → child): explicit, checked at runtime → `ClassCastException` if wrong.
- Guard it with `instanceof`; since Java 16 you can bind in one step:
```java
if (pm instanceof CardPayment card && card.isCredit()) { card.applyCreditFee(); }
```
Needing many downcasts is a design smell: move the behaviour into the type (a virtual method).

## Pitfalls
- Calling an overloaded method and expecting runtime type to win (it doesn't).
- Hiding a field in the child and expecting it to be overridden.
- Overriding with a *different* parameter type (e.g. `equals(Employee)`) = an overload, not an override.

Run: `PolymorphismDemo.java`, `OverloadResolutionDemo.java`, `OverloadingDemo.java`, `Sample.java`
