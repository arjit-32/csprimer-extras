# One Query Took 30 Seconds

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#41)
- **Why it matters:** One slow query ties up a pool connection and a request, and it can drag down the whole API.

## Overview
A query that is instant on 1,000 rows can scan millions in production. One slow query holds a pool connection and a request, and can drag down the whole API.

## How It Works
- **Misconception:** The query is simple, so the database will handle it fast.
- **Reality:** Common causes are no usable index, `SELECT *` on wide tables, no LIMIT, and a function wrapped around an indexed column.
- Wrapping the column in a function forces a computation per row, so the index can't be used.
- Find slow queries with the slow query log or `pg_stat_statements`, then fix with EXPLAIN.

## Example
```sql
-- Slow: function on the column defeats the index on created_at
SELECT * FROM orders WHERE DATE(created_at) = '2025-01-01';

-- Fast: range on the raw column can use the index
SELECT id, total FROM orders
WHERE created_at >= '2025-01-01' AND created_at < '2025-01-02';
```
The first forces a full table scan; the second can use a normal index and transfers fewer columns.

## Watch Out
- Symptoms are timeouts, a saturated connection pool, and an API that was fine until the table grew.
- Test against production-sized data.
- Measure instead of guessing.

## Remember
Test queries against production-sized data and measure them instead of guessing.

## Script Overview
- **Hook:** "One simple query took thirty seconds in production."
  - Show: Face to camera, overlay of the query and '30s'.
- **Point 1:** "Fast on a thousand rows can mean scanning millions."
  - Show: Text overlay: '1,000 rows vs 10,000,000 rows'.
- **Point 2:** "Functions on indexed columns, SELECT *, and no LIMIT are common causes."
  - Show: Highlight DATE(created_at) in the slow query.
- **Point 3:** "Find it with the slow query log, fix it with EXPLAIN."
  - Show: Overlay naming pg_stat_statements and EXPLAIN.
- **Example:** "DATE(created_at) versus a range on the raw column."
  - Show: Both SQL queries from the Example block.
- **Takeaway:** "Test on production-sized data, and measure instead of guessing."
  - Show: Remember line as text overlay.
