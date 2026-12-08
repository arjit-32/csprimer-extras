# Index — Why Are Database Indexes So Fast?

- **Series:** Core CS → DBMS (#7)
- **Why it matters:** Understand query optimization.

## Overview
An index is a separate data structure that lets the database find rows without scanning the whole table. Without one, `WHERE email = ...` does a full table scan, reading every row. An index turns that into a quick lookup.

## Diagram
```text
Without index:  scan every row

 [r1][r2][r3][r4] ... [r10,000,000]   -> read all

With index on email:

   sorted index             table
  +-------------+        +--------+
  | a@b.com ----+------->| row 83 |
  | c@d.com     |        +--------+
  | ...         |
  +-------------+
  tree search, then jump to the row
```
*A full scan reads every row. An index finds the row, then jumps to it.*

## How It Works
- The index stores column values in sorted order, each pointing to its row (usually a B-tree).
- The database searches the index, then jumps to the matching rows.
- Writes get slower: every `INSERT`/`UPDATE`/`DELETE` also updates each index. Indexes use disk and memory.
- Primary keys and unique constraints get an index automatically.

## Example
`GET /users?email=a@b.com` is fast in dev with 100 rows and slow in production with 10 million, due to a sequential scan. Add an index and verify with `EXPLAIN`.

```sql
CREATE INDEX idx_users_email ON users (email);
EXPLAIN SELECT * FROM users WHERE email = 'a@b.com';
```

## Watch Out
- Do not index everything: index columns you filter, join and sort by. Low-selectivity columns, like a boolean, often don't help.
- Always check with `EXPLAIN` rather than guessing.

## Key Takeaways
- An index replaces a full scan with a tree lookup.
- It speeds reads but slows writes and uses space.
- Verify with `EXPLAIN`.

## Remember
An index trades slower writes and extra space for much faster reads.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Atlassian: how does indexing work](https://www.atlassian.com/de/data/databases/how-does-indexing-work) · credit: Atlassian
- [AlgoMaster: how indexes work](https://algomaster.io/learn/sql-interview/how-indexes-work) · credit: AlgoMaster
