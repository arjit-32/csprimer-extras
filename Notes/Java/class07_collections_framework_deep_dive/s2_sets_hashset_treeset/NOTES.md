# Sets: HashSet, LinkedHashSet & TreeSet

## 1. The `Set` Interface Contract
A `Set` is a collection containing **no duplicate elements** (at most one `null` element in hash sets).
Testing for membership relies on `equals()` and `hashCode()`.

---

## 2. The Three Primary Set Implementations

| Implementation | Underlying Data Structure | Order Guarantee | `add` / `contains` Time Complexity | Allows `null`? |
| :--- | :--- | :--- | :--- | :--- |
| **`HashSet`** | Backed by a `HashMap` | **No order guarantee** | **$O(1)$** average | Yes (1 null) |
| **`LinkedHashSet`** | Hash table + Doubly-linked list | **Insertion order** | **$O(1)$** | Yes (1 null) |
| **`TreeSet`** | Red-Black Tree (`TreeMap`) | **Sorted order** | **$O(\log n)$** | **No** (throws NPE) |

---

## 3. Sorting: `Comparable` vs. `Comparator`

When using `TreeSet`:
- **`Comparable<T>`**: Implemented by the domain class itself (`compareTo(T o)`). Defines the **Natural Ordering**.
- **`Comparator<T>`**: An external strategy object (`compare(T o1, T o2)`). Defines **Custom or Alternate Ordering**.

```java
// Natural Order:
public class Product implements Comparable<Product> {
    public int compareTo(Product other) {
        return Integer.compare(this.id, other.id);
    }
}

// Custom Order via Comparator:
Comparator<Product> byPriceDesc = Comparator.comparingDouble(Product::getPrice).reversed();
Set<Product> sortedByPrice = new TreeSet<>(byPriceDesc);
```
