# Query Execution — What Happens When SQL Runs?

- **Series:** Core CS → DBMS (#10)
- **Why it matters:** Understand database query execution.

## Overview
SQL says what you want, not how to get it. The database turns your text into an execution plan: a tree of steps (scan, join, sort). Letting the engine choose lets it adapt as data and indexes change.

## Diagram
```text
 SQL text
    |
    v
+--------+   +----------------+   +-----------------+   +---------+
| Parse  |-->| Analyze/rewrite|-->| Plan/optimize   |-->| Execute |
+--------+   +----------------+   +-----------------+   +----+----+
 syntax       tables, columns     pick cheapest plan         |
 -> tree      permissions, views  using statistics           v
                                                        rows back
```
*Text becomes a plan; the optimizer chooses the plan, then the engine runs it.*

## How It Works
- Parse: check syntax and build a parse tree.
- Analyze/rewrite: resolve tables, columns and permissions; expand views.
- Plan/optimize: generate candidate plans (which index, join order, join algorithm) and pick the lowest estimated cost using table statistics.
- Execute: run the plan and stream rows back.
- Bad statistics or missing indexes produce bad plans.

## Example
A slow `GET /reports` route fires one query. `EXPLAIN ANALYZE` (PostgreSQL) shows actual timing. A `Seq Scan` on a big table means add an index and re-check.

```sql
EXPLAIN ANALYZE
SELECT * FROM orders WHERE user_id = 5;
```

## Watch Out
- You write `SELECT ... FROM ... WHERE`, but logically `FROM`/`WHERE` are evaluated before `SELECT`, and the physical order is whatever the optimizer picks.
- Use parameterized queries (`$1`): user input is not re-interpreted as SQL, and prepared statements can reuse parsing work.

## Remember
SQL is a request, not a recipe: the optimizer writes the recipe, and EXPLAIN shows it.

## Script Overview
- **Hook:** "You wrote one line of SQL. What does the database actually do?"
  - Show: face-to-camera, then the pipeline diagram
- **Point 1:** "It parses, analyzes, plans, then executes."
  - Show: step through the four boxes of the diagram
- **Point 2:** "The optimizer picks the cheapest plan using table statistics."
  - Show: highlight the Plan/optimize box
- **Point 3:** "Bad statistics or missing indexes lead to bad plans."
  - Show: text overlay: stale stats, no index
- **Example:** "Run EXPLAIN ANALYZE, spot a Seq Scan, add an index."
  - Show: terminal running the EXPLAIN ANALYZE query
- **Takeaway:** "SQL is a request, not a recipe. EXPLAIN shows the recipe."
  - Show: text overlay of the Remember line
