# Multithreading Foundations: Processes, Threads & Lifecycle

## 1. Process vs. Thread
- **Process**: An executing instance of an application with its own isolated, dedicated address space (memory). Processes communicate via Inter-Process Communication (IPC).
- **Thread**: A lightweight unit of execution within a process. Multiple threads within the same process share the **same Heap memory and method area**, but each thread has its own **private Program Counter (PC) and Call Stack**.

---

## 2. The 6 Thread Lifecycle States (`Thread.State`)

```
   [ NEW ] ── start() ──> [ RUNNABLE ] (Ready to run or executing)
                               │
            ┌──────────────────┼──────────────────┐
            ▼                  ▼                  ▼
      [ BLOCKED ]         [ WAITING ]      [ TIMED_WAITING ]
    (Waiting for lock)  (wait(), join())   (sleep(), join(ms))
            │                  │                  │
            └──────────────────┴──────────────────┘
                               │
                               ▼
                        [ TERMINATED ] (Run method finished)
```

1. **`NEW`**: Created with `new Thread()`, not yet started.
2. **`RUNNABLE`**: Executing or ready to execute on the CPU core.
3. **`BLOCKED`**: Waiting to acquire a monitor lock (`synchronized`).
4. **`WAITING`**: Waiting indefinitely for another thread (e.g. `wait()`, `join()`).
5. **`TIMED_WAITING`**: Waiting for a specified time period (e.g. `Thread.sleep(ms)`).
6. **`TERMINATED`**: Execution of `run()` has finished or an unhandled exception occurred.

---

## 3. Creating Threads in Java

1. **Extending `Thread`**: Limits inheritance because Java doesn't support multiple class inheritance.
2. **Implementing `Runnable`**: Decouples the task from execution; clean and idiomatic.
3. **Implementing `Callable<V>`**: Returns a value and can throw checked exceptions.

```java
// Idiomatic Lambda Runnable:
Thread t = new Thread(() -> System.out.println("Running in: " + Thread.currentThread().getName()));
t.start(); // Spawns an OS thread and schedules execution
t.join();  // Blocks calling thread until 't' finishes
```
