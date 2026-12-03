# Class Loading

Classes are **not** loaded when the JVM starts; they are loaded **lazily, on first use**. A class goes
through: **Loading → Linking (verify, prepare, resolve) → Initialization** (s5, s6).

## The built-in loaders (Java 9+)
```
Bootstrap loader      java.base, java.logging ... (core JDK modules)   getClassLoader() == null
      ▲ parent
Platform loader       other JDK modules (java.sql, java.net.http ...)  "PlatformClassLoader"
      ▲ parent
Application loader    YOUR classes + libraries on the classpath/modulepath   "app"
```
- Bootstrap is native code (C++) in HotSpot, so Java sees it as `null`:
  `String.class.getClassLoader()` → `null`.
- **The Extension ClassLoader no longer exists.** Java 9 removed `lib/ext` and the `-Djava.ext.dirs`
  mechanism and replaced it with the Platform loader. `rt.jar` is gone too — JDK classes come from the
  modular runtime image (`lib/modules`). Older tutorials (and old interview answers) still say
  "Bootstrap / Extension / Application".
- You can write your own `ClassLoader` (plugin systems, app servers such as Tomcat, hot reload).
  Each loader defines a **namespace**: the same class name loaded by two loaders = two *different* types
  (the cause of baffling `ClassCastException: X cannot be cast to X`).

## Parent delegation — the exact rule
> Asked to load `X`, a loader first **delegates to its parent**; only if the parent cannot find it
> does the loader try to load it itself.

Trace for `com.shop.Order`:
`app` → asks `platform` → asks `bootstrap` (not found) → `platform` (not found) → `app` loads it.

(Not "bootstrap tries, then control goes back down" as an after-thought: delegation always goes **up first**.)

**Why?**
- *Security*: you cannot replace `java.lang.String` or `java.lang.Object` by putting your own copy on the
  classpath — bootstrap always wins. Core classes stay trustworthy.
- *Consistency*: each class has one canonical definition per hierarchy, not one per caller.

Create `java/lang/String.java` yourself and the JVM answers
`SecurityException: Prohibited package name: java.lang`.

## `ClassNotFoundException` vs `NoClassDefFoundError`
| | `ClassNotFoundException` | `NoClassDefFoundError` |
|---|---|---|
| Kind | checked **Exception** | **Error** (`LinkageError`) |
| When | *you* load by name at runtime: `Class.forName("x")`, `loadClass`, JDBC driver / reflection by string | a class that was present at *compile time* is missing (or failed to initialise) at *run time* |
| Typical cause | typo, wrong classpath, missing driver jar | dependency jar not deployed; **static initializer threw earlier** (s6) |

## Useful facts
- Loaded once per loader — `Class` objects are cached; repeated `Class.forName` is cheap.
- Context class loader (`Thread.currentThread().getContextClassLoader()`) is how frameworks (JDBC,
  ServiceLoader, Spring) find classes from a *child* loader that parent-first delegation cannot see.
- See what loads: `java -Xlog:class+load:file=classes.log MainClass` (not `-verbose:class` output format of Java 8).

Run `ClassLoadingDemo` to print the hierarchy for `String`, a JDK module class and your own class.
