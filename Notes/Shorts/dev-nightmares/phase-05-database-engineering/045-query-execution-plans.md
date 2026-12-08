# EXPLAIN Found the Real Problem

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#45)
- **Why it matters:** EXPLAIN shows what the database actually does, which beats guessing about performance.

## Overview
You can't tell if a query is efficient by reading the SQL. The planner decides how to run it, and EXPLAIN shows that plan.

## Diagram
```text
 SQL --> planner picks: scan type, index, join order --> plan --> executor
                           EXPLAIN shows this plan
```
*Same SQL can run very differently depending on the plan.*

## How It Works
- The planner chooses indexes, join order and scan type.
- `EXPLAIN` shows the plan; `EXPLAIN ANALYZE` runs the query and shows real timing and row counts.
- Look for Seq Scan on big tables, big gaps between estimated and actual rows, and expensive sorts.

## Example
```sql
EXPLAIN ANALYZE
SELECT * FROM orders WHERE user_id = 42;
-- Seq Scan on orders ...        <- no index used
-- After CREATE INDEX on user_id:
-- Index Scan using idx_orders_user_id ...
```
- Seq Scan reads every row; Index Scan uses the index.

## Watch Out
- `EXPLAIN ANALYZE` really executes the query. For INSERT/UPDATE/DELETE, wrap it in a transaction and roll back.
- Don't add indexes blindly; the plan shows the real bottleneck.

## Key Takeaways
- The SQL does not tell you how it runs; the plan does.
- Use EXPLAIN ANALYZE to see real time and rows.
- Find the slow node before changing anything.

## Remember
Measure with EXPLAIN ANALYZE before optimizing.
