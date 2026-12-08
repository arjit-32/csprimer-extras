# B-Tree Index — Why Do Databases Love Trees?

- **Series:** Core CS → DBMS (#8)
- **Why it matters:** Understand how database indexes work internally.

## Overview
A B-tree is a balanced tree and the default index type in PostgreSQL and MySQL (InnoDB uses a B+tree variant). It is built for disk: each node is a page holding many keys, so the tree is shallow and lookups need few page reads.

## Diagram
```text
                 +-----------------+
   root          | 100 | 200 | 300 |
                 +--+-----+-----+--+
              ____/    |     |    \____
   +---------+   +-----+   +-----+   +---------+
   | 10  50  |   |120 .|   |210 .|   | 310 350 |
   +---------+   +-----+   +-----+   +---------+
   leaves: keys sorted, linked left to right -->
   [10 50] --> [120 ..] --> [210 ..] --> [310 350]
```
*A wide, shallow tree: root to leaf in a few page reads, then leaves are scanned in order.*

## How It Works
- Each node holds many sorted keys and child pointers (hundreds per page).
- A lookup walks from the root to a leaf: usually 3-4 levels for millions of rows. Cost is O(log n).
- Leaves are linked in order, so ranges (`BETWEEN`, `>`) and `ORDER BY` just scan neighbors.
- Inserts keep the tree balanced by splitting full pages.

## Example
A date-range filter finds the start key, then reads leaves in order to the end key.

```sql
CREATE INDEX idx_orders_created ON orders (created_at);
SELECT * FROM orders
WHERE created_at >= '2026-01-01' AND created_at < '2026-02-01';
```

## Watch Out
- Wrapping the column in a function (`WHERE DATE(created_at) = ...`) usually stops the index being used.
- `LIKE '%text'` generally can't use a B-tree index. A hash index only does equality.

## Key Takeaways
- A B-tree is wide and shallow, so a few page reads find any row.
- Sorted, linked leaves make range queries and sorting cheap.
- Keep the indexed column bare in your `WHERE`.

## Remember
A B-tree is a wide, shallow, sorted tree, so a few page reads find any row.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Stanford CS145: B+tree indexes (root, internal and leaf layers)](https://cs145.stanford.edu/Module3B-Indexing/btree-indexes.html) · credit: Stanford CS145
- [Wikipedia: B+ tree (structure with linked leaves)](https://en.wikipedia.org/wiki/B%2B_tree) · credit: Wikipedia contributors
