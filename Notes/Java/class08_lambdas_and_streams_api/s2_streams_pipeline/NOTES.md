# Java Streams API: Architecture & Pipelines

## 1. What is a Stream?
A `Stream` is a sequence of elements supporting sequential and parallel aggregate operations.
- **Streams do not store data**: They process data from a source (Collection, Array, I/O channel).
- **Functional in nature**: An operation on a stream produces a result, but does **not modify its source**.
- **Consumable once**: A stream cannot be reused once traversed.

---

## 2. Anatomy of a Stream Pipeline
A pipeline consists of three distinct phases:

```
[ Data Source ] ──> [ Intermediate Operations (Lazy) ] ──> [ Terminal Operation (Eager) ]
     List                filter() ──> map() ──> sorted()              collect() / toList()
```

### A. Intermediate Operations (Lazy)
These operations return a new Stream and **do not execute** until a terminal operation is invoked:
- `filter(Predicate)`: Retains elements matching the condition.
- `map(Function)`: Transforms each element into another object.
- `flatMap(Function)`: Flattens nested streams (e.g., `List<List<T>>` into `Stream<T>`).
- `distinct()`: Eliminates duplicates using `equals()`.
- `sorted(Comparator)`: Orders elements.

### B. Terminal Operations (Eager)
Triggers execution of the entire pipeline and closes the stream:
- `toList()` (Java 16+): Collects into an unmodifiable List.
- `reduce(identity, accumulator)`: Combines elements into a single value (e.g. sum, product).
- `count()`, `anyMatch()`, `allMatch()`, `noneMatch()`.
- `findFirst()`, `findAny()`.
- `forEach(Consumer)`.

---

## 3. Lazy Evaluation & Short-Circuiting
If you have a pipeline with 1,000,000 elements:
```java
stream.filter(n -> n % 2 == 0).map(n -> n * 2).findFirst();
```
The JVM does **not** filter all 1,000,000 items first! It processes elements one-by-one through the pipeline until the first even number is doubled, and immediately terminates!
