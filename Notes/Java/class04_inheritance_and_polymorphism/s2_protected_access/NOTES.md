# `protected`

## Why it exists
A subclass in **another package** can't touch `private` or package-private members of its parent.
`protected` opens exactly one extra door: **subclasses, even across packages** (plus same package).

| Modifier | Same class | Same pkg | Subclass, other pkg | Anyone |
|---|---|---|---|---|
| private | ✔ | | | |
| (default) | ✔ | ✔ | | |
| protected | ✔ | ✔ | ✔ | |
| public | ✔ | ✔ | ✔ | ✔ |

## The subtle rule (interview favourite)
Across packages, a subclass may use a protected member **only through a reference of its own type
(or a subtype)** – not through a plain parent-typed reference.

```java
package child;
class Dog extends Animal {
    void test(Animal other, Dog otherDog) {
        System.out.println(name);          // ✔ this.name (inherited)
        System.out.println(otherDog.name); // ✔ reference of type Dog
        // System.out.println(other.name); // ✘ compile error: reference is Animal
        // new Animal().displayInfo();     // ✘ same reason
    }
}
```
Why? Otherwise `Dog` could peek into a `Cat`'s protected state just because both extend `Animal`.
The same applies to `AAAA` in `child/` – a plain class with an `Animal` reference gets nothing
(it is not a subclass at all).

## Design advice: protected *fields* weaken encapsulation
A protected field is effectively public to every present and future subclass: you can never
rename it, validate it, or change its representation without breaking them, and any subclass can put
the object into an invalid state.
- Prefer `private` field + `protected` **methods** (`protected void log()`, `protected double getRate()`)
  for the extension points you really mean to offer.
- Use `protected` for *hooks* in template-method designs, not for sharing raw state.
- Also: protected members are visible to the **whole package** – it's weaker than it looks.

## Demos
- `parent/Animal.java` – private / protected / public members
- `parent/SamePackageTest.java` – protected is reachable in the same package without inheritance
- `child/Dog.java` – subclass in another package; shows allowed and rejected accesses
- `child/AAAA.java` – non-subclass in the child package: protected is *not* accessible

Compile from the `Java/` directory so packages resolve, e.g.
`javac -d $TMPDIR class04_inheritance_and_polymorphism/s2_protected_access/*/*.java`
then `java -cp $TMPDIR class04_inheritance_and_polymorphism.s2_protected_access.child.Dog`
