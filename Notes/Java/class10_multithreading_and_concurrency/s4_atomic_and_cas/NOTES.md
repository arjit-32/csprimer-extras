# Atomic Variables, CAS & Deadlock Prevention

## 1. The Cost of Locking (`synchronized` / `ReentrantLock`)
When multiple threads contend for a lock:
- The operating system suspends the losing threads and moves them to `BLOCKED`.
- Waking up a suspended thread requires kernel context switching, which costs microseconds ($\approx 1\text{--}5\ \mu\text{s}$).

For simple updates (like counters, sequence generators, or metrics), **Lock-Free Concurrency** is vastly superior.

---

## 2. Hardware-Level CAS (Compare-And-Swap)
Modern CPUs provide a single atomic hardware assembly instruction (e.g. `cmpxchg` on x86 architectures):
```
CAS(memoryAddress, expectedValue, newValue):
    If current memory value equals expectedValue:
        Update memory to newValue and return true
    Else:
        Do nothing and return false
```
The thread doesn't sleep; if the CAS fails because another thread wrote first, it simply **retries in a tight user-space loop** until it succeeds!

---

## 3. The `java.util.concurrent.atomic` Classes
- **`AtomicInteger` / `AtomicLong`**:
  - `incrementAndGet()` (atomic `++count`)
  - `addAndGet(delta)`
  - `compareAndSet(expect, update)`
- **`AtomicBoolean`**: Flag toggling without locks.
- **`AtomicReference<V>`**: Lock-free updates to complex object references.

---

## 4. Concurrency Pitfalls: Deadlocks

A **Deadlock** occurs when two or more threads are permanently blocked, each waiting for a lock held by the other.

### The Canonical Deadlock Scenario:
- **Thread 1** holds `Lock A` and waits for `Lock B`.
- **Thread 2** holds `Lock B` and waits for `Lock A`.

### Deadlock Prevention Strategies:
1. **Strict Lock Ordering**: Always acquire locks in the exact same global order across all threads.
2. **Timed Lock Acquisition**: Use `lock.tryLock(timeout, unit)` instead of blocking indefinitely with `lock.lock()` or `synchronized`.
