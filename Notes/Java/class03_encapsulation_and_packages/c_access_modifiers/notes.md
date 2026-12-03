# Access Modifiers

## The principle: smallest visibility that works
Access modifiers decide **who can depend on a member**. Everything you make visible becomes a promise you must keep: callers will rely on it, so you can't rename, remove or change it freely. So start at `private` and widen only when there is a real need.

- `public` members/classes = your **API** (the contract).
- `private` / package-private = **implementation** (free to change tomorrow).

This is how encapsulation (`b_encapsulation`) is enforced by the compiler.

## Visibility table
| Modifier | Same class | Same package | Subclass in other package | Anywhere |
|---|:-:|:-:|:-:|:-:|
| `private` | yes | no | no | no |
| *(none)* package-private | yes | yes | no | no |
| `protected` | yes | yes | **yes** | no |
| `public` | yes | yes | yes | yes |

`protected` = package-private + subclass access across packages. Covered in class04 once inheritance is introduced; ignore that column for now.

## Rules that surprise people
1. **Top-level classes can only be `public` or package-private.** `private class X {}` at top level is a compile error — "private to what?" `private`/`protected`/`static` classes exist only as *nested* classes (class04).
2. **One `public` top-level class per file**, and the file name must match. Extra helpers in the same file are package-private (see `PersonFormatter` in `Person.java`).
3. **`private` is per class, not per object.** Inside `Person`, `other.secret` is legal for any other `Person`. This is why `equals()`/`compareTo()` can read the other object's private fields.
4. **Package-private is the default, not "protected-ish".** No keyword = same package only; a subclass elsewhere gets nothing.
5. **Access applies at compile time** to *names*. Reflection can bypass it (`setAccessible(true)`; modules restrict this since Java 9+). It is a design tool, not a security vault.
6. A `public` method is only usable if its class is visible too: public method in a package-private class is unreachable from other packages.
7. Constructors have modifiers too: `private` constructor => only the class itself can create instances (singletons, utility classes, factories — see `e_static_and_final`).

## Choosing quickly
| I want... | Use |
|---|---|
| internal state | `private` |
| helper used by several classes of one package (e.g. a service + its mapper) | package-private |
| the supported entry point of a library | `public` |
| subclasses to customise behaviour | `protected` (later) |

Keep **fields** `private` almost always; expose behaviour via methods.

## Demos (`samepackage/`, `differentpackage/`)
`Person` has a private `secret`, package-private `nickname`, public `name`. `SamePackageDemo` can read `name` and `nickname`; `DifferentPackageDemo` (other package) can read only `name`. Uncomment the marked lines to see each compile error.

```bash
# from Notes/Java/
javac -d out $(find class03_encapsulation_and_packages/c_access_modifiers -name '*.java')
java -cp out class03_encapsulation_and_packages.c_access_modifiers.samepackage.SamePackageDemo
java -cp out class03_encapsulation_and_packages.c_access_modifiers.differentpackage.DifferentPackageDemo
```
