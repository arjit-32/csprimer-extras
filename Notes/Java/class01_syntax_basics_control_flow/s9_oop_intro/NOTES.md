# Introduction to OOP — A Way to Keep Data and Its Rules Together

## The problem OOP solves
With only arrays and methods (see the exercise in s10) a learner is three parallel arrays:
`names[i]`, `ages[i]`, `xp[i]`. Delete or sort one and the others silently disagree; any method can put
`ages[3] = -4`. There's no single place that says what a *learner* is or what's valid.

A **class** bundles the data with the code that's allowed to work on it:
```java
class Learner {
    private String name;  private int xp;
    Learner(String name) { this.name = name; }
    void addXp(int n)    { if (n > 0) xp += n; }    // the rule lives with the data
    boolean isTop()      { return xp >= 100; }
}
```
- **Class** = blueprint (a type). **Object** = one instance with its own field values, on the heap.
- Methods are stored once per class; each object stores only its own *state*.
- Variables hold **references** to objects (s2): `Learner b = a;` makes two names for one object.

## Four pillars — what each buys you
| Pillar | Idea | Question it answers | Class |
|---|---|---|---|
| Encapsulation | Hide state, expose behaviour that protects it | "How do I stop bad states?" | 3 |
| Inheritance | Build a specialised type from a general one | "How do I reuse and specialise?" | 4 |
| Polymorphism | Call one method, object decides what runs | "How do I add a new type without editing callers?" | 4 |
| Abstraction | Depend on *what* something does, not *how* | "How do I swap implementations?" | 5 |

Common misconception: **encapsulation is not "private fields + getters and setters".** A `setXp(int)`
that accepts anything is just a public field with extra typing. Encapsulation is *protecting
invariants*: `addXp` that rejects negatives, an `Account` with `withdraw()` but no `setBalance()`.
Expose behaviour, not raw state.

## Designing a class: first questions
1. What does it **know** (fields)? 2. What can it **do** (methods)? 3. What must always be true (invariants), and
which constructor/method enforces it?

"Is-a" (a `Dog` is an `Animal`) suggests inheritance; "has-a" (a `Learner` has a `Course`) suggests a field —
and the second is more common than beginners expect (class 5).

## Objects in one picture
```
Learner a = new Learner("Asha");   a ──▶ [name="Asha", xp=0]
Learner b = new Learner("Ravi");   b ──▶ [name="Ravi", xp=0]
Learner c = a;                     c ──┘   (same object as a)
```
`a.addXp(50)` is visible through `c`; `b` is unaffected.
