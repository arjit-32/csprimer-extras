# Classical Java I/O Streams & Buffering

## 1. Streams: Byte vs. Character Streams
Java divides I/O into two primary hierarchies in `java.io`:

| Type | Base Abstract Classes | Data Unit | Typical Use Case |
| :--- | :--- | :--- | :--- |
| **Byte Streams** | `InputStream` / `OutputStream` | 8-bit raw bytes | Images, audio, binary files, network sockets (`FileInputStream`, `FileOutputStream`) |
| **Character Streams** | `Reader` / `Writer` | 16-bit Unicode characters | Text files, JSON, CSV, logs (`FileReader`, `FileWriter`) |

---

## 2. Why Buffering is Critical (`BufferedReader` / `BufferedWriter`)
Reading or writing a file byte-by-byte triggers an expensive **Operating System kernel context switch (system call)** for every single byte!
- A `BufferedReader` maintains an internal 8 KB memory buffer in the JVM heap.
- It fetches thousands of bytes in a single OS system call and serves reads from fast user-space memory, speeding up file processing by $10\text{x}$ to $50\text{x}$.

---

## 3. The `try-with-resources` Pattern (`AutoCloseable`)
In legacy Java (pre-Java 7), closing streams required nested `finally` blocks:
```java
// Modern Java try-with-resources:
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
} // Automatically invokes reader.close(), even if an exception occurs!
```
Any class implementing `java.lang.AutoCloseable` can be used in a `try-with-resources` statement.
