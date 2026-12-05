# Class Loading & Initialization

Classes are **not** all loaded when your program starts. The JVM loads a class **lazily — on first use** (e.g., `new Order()`, calling a static method, or reading a static field).

## 1. The 3 Phases of Bringing a Class to Life
1. **Loading:** Finds the `.class` bytes on disk/JAR and creates a `Class` object in memory.
2. **Linking:**
   - *Verify:* Ensures the bytecode isn't corrupted or unsafe (invalid code throws `VerifyError`).
   - *Prepare:* Allocates `static` fields and sets them to **default values** (`0`, `false`, `null`) — not your assigned values yet.
   - *Resolve:* Connects references to other classes/methods.
3. **Initialization:** Runs `static` field assignments and `static { ... }` blocks **once per class**, in top-to-bottom order.

---

## 2. Class Loaders & Parent Delegation
The JVM uses three built-in loaders in a hierarchy:

```
Bootstrap Loader    (core Java classes: String, Object, List...)
       ▲
Platform Loader     (extra JDK modules: java.sql, java.net.http...)
       ▲
Application Loader  (YOUR classes + libraries on the classpath)
```

**Parent Delegation Rule:** When asked to load a class, a loader **always asks its parent first**. It only loads the class itself if the parent doesn't have it.
- **Why?** Security and consistency. You cannot accidentally or maliciously replace `java.lang.String` with your own class on the classpath — the Bootstrap loader always wins.

---

## 3. Common Class-Loading Errors
| Error / Exception | What it means | Typical cause |
|---|---|---|
| `ClassNotFoundException` | *Checked exception.* Your code explicitly asked to load a class by name (e.g., `Class.forName("...")`) and it wasn't found. | Typo in class name, or missing driver JAR |
| `NoClassDefFoundError` | *Error.* The class existed when you compiled, but is missing (or failed its `static` init) at runtime. | Dependency JAR missing at runtime, or a `static` block threw earlier |

---

## 4. Initialization Order (Common Interview Question)
When `new Child()` runs for the **first time**:

1. **Parent `static`** fields & `static { }` blocks (runs once)
2. **Child `static`** fields & `static { }` blocks (runs once)
3. **Parent instance** fields & `{ }` blocks → **Parent constructor**
4. **Child instance** fields & `{ }` blocks → **Child constructor**

On the second `new Child()`, steps 1 and 2 are skipped — only steps 3 and 4 run.

```java
class Parent {
    static { System.out.println("1. Parent static"); }
    Parent() { System.out.println("3. Parent constructor"); }
}

class Child extends Parent {
    static { System.out.println("2. Child static"); }
    Child() { System.out.println("4. Child constructor"); }
}
```

> **Tip:** Keep `static` initializers simple and safe. If a `static` block throws an exception, the class fails to initialize (`ExceptionInInitializerError`) and becomes unusable for the rest of the run.
