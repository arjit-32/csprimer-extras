# Compilation & Bytecode

## Two-step execution model
```
Order.java --javac--> Order.class (bytecode) --JVM--> machine code
  (once, at build time)                      (every run: interpreted, then JIT-compiled)
```
`javac` does **not** produce machine code. It produces *bytecode* — instructions for an imaginary stack
machine. The JVM turns that into real CPU instructions later (see s8). That indirection is where
portability, verification and runtime optimisation all come from.

## What is inside a `.class` file?
| Part | Why it matters |
|---|---|
| **Magic number** `0xCAFEBABE` | First 4 bytes; JVM rejects files without it |
| **Version** (major/minor) | Java 8 = 52, 11 = 55, 17 = 61, 21 = 65. Older JVM + newer class file → `UnsupportedClassVersionError` |
| **Constant pool** | Table of every name, string literal, number and method/field reference the class uses. Bytecode points *into* this table — these are the "symbolic references" resolved at link time (s5) |
| Access flags, this/super class, interfaces | The class's identity and hierarchy |
| Fields & methods | Methods hold the bytecode + max stack/locals size |
| Attributes | Line numbers (for stack traces), annotations, generics signatures (`Signature`) |

## Bytecode is a stack machine
Each method frame has a **local variable array** and an **operand stack**. Instructions push/pop the stack.
```java
static int add(int a, int b) { return a + b; }
```
```
javap -c CompilationDemo       →   static int add(int, int);
  iload_0     // push local 0 (a)        stack: [a]
  iload_1     // push local 1 (b)        stack: [a, b]
  iadd        // pop two, push sum       stack: [a+b]
  ireturn     // pop and return it
```
The type is baked into the opcode (`i` = int, `l` = long, `a` = reference), which is what lets the
verifier prove type safety without running the code.

A more realistic method — a line total with a discount:
```java
static double lineTotal(int qty, double price) { return qty * price * 0.9; }
```
```
iload_0; i2d; dload_1; dmul; ldc2_w 0.9; dmul; dreturn
```
Note `i2d`: the *implicit widening* from your source is an explicit instruction in bytecode.

## Look at it yourself
```bash
javac -d out CompilationDemo.java        # produce out/.../CompilationDemo.class
javap -c -p -cp out class02_jvm_architecture_and_exceptions.s2_compilation_bytecode.CompilationDemo
javap -v ...                              # + constant pool, version, flags
xxd out/.../CompilationDemo.class | head -1   # cafe babe 0000 0041 ...  (0x41 = 65 = Java 21)
```

## "Write once, run anywhere" — the fine print
- Portable: the bytecode and the core class library behaviour (an `int` is always 32-bit, unlike C).
- Not automatically portable: native libraries (JNI), file-path separators and line endings your code
  hard-codes, differing JVM *versions*, and anything depending on OS behaviour (file locking, timers).
- Compile-time work `javac` really does: type checking, constant folding (`2 * 60` → `120`), string
  concatenation set-up, generics erasure, lambda/inner-class desugaring. It does **not** inline or
  optimise heavily — that is the JIT's job, with runtime profile information.

## Gotchas
- `final` compile-time constants (`static final int MAX = 50`) are **copied into the using class's**
  bytecode. Recompile only the defining class and users keep the old value.
- Source file vs class name: one `.class` per class, including nested (`Outer$Inner.class`).
