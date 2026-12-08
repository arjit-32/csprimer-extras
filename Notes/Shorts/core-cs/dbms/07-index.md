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
  binary-style search, then jump to the row
```
*A full scan reads every row. An index finds the row, then jumps to it.*

## How It Works
- The index stores column values in sorted order, each pointing to its row location.
- The database searches the index (typically a B-tree), then jumps to the matching rows.
- Writes get slower: every `INSERT`/`UPDATE`/`DELETE` must also update each index.
- Indexes use disk and memory.
- Primary keys and unique constraints get an index automatically.

## Example
`GET /users?email=a@b.com` is fast in dev with 100 rows and takes seconds in production with 10 million, due to a sequential scan. Add an index and verify with `EXPLAIN`.

```sql
CREATE INDEX idx_users_email ON users (email);
EXPLAIN SELECT * FROM users WHERE email = 'a@b.com';
```

## Watch Out
- A PK is an identity rule (that happens to create an index). An index is a performance structure and enforces nothing unless `UNIQUE`.
- Do not index everything: index columns you filter, join and sort by.
- Low-selectivity columns, like a boolean, often don't benefit.
- Always check with `EXPLAIN` rather than guessing.

## Remember
An index trades slower writes and extra space for much faster reads.

## Script Overview
- **Hook:** "Two milliseconds in dev, eight seconds in production, same code. Why?"
  - Show: face-to-camera, two timing numbers as text overlay
- **Point 1:** "No index means a full scan: the database reads every row."
  - Show: the top half of the diagram
- **Point 2:** "An index is a sorted structure that points to rows, so lookups jump straight there."
  - Show: the bottom half of the diagram
- **Point 3:** "The price is slower writes and extra disk space."
  - Show: text overlay: every INSERT updates every index
- **Example:** "Run EXPLAIN, see a sequential scan, add an index, run EXPLAIN again."
  - Show: terminal showing both EXPLAIN outputs
- **Takeaway:** "An index trades slower writes and extra space for much faster reads."
  - Show: text overlay of the Remember line
