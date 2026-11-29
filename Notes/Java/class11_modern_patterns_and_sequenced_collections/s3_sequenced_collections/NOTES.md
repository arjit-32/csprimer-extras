# Sequenced Collections (Java 21 LTS - JEP 431)

## 1. First Principles & The 25-Year Historical Gap

Prior to Java 21, the Java Collections Framework (JCF) had a glaring design omission:
**There was no unified interface to represent collections with a defined encounter order.**

Consider how a developer had to retrieve the first and last elements across different standard collections in Java 20:

| Collection Type | First Element Access | Last Element Access |
| :--- | :--- | :--- |
| `List<E>` | `list.get(0)` | `list.get(list.size() - 1)` |
| `Deque<E>` | `deque.getFirst()` | `deque.getLast()` |
| `SortedSet<E>` | `set.first()` | `set.last()` |
| `LinkedHashSet<E>` | `set.iterator().next()` | *(Impossible without iterating through the entire set!)* |

Similarly, reverse iteration was fragmented:
- `List`: Requires `ListIterator` with `hasPrevious()`.
- `Deque`: Provides `descendingIterator()`.
- `NavigableSet`: Provides `descendingSet()`.
- `LinkedHashSet`: Unsupported without copying into an intermediate list.

---

## 2. The Unified Java 21 Hierarchy

Java 21 introduces three foundational interfaces in `java.util`:

```
               Collection
                   │
           SequencedCollection
            /               \
         List           SequencedSet
                             │
                        SortedSet
                             │
                        NavigableSet
```

And for Maps:
```
                  Map
                   │
              SequencedMap
                   │
               SortedMap
                   │
              NavigableMap
```

### Key Unified Methods:

#### `SequencedCollection<E>`:
- `void addFirst(E e)`
- `void addLast(E e)`
- `E getFirst()` (throws `NoSuchElementException` if empty)
- `E getLast()` (throws `NoSuchElementException` if empty)
- `E removeFirst()`
- `E removeLast()`
- `SequencedCollection<E> reversed()` (returns an **in-place reverse view**, not a copy!)

#### `SequencedSet<E>`:
- Ensures uniqueness while preserving sequenced operations (`LinkedHashSet`, `TreeSet`).

#### `SequencedMap<K, V>`:
- `Entry<K, V> firstEntry()` / `lastEntry()`
- `Entry<K, V> pollFirstEntry()` / `pollLastEntry()`
- `V putFirst(K key, V value)` / `putLast(K key, V value)`
- `SequencedSet<K> sequencedKeySet()`
- `SequencedCollection<V> sequencedValues()`
- `SequencedSet<Entry<K, V>> sequencedEntrySet()`
- `SequencedMap<K, V> reversed()`

---

## 3. First-Principles Memory & Runtime Complexity

Understanding the underlying memory layout dictates algorithmic cost:

| Implementation | `getFirst()` / `getLast()` | `addFirst()` | `addLast()` | Memory Layout & Behavior |
| :--- | :--- | :--- | :--- | :--- |
| **`ArrayList`** | $O(1)$ / $O(1)$ | **$O(n)$** | $O(1)$ amortized | Contiguous array. `addFirst()` must shift every existing element right via `System.arraycopy`. |
| **`ArrayDeque`** | $O(1)$ / $O(1)$ | **$O(1)$** | $O(1)$ amortized | Circular buffer array. Head/tail pointers wrap around. No copying needed on `addFirst()`. |
| **`LinkedHashSet`** | $O(1)$ / $O(1)$ | $O(1)$ | $O(1)$ | Hash table + doubly-linked list nodes across elements. |
| **`TreeSet`** | $O(\log n)$ / $O(\log n)$ | **Throws `UnsupportedOperationException`!** | **Throws `UnsupportedOperationException`!** | Red-Black Tree. Elements are positioned strictly by their `Comparator`/`Comparable`, so positional insertion is illegal! |

---

## 4. The Power of `reversed()`: Views, Not Copies

The `reversed()` method does **not** copy the collection:
- It returns an efficient **view** that projects the original collection in reverse order.
- Time complexity: $O(1)$.
- Space complexity: $O(1)$.
- **Mutations reflect bi-directionally**: Modifying the reversed view mutates the original collection, and vice-versa.

---

## 5. Common Pitfalls & Corner Cases

1. **Calling `addFirst()` / `addLast()` on Sorted Collections**:
   - `treeSet.addFirst(x)` throws `UnsupportedOperationException`. A sorted collection determines element position solely by natural or comparator order, not insertion order.
2. **Empty Collection Queries**:
   - Calling `getFirst()` / `getLast()` on an empty collection throws `NoSuchElementException` (unlike `Queue.peek()` which returns `null`). Always verify `!collection.isEmpty()`.
3. **Unmodifiable Collections**:
   - `List.of(1, 2, 3).reversed()` returns an unmodifiable sequenced view. Attempting `reversed.addFirst(0)` throws `UnsupportedOperationException`.

---

## 6. Teaching Talking Points & Classroom Exercises

- **Discussion**: *"Why did it take 25 years to add SequencedCollection to Java?"*
  - Retrofitting interfaces into existing hierarchies (`List`, `Deque`, `Set`) without breaking backward compatibility or binary compatibility across millions of third-party libraries required delicate default method design and careful covariance rules.
- **Micro-Exercise**: Ask learners to implement an LRU (Least Recently Used) cache using `LinkedHashMap` and the new `putLast()` / `pollFirstEntry()` sequenced methods.
