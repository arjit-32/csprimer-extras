# How Java Runs: JDK, JRE, JVM & JIT

## 1. JDK vs JRE vs JVM
Think of them as three nested boxes:

```
┌──────────────────────────────────────────────┐
│ JDK  = JRE + Developer Tools (javac, jar)    │  ← What you install to WRITE & BUILD Java
│  ┌────────────────────────────────────────┐  │
│  │ JRE = JVM + Standard Libraries (String,│  │  ← What is needed to RUN Java
│  │       List, Math, java.io...)          │  │
│  │  ┌──────────────────────────────────┐  │  │
│  │  │ JVM = Engine that executes       │  │  │  ← Runs bytecode & manages memory/GC
│  │  │       bytecode on your OS/CPU    │  │  │
│  │  └──────────────────────────────────┘  │  │
│  └────────────────────────────────────────┘  │
└──────────────────────────────────────────────┘
```

- **Modern note:** Since Java 11, you just install a **JDK** (there is no separate JRE download anymore).
- **Platform independence:** Your compiled `.class` file is portable across Windows, Mac, and Linux. **The JVM itself is platform-specific** — each OS gets its own JVM implementation (most commonly **HotSpot**).

---

## 2. Two-Step Execution: Source → Bytecode → Machine Code
Unlike C/C++ (which compile straight to CPU-specific machine code), Java splits execution into two steps:

```
Order.java  ──javac (compile time)──▶  Order.class (bytecode)  ──JVM (runtime)──▶  CPU machine code
```

1. **Compile time (`javac`):** Checks types/syntax and translates `.java` into **bytecode** (`.class`). Bytecode is a compact, platform-neutral instruction set for the JVM.
2. **Runtime (`java`):** The JVM loads the `.class` file, checks that the bytecode is valid and safe, and turns it into native machine code for the current CPU.

> **Gotcha:** Newer JDKs produce newer `.class` file versions. Compiling with Java 21 and trying to run on a Java 17 JVM fails with `UnsupportedClassVersionError`. (Use `javac --release 17` if targeting an older JVM.)

---

## 3. Inside the JVM (The 3 Main Parts)
```
.class files
     │
     ▼
┌───────────────────┐     ┌───────────────────────────────────────┐
│   Class Loader    │ ──▶ │          JVM Memory Areas             │
└───────────────────┘     │  Heap | Stack | Metaspace             │
                          └───────────────────────────────────────┘
                                              ▲
                          ┌───────────────────┴───────────────────┐
                          │           Execution Engine            │
                          │   Interpreter  |  JIT  |  GC          │
                          └───────────────────────────────────────┘
```

1. **Class Loader:** Finds `.class` files and loads them into memory when first needed (see `s2`).
2. **Memory Areas:** Stores objects (Heap), active method calls (Stack), and class info (Metaspace) (see `s3`).
3. **Execution Engine:** Runs the bytecode (Interpreter + JIT) and cleans unused objects (Garbage Collector, `s4`).

---

## 4. Interpreter vs JIT (Why Java "Warms Up")
Inside the Execution Engine, the JVM uses **two strategies together**:

| Component | How it works | Trade-off |
|---|---|---|
| **Interpreter** | Reads and executes bytecode one instruction at a time | **Starts immediately**, but runs slower |
| **JIT (Just-In-Time) Compiler** | Watches which methods run frequently ("hot spots") and compiles them into native CPU machine code | Takes a moment to kick in, then **runs at native speed** |

- **Why not compile everything up front?** Compiling takes time and memory, and most programs spend ~90% of their time in ~10% of the code. Starting with the interpreter gives fast startup, and the JIT optimizes the hot 10% while the app runs.
- **Practical takeaway:** The very first few requests/iterations in a Java app are slightly slower until the JIT "warms up" the hot code paths.
