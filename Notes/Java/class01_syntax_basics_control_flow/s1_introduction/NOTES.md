# Session 1 — What Java Actually Is

## The one idea to hold on to
Java splits "turning code into something runnable" into **two** steps so that the
expensive, platform-specific step happens as late as possible and as smartly as possible.

```
Order.java ──javac──▶ Order.class (bytecode) ──JVM──▶ native machine code
  (you)     compile-time   (portable)          runtime   (specific to this CPU/OS)
```

- `javac` checks types and syntax and emits **bytecode**: instructions for an imaginary,
  platform-neutral machine. The same `.class` file is valid on Linux, Windows, ARM, x86.
- The **JVM** is the real program for each platform. It loads bytecode, verifies it,
  interprets it, and JIT-compiles the hot parts to native code while the app runs.
- "Write once, run anywhere" really means: *the JVM is ported, your program isn't.*

## JDK vs JRE vs JVM (and why you only install the JDK)
| | What it is | You need it to |
|---|---|---|
| JVM | Runs bytecode (memory, GC, JIT) | run anything |
| JRE | JVM + standard library (`java.base`, ...) | run apps |
| JDK | JRE + tools (`javac`, `jar`, `javap`, `jcmd`) | build apps |

Since Java 11 there is no separate JRE download — you install a JDK. Treat "JRE" as a concept.

## Why Java is used the way it is
- **Statically typed**: `String` vs `int` mistakes die at compile time, not in production.
- **Automatic memory management**: no `free()`, no dangling pointers (cost: GC pauses, see class 2).
- **Managed runtime**: array bounds are checked, bytecode is verified — a bug throws an
  exception instead of corrupting memory.
- **Huge, backward-compatible ecosystem**: that is why it dominates banking, e-commerce and
  backend services.
- Honest caveat: "everything is an object" is *not* true — the 8 primitives are not (see s2).

## Rules every first program must obey
1. A `public` class must live in a file with the **same name** (`HelloWorld` → `HelloWorld.java`).
2. Execution starts at `public static void main(String[] args)`. `static` because the JVM
   calls it *before* any object exists; `String[] args` carries command-line arguments.
3. Java is case sensitive, statements end with `;`, blocks use `{ }`.

## Running code
```bash
javac HelloWorld.java    # produces HelloWorld.class
java  HelloWorld         # JVM loads the class and calls main
java  HelloWorld.java    # Java 11+: compile in memory and run (handy for demos)
javap -c HelloWorld      # look at the bytecode javac produced
```
With a `package` declaration, run from the source root using the **fully qualified** name:
```bash
# from Notes/Java
javac class01_syntax_basics_control_flow/s1_introduction/HelloWorld.java
java  class01_syntax_basics_control_flow.s1_introduction.HelloWorld
```

## Common mistakes
- `Error: Could not find or load main class` → wrong directory or forgot the package prefix.
- `class X is public, should be declared in a file named X.java` → file/class name mismatch.
- Running `java HelloWorld.class` (don't add the extension; you pass a class *name*).
