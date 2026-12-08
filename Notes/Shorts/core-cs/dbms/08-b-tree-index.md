# B-Tree Index — Why Do Databases Love Trees?

- **Series:** Core CS → DBMS (#8)
- **Why it matters:** Understand how database indexes work internally.

## Overview
A B-tree is a balanced tree and the default index type in PostgreSQL and MySQL (InnoDB uses a B+tree variant). It is designed for disk: each node is a page holding many keys, so the tree is very shallow and lookups need few page reads.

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
- Each node holds many sorted keys and pointers to children (hundreds per page).
- A lookup starts at the root and follows pointers to a leaf. With millions of rows that is usually 3-4 levels.
- Leaf nodes are linked in order, so range queries (`BETWEEN`, `>`) and `ORDER BY` scan neighbors cheaply. (In a B+tree, only leaves hold row pointers.)
- Inserts keep the tree balanced by splitting full pages. Lookup cost is O(log n).

## Example
A date-range filter finds the start key in the index, then reads leaves in order to the end key.

```sql
CREATE INDEX idx_orders_created ON orders (created_at);
SELECT * FROM orders
WHERE created_at >= '2026-01-01' AND created_at < '2026-02-01';
```

## Watch Out
- A hash index only does fast equality. B-trees handle `=`, ranges, sorting and prefix matches.
- Wrapping the column in a function (`WHERE DATE(created_at) = ...`) usually stops the index being used.
- `LIKE '%text'` generally can't use a B-tree index.

## Remember
A B-tree is a wide, shallow, sorted tree, so a few page reads find any row.

## Script Overview
- **Hook:** "Why do databases love trees?"
  - Show: face-to-camera, then the B-tree diagram
- **Point 1:** "Each node is a disk page holding hundreds of keys, so the tree stays shallow."
  - Show: diagram with one node highlighted
- **Point 2:** "A lookup walks root to leaf: usually 3 or 4 reads for millions of rows."
  - Show: trace a path from root to a leaf on the diagram
- **Point 3:** "Linked, sorted leaves make ranges and ORDER BY cheap."
  - Show: highlight the leaf chain at the bottom of the diagram
- **Example:** "A date-range query seeks the start key, then reads leaves in order."
  - Show: the CREATE INDEX and range SELECT code block
- **Takeaway:** "A B-tree is a wide, shallow, sorted tree, so a few page reads find any row."
  - Show: text overlay of the Remember line
