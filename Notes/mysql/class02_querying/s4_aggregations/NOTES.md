# Aggregations

## 1. Functions
`COUNT`, `SUM`, `AVG`, `MIN`, `MAX` (plus `GROUP_CONCAT`). They collapse rows into one value per group.
- `COUNT(*)` counts rows; `COUNT(col)` skips NULLs; `COUNT(DISTINCT col)` counts unique values.
- `SUM`/`AVG`/`MIN`/`MAX` ignore NULLs.

## 2. GROUP BY, WHERE vs HAVING
```sql
SELECT user_id, SUM(total) AS spent
FROM orders
WHERE status <> 'cancelled'   -- filters rows before grouping
GROUP BY user_id
HAVING SUM(total) > 50;       -- filters groups after
```
| | Runs | Can use aggregates |
|---|---|---|
| `WHERE` | before grouping | no |
| `HAVING` | after grouping | yes |

## Gotchas
- `ONLY_FULL_GROUP_BY` (default since 5.7): every selected column must be grouped or aggregated.
- Group by the key (`u.id`), not just a name: names are not unique.
- `AVG` of an empty set is `NULL`; wrap with `COALESCE`.
