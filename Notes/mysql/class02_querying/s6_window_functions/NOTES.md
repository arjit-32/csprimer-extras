# Window Functions (MySQL 8.0+)

## 1. Idea
`func() OVER (PARTITION BY ... ORDER BY ...)` computes across related rows **without collapsing them** (unlike `GROUP BY`).

## 2. Cheat sheet
| Need | Function |
|---|---|
| unique position | `ROW_NUMBER()` |
| ties share rank, gaps | `RANK()` |
| ties share rank, no gaps | `DENSE_RANK()` |
| previous / next row | `LAG(col)` / `LEAD(col)` |
| running total | `SUM(col) OVER (ORDER BY ...)` |
| group average beside each row | `AVG(col) OVER (PARTITION BY ...)` |
| reuse a definition | `WINDOW w AS (...)` |

## 3. Top N per group
```sql
SELECT * FROM (
  SELECT e.*, ROW_NUMBER() OVER (PARTITION BY dept ORDER BY salary DESC) AS rn
  FROM employees e) t
WHERE rn <= 2;
```

## Gotchas
- Not allowed in `WHERE`: filter through a subquery or CTE.
- Don't alias a column `rank` (reserved since 8.0.2); use `salary_rank`.
- With `ORDER BY` and no frame, rows with equal sort values share the running total.
