# Methods and Constructors

## Why methods exist
To name a piece of logic, reuse it, test it, and hide *how* it works behind *what* it does.
A good method does one thing, has a name that is a verb (`calculateAverage`), and few parameters.

## Pass-by-value, one more time
Arguments are **copied** into parameters (s2). Primitives: the value. References: the handle.
```java
static void applyBonus(int xp)          { xp += 10; }          // caller's int unchanged
static void applyBonus(Learner l)       { l.xp += 10; }        // caller's object changed
static void applyBonus(Learner l)       { l = new Learner(); } // caller unchanged
```

## Overloading (intro)
Same name, **different parameter lists** → the compiler picks by the argument types.
Return type alone doesn't distinguish overloads. Details and pitfalls in class 4.
```java
static double area(double r)            { ... }   // circle
static double area(double w, double h)  { ... }   // rectangle
```

## static vs instance — decide by "does it need an object's data?"
```java
class Learner {
    int xp;                                    // belongs to a specific learner
    static int total;                          // belongs to the class

    void addXp(int n)     { xp += n; }         // needs `this` → instance method
    static boolean isValidAge(int age) {       // needs no object → static
        return age >= 18 && age <= 100;
    }
}
```
- A static method has **no `this`**; it cannot touch instance fields directly. `main` is static, which
  is why helper methods called from it are static too until you create an object.
- Use `static` for stateless utilities (`Math.max`), factories, and constants — not as a way to dodge
  creating objects.

## Constructors — how an object comes to life
`new Learner("Asha", 120)` does, in order:
1. Allocate zeroed memory on the heap (all fields get defaults: `0`/`null`/`false`).
2. Run field initializers and instance-initializer blocks.
3. Run the constructor body.
4. Return the **handle** to the new object.

A constructor has the class's name and no return type (add `void` and it silently becomes an ordinary method).

### The default constructor disappears
If you write **no** constructor, the compiler adds a public no-arg one. The moment you write **any**
constructor, that free one is gone:
```java
class Learner { Learner(String name) { ... } }
new Learner();            // compile error — no no-arg constructor anymore
```
### Constructor chaining and invariants
```java
Learner()                { this("Unknown", 0); }            // reuse, one place does the real work
Learner(String n, int x) { if (x < 0) throw new IllegalArgumentException("xp < 0"); ... }
```
A constructor's real job: **leave the object in a valid state**. Validate here, not afterward.

### Copy constructor
Java has no automatic copy. `Learner b = a;` copies the *handle* (same object). To get an independent
object you write `new Learner(a)`. For fields that are themselves objects you must decide: share
them (shallow) or copy them too (deep) — see s11.

## Pitfalls
- Forgetting `static` on a helper called from `main`: *non-static method cannot be referenced from a static context*.
- `return` missing on some path in a non-void method: compile error.
- Varargs `int... nums` is an array in disguise.
