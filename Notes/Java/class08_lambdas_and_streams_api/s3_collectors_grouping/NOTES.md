# Advanced Stream Collectors & Data Aggregation

## 1. What is a Collector?
A `Collector` encapsulates the reduction logic that accumulates elements of a stream into a mutable result container (like a `List`, `Set`, `Map`, or summary statistic).

---

## 2. Key Standard Collectors (`java.util.stream.Collectors`)

### A. Basic Collections:
- `Collectors.toList()` / `Stream.toList()`
- `Collectors.toSet()`
- `Collectors.toMap(keyMapper, valueMapper)`

### B. Grouping & Partitioning:
- `Collectors.groupingBy(classifier)`: Groups elements by a key (returns `Map<K, List<T>>`).
- `Collectors.groupingBy(classifier, downstreamCollector)`: Groups elements and applies a downstream reduction on the grouped values!
- `Collectors.partitioningBy(predicate)`: Special case of grouping that splits a stream into `Map<Boolean, List<T>>`.

### C. Downstream Collectors:
- `Collectors.counting()`
- `Collectors.averagingDouble(mapper)`
- `Collectors.summingInt(mapper)`
- `Collectors.mapping(mapper, downstream)`
- `Collectors.joining(", ")`

---

## 3. The Power of `Collectors.teeing()` (Java 12+)
`teeing` allows you to split a stream into **two separate collectors simultaneously**, and then merge their results into a single composite object in a single pass over the data!

```java
record Summary(double average, long count) {}

Summary result = stream.collect(Collectors.teeing(
    Collectors.averagingDouble(Transaction::amount),
    Collectors.counting(),
    Summary::new
));
```
