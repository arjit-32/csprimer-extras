# Synchronization, Race Conditions & The Memory Model

## 1. What is a Race Condition?
A race condition occurs when multiple threads concurrently read and write shared mutable state without coordination, making the outcome dependent on non-deterministic thread scheduling.

Consider `count++`:
It looks like a single line of code, but the JVM executes **three distinct bytecode instructions**:
1. `GETFIELD` (Read current value from heap into thread's local operand stack).
2. `IADD` (Add 1 to operand).
3. `PUTFIELD` (Write back modified value to heap).

If two threads execute this simultaneously, their reads and writes interleave, and updates are silently lost!

---

## 2. Intrinsic Locks (`synchronized`)
Every Java object has an internal monitor (intrinsic lock).
- A thread must acquire the lock before entering a `synchronized` block/method.
- Only one thread can hold the lock at any instant. Other threads are moved to `BLOCKED`.

```java
// Synchronized method (locks on 'this'):
public synchronized void increment() { count++; }

// Synchronized block (locks on specific object monitor):
private final Object lock = new Object();
public void increment() {
    synchronized (lock) { count++; }
}
```

---

## 3. The `volatile` Keyword & Java Memory Model (JMM)
Modern multi-core CPUs cache variables in high-speed L1/L2/L3 registers. A modification by Core 1 may not immediately be flushed to Main Memory, leaving Core 2 reading stale cached data!

- **`volatile` guarantees VISIBILITY**: Every read of a `volatile` variable reads directly from Main Memory; every write writes immediately to Main Memory.
- **`volatile` prevents instruction reordering**: Establishes a *happens-before* relationship.
- **`volatile` does NOT guarantee ATOMICITY**: `volatile int count; count++;` is STILL prone to race conditions!
