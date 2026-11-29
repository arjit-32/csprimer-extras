# Modern Java NIO.2 (`java.nio.file`)

## 1. Why NIO.2?
In classical `java.io.File`:
- Many operations failed silently (returning boolean `false` without exception or reason).
- No support for symbolic links or fine-grained file attributes.
- Extremely slow directory tree traversal.

Java 7 & 11 introduced **NIO.2 (`java.nio.file`)**, replacing `File` with **`Path`** and **`Files`**.

---

## 2. Key Modern APIs

### A. `Path` (`Path.of("path/to/file")`)
An immutable representation of a hierarchical path on the local filesystem.
- `path.getFileName()`, `path.getParent()`, `path.toAbsolutePath()`, `path.resolve("subfolder")`.

### B. High-Level `Files` Convenience Methods (Java 11+)
No more manual stream wiring for standard read/write operations:
- `Files.writeString(path, text)`: Writes full string directly.
- `Files.readString(path)`: Reads entire file as a `String`.
- `Files.readAllLines(path)`: Reads all lines into a `List<String>`.
- `Files.lines(path)`: Streams file line-by-line **lazily**, allowing multi-gigabyte log files to be filtered without running out of RAM!
- `Files.exists(path)`, `Files.createDirectories(path)`, `Files.deleteIfExists(path)`.

```java
// Modern 1-line file read & stream processing:
try (var lines = Files.lines(Path.of("server.log"))) {
    lines.filter(l -> l.contains("ERROR"))
         .forEach(System.out::println);
}
```
