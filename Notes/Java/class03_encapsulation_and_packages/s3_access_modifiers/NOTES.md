# Access Modifiers

## 1. The Rule: Smallest Visibility That Works
Start with `private` and widen access only when needed. Public members form your API contract; `private` and package-private details can be changed freely without breaking callers.

---

## 2. Visibility Table
| Modifier | Same class | Same package | Subclass (other pkg) | Everywhere |
|---|:-:|:-:|:-:|:-:|
| `private` | yes | no | no | no |
| *(none)* package-private | yes | yes | no | no |
| `protected` | yes | yes | **yes** | no |
| `public` | yes | yes | yes | yes |

*(We cover `protected` in detail in Class 04 alongside inheritance.)*

---

## 3. Key Rules
1. **Top-level classes** can only be `public` or package-private (not `private` or `protected`).
2. **One `public` class per file**, matching the filename.
3. **`private` is per class, not per object:** inside `Person`, `other.secret` is allowed for another `Person` instance.
4. **No modifier = package-private:** accessible only inside the same package (not to subclasses in other packages).
5. **Constructors can be `private`:** prevents `new` from outside (used for utility classes like `Math` or factory methods).

---

## 4. Quick Guide
- **Fields:** almost always `private`.
- **Internal helpers in one package:** package-private (no keyword).
- **Public API methods:** `public`.
- **Hooks for subclasses:** `protected` (Class 04).

---

## Demos (`samepackage/`, `differentpackage/`)
`SamePackageDemo` and `DifferentPackageDemo` test which fields of `Person` are visible inside vs outside its package.
