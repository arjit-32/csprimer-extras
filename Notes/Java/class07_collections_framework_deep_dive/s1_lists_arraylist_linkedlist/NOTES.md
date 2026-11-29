# The List Hierarchy: ArrayList vs. LinkedList

## 1. The `java.util.List` Contract
A `List` is an ordered collection (sequence) that allows:
- Precise positional access by zero-based integer index (`get(index)`, `set(index, element)`).
- Duplicate elements.
- Insertion at arbitrary indices.

---

## 2. Memory Layout & Algorithmic Complexity

| Operation | `ArrayList<E>` | `LinkedList<E>` |
| :--- | :--- | :--- |
| **Random Access (`get(i)`)** | **$O(1)$** (Direct pointer arithmetic) | **$O(n)$** (Must traverse node chain from head or tail) |
| **Append (`add(e)`)** | **$O(1)$ amortized** | **$O(1)$** |
| **Insert at Index (`add(i, e)`)** | **$O(n)$** (Must shift elements via `System.arraycopy`) | **$O(n)$** to find index, then $O(1)$ pointer update |
| **Memory Overhead** | Very Low (contiguous `Object[]` buffer) | **High** (each element requires a `Node` object with 2 pointers: `prev` & `next`) |
| **CPU Cache Locality** | **High** (sequential cache line pre-fetching) | **Poor** (nodes scattered across heap) |

---

## 3. How `ArrayList` Grows
1. Initial default capacity is **10** (allocated lazily on first addition).
2. When full, capacity expands by **50%**:
   $$\text{newCapacity} = \text{oldCapacity} + (\text{oldCapacity} \gg 1) = 1.5 \times \text{oldCapacity}$$
3. Elements are copied from the old array to the new array using the native `System.arraycopy`.

> **Modern Practice Tip**: In modern enterprise Java, **`ArrayList` is preferred in 99% of use cases**. Even for insertions in the middle, `ArrayList`'s contiguous memory and CPU cache locality frequently outperform `LinkedList`'s scattered heap nodes!
