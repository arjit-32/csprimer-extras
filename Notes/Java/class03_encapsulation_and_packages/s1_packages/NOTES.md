# Packages

## 1. What a Package Is
A package is a **folder + namespace** for organizing classes:
1. **Prevents name clashes:** `school.math.Teacher` and `school.science.Teacher` can coexist with the same class name.
2. **Organizes code:** Related classes live together (`java.util`, `java.io`, `java.time`).
3. **Controls package visibility:** Classes in the same package can share package-private helpers (`s3_access_modifiers`).

---

## 2. Package = Folder Path
The `package` statement (always line 1) must match the directory path from the source root (`Notes/Java/`):

```
Notes/Java/
  class03_encapsulation_and_packages/
    s1_packages/
      PackageDemo.java        -> package class03_encapsulation_and_packages.s1_packages;
      school/
        math/Teacher.java     -> package class03_encapsulation_and_packages.s1_packages.school.math;
```

- **Naming rule:** All lowercase. Real projects use reverse-domain names so packages are globally unique (e.g., `com.company.billing.invoice`).
- **Not hierarchical:** `school` and `school.math` are treated as separate packages. `import school.*;` does **not** import `school.math.*`.

---

## 3. Importing Classes
```java
import school.math.Teacher;            // import one class (preferred)
import school.math.*;                  // import all classes in that package (not sub-packages)
school.science.Teacher t;              // fully qualified name: resolves same-name clashes
```
- `java.lang` (`String`, `System`, `Math`, `Integer`) is imported automatically.
- Classes in the **same package** don't need an `import`.
- Two imports with the same simple name cause a compile error — import one, use the full name for the other.
- `import` is just a compile-time shorthand; it does **not** copy code or load classes early.

---

## 4. Running Packaged Code (`PackageDemo.java`)
From `Notes/Java/` (the source root):
```bash
javac -d out class03_encapsulation_and_packages/s1_packages/PackageDemo.java class03_encapsulation_and_packages/s1_packages/school/*/*.java
java -cp out class03_encapsulation_and_packages.s1_packages.PackageDemo
```
- `-d out` puts compiled `.class` files in `out/` mirroring the package folders.
- Always run using the **fully qualified class name** (dots, no `.class`).
