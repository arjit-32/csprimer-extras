# HashMap Deep-Dive: Internal Architecture & Treeification

## 1. What is a Map?
A `Map<K, V>` is an object that maps unique keys to values. A map cannot contain duplicate keys; each key maps to at most one value.

---

## 2. HashMap Internal Architecture (Under the Hood)

Inside `java.util.HashMap`, elements are stored in a contiguous array of bucket nodes:
```java
transient Node<K,V>[] table;
```

### The 4 Core Steps of `put(key, value)`:
1. **Hash Calculation & Bit-Mixing**:
   To prevent hash clustering from flawed user `hashCode()` implementations, `HashMap` mixes the upper and lower bits:
   ```java
   static final int hash(Object key) {
       int h;
       return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
   }
   ```
2. **Bucket Index Computation**:
   Instead of expensive modulo division (`hash % capacity`), `HashMap` enforces power-of-two capacities and uses blazing-fast bitwise AND:
   $$\text{index} = (n - 1) \ \& \ \text{hash}$$
3. **Collision Resolution (Chaining vs. Treeification)**:
   - If two different keys map to the same bucket index, a **collision** occurs.
   - Nodes are stored as a singly-linked list (`Node<K,V>`).
   - **Java 8 Treeification Threshold (`TREEIFY_THRESHOLD = 8`)**:
     If a single bucket accumulates **8 or more nodes** (and total table capacity $\ge 64$), the bucket converts from a linked list into a **Red-Black Balanced Binary Search Tree (`TreeNode<K,V>`)**.
     This protects the JVM from Denial-of-Service (DoS) hash collision attacks, guaranteeing **$O(\log n)$** lookup instead of degraded $O(n)$!
4. **Capacity Resizing & Rehashing**:
   - Default initial capacity = **16**.
   - Default load factor = **0.75**.
   - When `size > capacity * loadFactor` (i.e. $16 \times 0.75 = 12$ entries), the table **doubles** to 32 and rehashes nodes.

---

## 3. Map Iteration Best Practice
Always iterate over `entrySet()` when both key and value are needed!
- **Good**: `for (Map.Entry<K, V> e : map.entrySet()) { ... }` (Single traversal: $O(n)$).
- **Bad Anti-Pattern**: `for (K key : map.keySet()) { V val = map.get(key); }` (Double traversal: $O(n)$ with redundant lookup).
