# Platform Threads vs Virtual Threads (Java 21)

## 1. The Problem with Platform Threads
Traditionally, every Java `Thread` was a **Platform Thread** — a 1:1 wrapper around an OS thread:
- Each OS thread reserves ~1 MB of stack memory (`-Xss`), limiting a typical JVM to a few thousand threads.
- In web servers, threads spend most of their time **waiting on I/O** (DB queries, HTTP calls, file reads) while holding onto an expensive OS thread.

---

## 2. Virtual Threads (Project Loom)
Java 21 introduces **Virtual Threads**, which are lightweight threads managed by the **JVM** instead of the OS:
- **Many-to-few (M:N) scheduling:** Thousands or millions of virtual threads run on a small pool of OS **Carrier Threads** (usually equal to CPU core count).
- **Tiny footprint:** Starts at a few hundred bytes on the heap instead of 1 MB off-heap.
- **Automatic unmounting on I/O:** When a virtual thread blocks (e.g., `Thread.sleep()`, network read, DB call), the JVM **unmounts** it from the carrier thread so other virtual threads can run immediately. When the I/O finishes, it resumes on an available carrier thread.

```
Virtual Threads (100,000+)  ──▶  Small Pool of Carrier Threads  ──▶  OS Threads / CPU Cores
```

---

## 3. Creating Virtual Threads
```java
// 1. Start immediately
Thread vt = Thread.startVirtualThread(() -> System.out.println(Thread.currentThread()));

// 2. Named builder
Thread named = Thread.ofVirtual().name("worker-", 1).start(task);
```

---

## 4. Platform vs Virtual Threads
| Feature | Platform Thread | Virtual Thread |
|---|---|---|
| Managed by | OS kernel | JVM |
| Memory per thread | ~1 MB | Few hundred bytes |
| Practical scale | ~1,000–5,000 | **100,000 – 1,000,000+** |
| Reuse / pooling | **Pool them** (expensive to create) | **Never pool** (create per task, discard) |
| Best for | Heavy CPU computation | High-concurrency I/O (HTTP, DB, files) |

> **Key insight:** Virtual threads don't make a *single* I/O request faster — they let your server handle **far more concurrent requests** without running out of threads.
