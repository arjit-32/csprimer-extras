# `this` and `super`, and Object Construction

## `this` = the current object; `super` = the parent part of the current object
There is only **one** object in memory (parent fields + child fields). `super` is not a second object –
it is a way to say "use the parent's version".

### `this` uses
1. Disambiguate field vs parameter: `this.balance = balance;`
2. **Constructor chaining** `this(...)` – one "master" constructor, others delegate (no duplicated validation).
3. Pass yourself along: `registry.register(this)` – careful: do **not** do this inside a constructor
   (*this-escape*): the other code sees a half-built object.

### `super` uses
1. `super(args)` – choose which parent constructor runs.
2. `super.method()` – **extend** instead of replace parent behaviour (`super.describe() + " (savings)"`).
3. `super.field` – reach a parent field hidden by a same-named child field (avoid hiding altogether).

## Construction order (the thing to memorise)
`new Child()` does:
1. Allocate memory; all fields get default values (`0`, `null`, `false`).
2. Call the Child constructor, whose **first action** is the parent constructor (explicit `super(..)` or the
   compiler-inserted `super()`), recursively up to `Object`.
3. After `super(...)` returns: run the class's field initialisers and instance-initialiser blocks, in textual order.
4. Run the rest of the constructor body.

```
Object() → Parent fields/ctor body → Child fields/ctor body
```
Consequences
- If the parent has **no no-arg constructor**, every child constructor must call `super(args)` explicitly,
  otherwise: `error: constructor Parent in class Parent cannot be applied to given types`.
- `this(...)` and `super(...)` must each be the first statement, so you can't use both in one constructor
  (the `this(...)` target eventually calls `super`).

## The classic trap: overridable method called from a parent constructor
Step 2 runs *before* the child's field initialisers (step 3), so the overridden method runs on a child that
isn't initialised yet:

```java
class Report  { Report() { print(); }  void print() { System.out.println("report"); } }
class Invoice extends Report {
    private String customer = "ACME";
    @Override void print() { System.out.println("invoice for " + customer); }
}
new Invoice();   // prints: invoice for null     (not ACME!)
```
Rule: constructors should only call `private`/`final`/`static` methods.

## Field hiding vs method overriding
Methods are looked up on the **object's real type**; fields on the **reference's declared type**.
```java
Parent p = new Child();
p.name;      // Parent's field (hiding)       p.hello();  // Child's method (overriding)
```
So never redeclare a parent field in a child.

## Pitfalls
- Forgetting `this.` in a setter → assigns the parameter to itself, field stays default.
- Implicit `super()` is only inserted if you didn't write `this(...)`/`super(...)`.
- Using `super.x` in a static context doesn't compile (no object).

Run: `ThisSuperDemo.java`
