# Sequenced Collections (Java 21)

## 1. The Problem It Solves
Before Java 21, ordered collections had inconsistent ways to access the first/last item or iterate in reverse:
- `List`: `list.get(0)` / `list.get(list.size() - 1)`
- `Deque`: `deque.getFirst()` / `deque.getLast()`
- `SortedSet`: `set.first()` / `set.last()`
- `LinkedHashSet`: no easy way to get the last element or reverse it without copying!

Java 21 adds **`SequencedCollection`**, **`SequencedSet`**, and **`SequencedMap`** so every ordered collection shares one clean API.

---

## 2. Unified API

### `SequencedCollection<E>` (implemented by `List`, `Deque`, `SequencedSet`)
- `addFirst(E)` / `addLast(E)`
- `getFirst()` / `getLast()` *(throws `NoSuchElementException` if empty)*
- `removeFirst()` / `removeLast()`
- `reversed()` — returns a **live reverse view** in O(1) time (does **not** copy the collection; changes to either side affect the other).

### `SequencedMap<K, V>` (implemented by `LinkedHashMap`, `TreeMap`)
- `firstEntry()` / `lastEntry()`
- `pollFirstEntry()` / `pollLastEntry()`
- `putFirst(K, V)` / `putLast(K, V)`
- `reversed()`

---

## 3. Performance & Behavior Notes
| Type | `getFirst()` / `getLast()` | `addFirst()` | Notes |
|---|---|---|---|
| `ArrayList` | O(1) | O(n) | Shifts elements on `addFirst()` |
| `ArrayDeque` | O(1) | O(1) | Circular buffer |
| `LinkedHashSet` | O(1) | O(1) | Preserves insertion order |
| `TreeSet` / `TreeMap` | O(log n) | Throws `UnsupportedOperationException` | Order is controlled by sorting, not insertion position |

---

## 4. Common Pitfalls
1. **Sorted collections reject `addFirst()`/`addLast()`:** `TreeSet` and `TreeMap` sort elements automatically, so positional insertion throws `UnsupportedOperationException`.
2. **Empty collection:** `getFirst()` and `getLast()` throw `NoSuchElementException` when empty (check `!isEmpty()` first).
3. **Unmodifiable collections:** `List.of(1, 2, 3).reversed()` is also unmodifiable — calling `addFirst()` on it throws `UnsupportedOperationException`.
