# EXPLAIN Found the Real Problem

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#45)
- **Why it matters:** EXPLAIN shows what the database actually does, which beats guessing about performance.

## Overview
You can't tell if a query is efficient by reading the SQL. The planner decides how to run it, and EXPLAIN shows that plan.

## How It Works
- **Misconception:** I can tell if a query is efficient by reading the SQL.
- **Reality:** The planner chooses indexes, join order and scan type.
- `EXPLAIN` shows the plan; `EXPLAIN ANALYZE` runs the query and shows real timing and row counts.
- Look for Seq Scan on big tables, big gaps between estimated and actual rows, and expensive sorts.

## Example
```sql
EXPLAIN ANALYZE
SELECT * FROM orders WHERE user_id = 42;

-- Seq Scan on orders  (cost=... rows=...)   <- no index used
-- After CREATE INDEX on user_id:
-- Index Scan using idx_orders_user_id ...
```
Seq Scan means every row was read; Index Scan means the index was used.

## Watch Out
- EXPLAIN ANALYZE actually executes the query; for INSERT/UPDATE/DELETE, wrap it in a transaction and roll back.
- Teams add indexes blindly based on guesses; the plan shows the real bottleneck.
- Compare actual time and rows against estimates to find the slow node.

## Remember
Measure with EXPLAIN ANALYZE before optimizing.

## Script Overview
- **Hook:** "We guessed the problem for days. EXPLAIN showed it in seconds."
  - Show: Face to camera, then terminal with EXPLAIN output.
- **Point 1:** "The planner decides how your SQL actually runs."
  - Show: Text overlay: 'SQL says what, planner says how'.
- **Point 2:** "EXPLAIN ANALYZE gives real timings and row counts."
  - Show: Terminal showing EXPLAIN ANALYZE output.
- **Point 3:** "Watch for Seq Scans and gaps between estimated and actual rows."
  - Show: Highlight Seq Scan in the output.
- **Example:** "A Seq Scan on orders becomes an Index Scan after indexing."
  - Show: The Example SQL before and after CREATE INDEX.
- **Takeaway:** "Measure with EXPLAIN ANALYZE before optimizing."
  - Show: Remember line as text overlay.
