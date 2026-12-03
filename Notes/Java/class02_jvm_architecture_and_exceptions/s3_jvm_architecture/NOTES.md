# JVM Architecture — The 100-Foot View

```
 .class files
     │
     ▼
┌─────────────────────┐   ┌─────────────────────────────────────────────┐
│ Class Loader        │   │ Runtime Data Areas                          │
│ Loading→Linking→Init│──▶│ shared:   Heap | Method Area (Metaspace)    │
└─────────────────────┘   │ per thread: Stack | PC register | Native stk│
                          └─────────────────────────────────────────────┘
                                         ▲
                          ┌──────────────┴──────────────┐
                          │ Execution Engine            │
                          │ Interpreter | JIT (C1/C2) | GC│
                          └──────────────┬──────────────┘
                                         ▼
                              Native interface (JNI) / OS
```

## Follow one program through it
`java OrderService` →
1. **Class loader** finds `OrderService.class`, verifies it, allocates statics, runs static initialisers (s4–s6).
2. JVM starts a **main thread** — which gets its own *stack* and *PC register* (s7).
3. **Execution engine** interprets `main`'s bytecode; every `new` allocates on the **heap**.
4. Hot methods get **JIT-compiled** to native code (s8). The **GC** reclaims unreachable objects (s12).
5. `System.out.println` eventually crosses **JNI/native** code into the OS to write to a file descriptor.

## Components in one line each
| Component | Job |
|---|---|
| Class loader subsystem | Find bytes → build a runtime `Class` → make it safe → initialise it |
| Heap | All objects and arrays; shared by threads; managed by the GC |
| Method area / Metaspace | Per-class runtime metadata: field/method info, constant pool, bytecode |
| Thread stack | One frame per active method call: locals, operand stack |
| PC register | Which bytecode instruction this thread runs next |
| Interpreter | Executes bytecode directly; slow but starts instantly |
| JIT compiler | Compiles hot bytecode to optimised machine code |
| GC | Finds unreachable objects, reclaims memory |

## Spec vs. HotSpot reality (common interview trap)
- The **spec** talks about a "Method Area". In **HotSpot** it is implemented as **Metaspace**, which lives in
  *native* (off-heap) memory since Java 8. PermGen (and `-XX:MaxPermSize`) no longer exists.
- Static *variables* are not in Metaspace: they live inside the `java.lang.Class` mirror object **on the heap**.
  Metaspace holds the class *metadata*.
- The **String pool** is on the heap (moved from PermGen in Java 7).
- "Stack = primitives, heap = objects" is a simplification: a *local variable* is on the stack (primitive
  value or reference); a primitive *field* lives inside its object on the heap.

Details and sizing flags: see s7. Run `JvmArchitectureDemo` to inspect your own JVM's moving parts.
