# One Missing Index Killed the API

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#44)
- **Why it matters:** Indexes are the biggest single lever for read performance, but they have costs.

## Overview
Without an index the database reads every row to filter. An index lets it jump straight to matching rows, but it has costs.

## Diagram
```text
                  [ 50 ]
                 /      \
         [ 20 | 35 ]    [ 70 | 90 ]
         /    |    \    /    |    \
      rows  rows  rows rows rows  rows
 Seq scan: read every row.   B-tree: a few hops to the match.
```
*A B-tree keeps keys sorted so lookups skip most of the table.*

## How It Works
- **Misconception:** The database finds rows quickly on its own.
- **Reality:** Without an index, it does a sequential scan of every row.
- An index, usually a B-tree, is a sorted structure that finds a row in a handful of steps.
- Trade-offs: indexes use disk, slow down writes, and only help if the query can use them.
- Composite index column order matters.

## Example
```sql
-- Slow on a big table: full scan
SELECT * FROM users WHERE email = 'a@b.com';

CREATE INDEX idx_users_email ON users (email);
-- Large live tables (Postgres): CREATE INDEX CONCURRENTLY ...
```
The index turns a full scan into a quick lookup.

## Watch Out
- On big production tables, plain CREATE INDEX blocks writes in Postgres, so use CONCURRENTLY.
- Over-indexing slows inserts and updates.
- Slow endpoints that degrade as data grows usually point to a missing index.

## Remember
Index columns you filter, join and sort on, and verify with EXPLAIN.

## Script Overview
- **Hook:** "One missing index took the whole API down."
  - Show: Face to camera, overlay of a slow request graph.
- **Point 1:** "Without an index, the database reads every row."
  - Show: Diagram caption: 'Seq scan: read every row'.
- **Point 2:** "A B-tree finds a row in a few hops."
  - Show: The Diagram: the tree with a lookup path traced.
- **Point 3:** "Indexes cost disk and write speed, so don't over-index."
  - Show: Text overlay: 'Reads faster, writes slower'.
- **Example:** "CREATE INDEX on users.email, using CONCURRENTLY on big tables."
  - Show: The Example SQL in a terminal.
- **Takeaway:** "Index what you filter, join and sort on, then verify."
  - Show: Remember line as text overlay.
