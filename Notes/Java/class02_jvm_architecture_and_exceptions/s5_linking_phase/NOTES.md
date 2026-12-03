# Linking: Verification → Preparation → Resolution

After a class is *loaded* (bytes → `Class` object) and before it can run, the JVM **links** it.

## 1. Verification — "is this bytecode safe?"
The JVM does **not** trust `.class` files (they could be hand-made, corrupted or malicious). The
verifier checks structure (magic `0xCAFEBABE`, valid constant pool), and then simulates each method to
prove: operand stack never over/underflows, every instruction gets operands of the right type, jumps land
on instruction boundaries, `final` classes/methods are respected.
This is why Java has no buffer overflows or arbitrary pointer casts — a violation gives `VerifyError`.
(Classes loaded by the bootstrap loader skip this by default; `-Xverify:none` is deprecated.)

## 2. Preparation — "reserve space, zero it"
Allocates the class's **static fields** and gives them **default values** (`0`, `false`, `null`) — *not* the
values you wrote:
```java
static int studentCount = 50;   // after Preparation: 0.   after Initialization (s6): 50
static String batch = "C18";    // after Preparation: null. after Initialization: "C18"
```
Exception: `static final` compile-time constants (`static final int MAX = 50`) carry a `ConstantValue`
attribute and are set already here — one reason they never need class initialisation (s6).
Instance fields are not touched; they get defaults when an *object* is allocated.

## 3. Resolution — "turn names into direct references"
Bytecode refers to things by *symbolic* name in the constant pool: `java/lang/System.out`,
`Order.total:()D`. Resolution replaces them with direct references (memory pointers/offsets).
- HotSpot resolves **lazily**: a symbol is resolved the first time that instruction executes.
- So a missing class/method can blow up in the *middle* of a run, not at startup:
  `NoClassDefFoundError`, `NoSuchMethodError`, `IncompatibleClassChangeError` (classic symptom of
  mixing jar versions that were not compiled together).

## Mental model
```
Loading        : find bytes, create Class object
Verification   : prove the bytes are well-formed and type safe
Preparation    : statics exist, set to 0/false/null
Resolution     : names → pointers (lazy in HotSpot)
Initialization : run your static initialisers  (next note)
```

## Interview gotchas
- "Where do the static defaults come from?" → Preparation. "Where do your values come from?" → Initialization.
- Verification failure is a `LinkageError` subclass, an `Error` — not something you catch.
- Reading a static field inside a static initializer *before its textual declaration* sees the Preparation
  default (see `InitializationDemo`).
