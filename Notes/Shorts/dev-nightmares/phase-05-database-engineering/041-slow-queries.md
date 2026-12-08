# One Query Took 30 Seconds

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#41)
- **Why it matters:** One slow query ties up a pool connection and a request, and it can drag down the whole API.

## Overview
A query that is instant on 1,000 rows can scan millions in production. One slow query holds a pool connection and a request, and can drag down the whole API.

## Diagram
```text
 1,000 rows (dev):   scan all  -> 2 ms
 50M rows (prod):    scan all  -> 30 s, pool connection held the whole time
```
*Same query, same plan, wildly different cost.*

## How It Works
- Common causes: no usable index, `SELECT *` on wide tables, no LIMIT, and a function wrapped around an indexed column.
- A function on the column forces a computation per row, so the index can't be used.
- Find slow queries with the slow query log or `pg_stat_statements`, then diagnose with EXPLAIN.

## Example
```sql
-- Slow: function on the column defeats the index on created_at
SELECT * FROM orders WHERE DATE(created_at) = '2025-01-01';

-- Fast: range on the raw column can use the index
SELECT id, total FROM orders
WHERE created_at >= '2025-01-01' AND created_at < '2025-01-02';
```

## Watch Out
- Symptoms: timeouts, a saturated connection pool, an API that was fine until the table grew.
- Test against production-sized data and measure instead of guessing.

## Key Takeaways
- A query fast on small data can be a full scan at scale.
- Keep indexed columns bare and select only what you need.
- Find slow queries by measuring, not guessing.

## Remember
Test queries against production-sized data and measure them.
