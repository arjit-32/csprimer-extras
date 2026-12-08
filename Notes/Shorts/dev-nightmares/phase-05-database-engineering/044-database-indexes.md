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
- Without an index, the database does a sequential scan of every row.
- An index, usually a B-tree, is a sorted structure that finds a row in a handful of steps.
- Costs: disk space, slower writes, and it only helps if the query can use it.
- Composite index column order matters.

## Example
```sql
-- Slow on a big table: full scan
SELECT * FROM users WHERE email = 'a@b.com';

CREATE INDEX idx_users_email ON users (email);
-- Large live tables (Postgres): CREATE INDEX CONCURRENTLY ...
```

## Watch Out
- Plain `CREATE INDEX` blocks writes in Postgres; use `CONCURRENTLY` on big live tables.
- Over-indexing slows inserts and updates.

## Key Takeaways
- No index means a scan of every row.
- Indexes speed reads but cost writes and disk.
- Build them concurrently on live tables.

## Remember
Index columns you filter, join and sort on, and verify with EXPLAIN.
