# Query Execution — What Happens When SQL Runs?

- **Series:** Core CS → DBMS (#10)
- **Why it matters:** Understand database query execution.

## Overview
SQL says what you want, not how to get it. The database turns your text into an execution plan, a tree of steps like scan, join and sort. Letting the engine choose lets it adapt as data and indexes change.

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
- Parse and analyze: check syntax, resolve tables and columns, expand views.
- Plan: generate candidate plans (index, join order, join algorithm) and pick the lowest estimated cost from table statistics.
- Execute: run the plan and stream rows back.
- Bad statistics or missing indexes produce bad plans.

## Example
A slow `GET /reports` fires one query. `EXPLAIN ANALYZE` (PostgreSQL) shows the plan with actual timing. A `Seq Scan` on a big table means add an index and re-check.

```sql
EXPLAIN ANALYZE
SELECT * FROM orders WHERE user_id = 5;
```

## Watch Out
- You write `SELECT ... FROM ... WHERE`, but logically `FROM`/`WHERE` run before `SELECT`, and the physical order is whatever the optimizer picks.
- Use parameterized queries (`$1`): user input is never re-interpreted as SQL.

## Key Takeaways
- SQL describes the result, the optimizer picks the plan.
- Plans depend on indexes and statistics.
- `EXPLAIN` shows what the engine actually does.

## Remember
SQL is a request, not a recipe: the optimizer writes the recipe, and EXPLAIN shows it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [PostgreSQL manual: the path of a query (parser, rewriter, planner, executor)](https://www.postgresql.org/docs/18/query-path.html) · credit: PostgreSQL Global Development Group
- [The Internals of PostgreSQL: query processing overview (Figure 3.1)](https://www.interdb.jp/pg/pgsql03/01.html) · credit: Hironobu Suzuki / interdb.jp
