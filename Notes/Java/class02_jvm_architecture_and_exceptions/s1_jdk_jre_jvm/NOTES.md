# JDK, JRE, JVM — Three Layers, One Mental Model

## The mental model
```
┌───────────────────────────────────────────────┐
│ JDK  = tools to BUILD:  javac, jar, javap,    │
│        jshell, jlink, jcmd ...                │
│  ┌─────────────────────────────────────────┐  │
│  │ JRE = what you need to RUN: class       │  │
│  │       library (java.base, java.sql ...) │  │
│  │  ┌───────────────────────────────────┐  │  │
│  │  │ JVM = loads, verifies, executes   │  │  │
│  │  │       bytecode; manages memory    │  │  │
│  │  └───────────────────────────────────┘  │  │
│  └─────────────────────────────────────────┘  │
└───────────────────────────────────────────────┘
```
JDK ⊃ JRE ⊃ JVM — a way to *think* about it. Always check what you actually have installed (see "Reality check").

## The JVM is a specification, not a program
The Java Virtual Machine Specification defines what a conforming JVM must do with a `.class` file.
Many implementations exist:

| Implementation | Notes |
|---|---|
| **HotSpot** | The OpenJDK/Oracle default. Everything in these notes describes HotSpot. |
| **OpenJ9** | Eclipse/IBM; lower memory footprint, fast startup. |
| **GraalVM** | HotSpot-based with the Graal JIT; can also compile ahead-of-time to a native binary. |

Same bytecode, different engines — that is the whole point of the spec.

## Reality check: "end users only need the JRE" is outdated
- Since **Java 11** Oracle/OpenJDK no longer ship a separate JRE download. You install a JDK.
- Since **Java 9 (modules)** you can build a *custom runtime* with only the modules your app needs:
  `jlink --add-modules java.base,java.sql --output my-runtime`
- `jpackage` bundles your app + a trimmed runtime into an installer, so end users install **no Java at all**.
- Containers: typical practice is a slim JDK/JRE-like base image, or a jlink'd runtime.

So the modern answer to "what does the user need?": *whatever runtime you decided to ship with the app.*

## Why this matters in practice
- "Works on my machine": `javac` from JDK 21 produces class-file version 65. A JVM 17 refuses it with
  `UnsupportedClassVersionError`. **Compile-time JDK >= runtime JVM is the failure direction.**
  Use `javac --release 17` to target an older JVM safely (it also restricts you to Java 17's APIs).
- `java -version` and `javac -version` can disagree — they come from whatever is first on `PATH`.
  `JAVA_HOME` should point at the JDK your build tool uses.
- Interview line: *JDK is for developers, JVM is the execution engine, and the JVM is what gives
  platform independence — the bytecode is portable, **the JVM itself is platform-specific**.*

## Try it
`JdkJreJvmDemo.java` prints which JVM implementation, version, home directory and class-file version
you are running right now.
