# JVM Tools — Looking Inside a Running Program

All of these ship with the **JDK** (not a trimmed runtime). Use them when something is slow, leaking, hung
or just mysterious. Most take a **PID** — find it with `jps -l` (or `jcmd` with no args).

## Cheat sheet
| Question | Tool |
|---|---|
| What does my bytecode look like? | `javap -c -p -cp out pkg.Class` (`-v` adds constant pool/version) |
| Which classes are loaded, from where? | `java -Xlog:class+load MainClass` |
| What is the GC doing? | `java -Xlog:gc MainClass` (richer: `-Xlog:gc*`) |
| Which JVM processes are running? | `jps -l` |
| Everything-in-one diagnostic | `jcmd <pid> help` → `VM.flags`, `VM.version`, `GC.heap_info`, `Thread.print`, `GC.class_histogram`, `GC.heap_dump file.hprof` |
| Why is my app hung / CPU-bound? | `jstack <pid>` (thread dump: states, locks, deadlock detection) |
| What is eating the heap? | `jmap -histo:live <pid>` (class histogram), `jmap -dump:live,format=b,file=heap.hprof <pid>` |
| GC stats over time | `jstat -gcutil <pid> 1000` (one sample per second: Eden/Old/Metaspace %, GC counts/time) |
| Visual / production profiling | `jconsole`, VisualVM (separate download), **Java Flight Recorder**: `java -XX:StartFlightRecording=duration=60s,filename=app.jfr` → open in JDK Mission Control |

`jcmd` is the modern umbrella; `jstack`/`jmap` are older single-purpose tools that still work.

## Java 9+ logging: unified `-Xlog`
One flag controls class loading, GC, JIT and more (Java 8 used separate flags such as `-verbose:class` and
`-XX:+PrintGC*`). Class loading with `-Xlog:class+load` prints:
```
[0.012s][info][class,load] java.lang.Object source: shared objects file
[0.140s][info][class,load] class02_...s10_jvm_tools.JvmToolsDemo source: file:/.../out/
```
`source: shared objects file` = from the **CDS archive** (pre-parsed JDK classes → faster startup).
(`-verbose:class` still works; it just maps to `-Xlog:class`.)
Handy selectors: `-Xlog:class+load`, `-Xlog:class+unload`, `-Xlog:gc`, `-Xlog:safepoint`,
`-Xlog:gc*:file=gc.log:time,uptime`.

## Workflow: three typical incidents
1. **High CPU** → `top -H -p <pid>` to find the hot thread id → convert to hex → find in `jstack` output (`nid=0x...`).
2. **App frozen** → 3 × `jstack` a few seconds apart; threads `BLOCKED` on the same monitor, or "Found one Java-level deadlock".
3. **Heap climbing** → `jstat -gcutil` (does Old keep growing after Full GC?) → `jmap -histo:live` twice → which class count grows →
   heap dump + Eclipse MAT "path to GC roots" (s12).

## Gotchas
- A heap dump **pauses the JVM** and can be GBs — fine on staging, careful in prod (`-XX:+HeapDumpOnOutOfMemoryError` is the safe way).
- `jps`/`jstack` can only see JVMs of the same OS user.
- In containers, run the tool *inside* the container (or use `jcmd` via `kubectl exec`).

Run `JvmToolsDemo` — it prints its PID, then waits ~60 s so you can attach the tools above.
