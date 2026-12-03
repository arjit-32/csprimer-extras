# Interpreter, JIT, and Why Java "Warms Up"

## Why not just compile everything ahead of time?
| Strategy | Strength | Weakness |
|---|---|---|
| Interpret | starts instantly, tiny memory | 10–50× slower per instruction |
| Compile everything up front | fast steady-state | slow startup; wasted work on code that runs once |
| **Adaptive (HotSpot)** | interpret first, compile only what is *hot* | needs time to warm up |

Most programs spend ~90% of time in ~10% of the code. HotSpot finds that 10% **at runtime** and spends
compilation effort only there — and, crucially, it can use *what it observed* to optimise.

## Tiered compilation (default since Java 8)
```
Tier 0  Interpreter           runs bytecode, collects counters (invocations, loop back-edges)
Tier 1-3 C1 compiler          quick, light optimisation; tier 3 adds profiling code
Tier 4  C2 compiler           slow to compile, aggressive optimisation using the collected profile
```
A method moves up as its counters pass thresholds (thousands of invocations/loop iterations).
Loops that run long inside a single call are compiled mid-execution via **OSR** (on-stack replacement).

## What the JIT can do that `javac` cannot
- **Inlining** — `getTotal()` calls vanish; opens up further optimisation.
- **Speculation from profiles** — "this interface call has only ever seen `PaymentUpi`" → direct call
  guarded by a cheap type check.
- **Escape analysis** — an object that never leaves the method (e.g. a temporary `Point`) may not be
  heap-allocated at all.
- **Loop unrolling, dead-code elimination, range-check elimination, lock elision.**

### Deoptimisation
Speculation can be wrong (a new subclass is loaded, a branch never taken before now fires). The JVM then
**deoptimises**: throws away the compiled code, falls back to the interpreter, and recompiles later.
This is why "made not entrant" shows up in compilation logs and why performance can dip briefly.

## Consequences you will actually meet
1. **Warm-up**: the first requests after a deploy are slower. Load-balancers and benchmarks must allow for it.
2. **Naive microbenchmarks lie**: timing a loop with `System.nanoTime()` mostly measures the
   interpreter/C1 phase, may have the work optimised away (dead code), and varies run to run.
   Use **JMH** (the OpenJDK harness) — it handles warm-up, forks and defeats dead-code elimination.
3. **Startup-sensitive tools** (CLI, serverless): consider CDS/AppCDS (class-data sharing), GraalVM native
   image, or Project CRaC — all attack the warm-up cost.
4. Compiled code lives in the **code cache** (`-XX:ReservedCodeCacheSize`); if it fills up, the JIT stops.

## Flags to experiment with
```bash
java -Xint  App                         # interpreter only — see how slow "no JIT" is
java -XX:TieredStopAtLevel=1 App        # C1 only: faster warm-up, lower peak
java -XX:+PrintCompilation App          # what gets compiled, at which tier
java -Xlog:jit+compilation=debug App    # unified-logging equivalent
java -XX:+UnlockDiagnosticVMOptions -XX:+PrintInlining App    # inlining decisions
```
(`-Xcomp` forces compile-everything-first: mostly slower, useful only for JVM debugging.)
Output marks: `%` = OSR compile, `!` = has exception handlers, `made not entrant` = deoptimised/replaced.

## Where each step happens (don't mix them up)
- **Compilation** (`javac`): source → bytecode, once, at build time.
- **Interpretation**: JVM executes bytecode, at run time, initially.
- **JIT**: JVM compiles *hot* bytecode → native code, at run time, adaptively.

`JitVsInterpreterDemo` times the same work in repeated rounds so you can *see* the warm-up curve.
