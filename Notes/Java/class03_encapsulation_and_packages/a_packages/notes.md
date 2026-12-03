# Packages

## The idea
A package is a **namespace** for types. It does three jobs:
1. **Avoids name clashes** — `school.math.Teacher` and `school.science.Teacher` coexist. A class's real identity is its *fully qualified name* (FQN) = `package + "." + SimpleName`. Two classes with the same simple name in different packages are unrelated types.
2. **Draws an access boundary** — package-private (no modifier) members are visible only inside the package (see `c_access_modifiers`).
3. **Organises code** — related classes live together (`java.util`, `java.io`, `java.time`).

## Package = folder (and why)
The package name must mirror the directory path, relative to the **source root**:

```
Notes/Java/                                   <- source root (where you run javac)
  class03_encapsulation_and_packages/
    a_packages/
      PackageDemo.java      package class03_encapsulation_and_packages.a_packages;
      school/
        math/Teacher.java   package class03_encapsulation_and_packages.a_packages.school.math;
        science/Teacher.java
        english/Teacher.java
```
The `package` line must be the first statement in the file. Packages are **not hierarchical in access**: `school` and `school.math` are unrelated to the compiler; importing `school.*` does not give you `school.math.*`.

### Naming convention
Lowercase, and reverse-domain for real projects so names are globally unique: `com.informa.billing.invoice`. The reverse domain is what stops two libraries' `Utils` from colliding. (This course uses folder-style names purely for learning.)

## Using a class from another package
```java
import school.math.Teacher;              // 1. import: lets you write the simple name
school.science.Teacher t;                // 2. FQN: no import needed, resolves any clash
import school.math.*;                    // 3. wildcard: all types in that ONE package (no sub-packages)
```
- **`import` is not `#include`.** It copies nothing and loads nothing; it is a compile-time alias. The JVM loads a class lazily the first time it is used.
- `java.lang` (`String`, `System`, `Math`, `Integer`...) is imported automatically. `java.util.List` is not.
- Two imports with the same simple name = compile error. Import one, use the FQN for the other.
- A class in the *same* package never needs an import.
- `import static java.lang.Math.*;` lets you write `sqrt(x)`. Use sparingly — it hides where a name comes from. Good for constants and test assertions, bad everywhere else.
- Classes with no `package` line go in the unnamed "default" package: fine for scratch files, but they **cannot be imported** by classes in named packages. Never use it in real code.

## Classpath in one paragraph
The JVM finds `a.b.C` by looking for `a/b/C.class` under each entry of the **classpath** (`-cp`/`--class-path`, default `.`). Entries are directories or `.jar` files. Wrong classpath => `ClassNotFoundException` / `NoClassDefFoundError`; wrong package/folder mismatch => "class X is public, should be declared in a file named..." or "wrong name" errors.

## Run it
From `Notes/Java/` (the source root, i.e. the parent of `class03_encapsulation_and_packages`):
```bash
javac -d out $(find class03_encapsulation_and_packages/a_packages -name '*.java')
java -cp out class03_encapsulation_and_packages.a_packages.PackageDemo
```
`-d out` writes `.class` files into a mirrored folder tree under `out/`, keeping source and bytecode apart. Note you run by **class name (FQN)**, not by file path.

Expected output:
```
Mr. Sharma is teaching Mathematics.
Ms. Gupta is teaching Science.
Mrs. Rao is teaching English.
class03_encapsulation_and_packages.a_packages.school.math.Teacher
false
[Teacher]
```

## Gotchas
- Moving a file without changing its `package` line (or vice versa) breaks compilation/running.
- Packages are not security: anyone can declare `package your.pkg;` in their own jar to reach your package-private members (unless sealed or in a module). Modules (JPMS) are the stronger boundary.
