# Composite Index — Why Does Column Order Matter in an Index?

- **Series:** Core CS → DBMS (#9)
- **Why it matters:** Understand practical query performance.

## Overview
A composite (multi-column) index covers several columns in a defined order, e.g. `(country, city)`. It serves queries that filter on several columns together, which a single-column index handles poorly.

## How It Works
- Entries are sorted by the first column, then the second within equal first values, like a phone book sorted by last name, then first name.
- Leftmost prefix rule: the index helps queries that use the first column, or the first and second, and so on.
- `WHERE country = 'IN'` and `WHERE country = 'IN' AND city = 'Pune'` can use `(country, city)`. `WHERE city = 'Pune'` alone generally can't (some engines can skip-scan).
- Put equality columns first, then range or sort columns. A range on one column limits use of columns after it.

## Example
`GET /orders?user_id=5&status=paid`, newest first, is served by one index covering the filters and the sort.

```sql
CREATE INDEX idx_orders_user_status
  ON orders (user_id, status, created_at);
```

## Watch Out
- Wrong column order gives you an index that exists but isn't used.
- Two single-column indexes are not one composite. The planner may combine them, but a composite is usually more efficient.

## Key Takeaways
- Column order decides which queries the index can serve.
- Start from the left: equality columns first, then range.
- One composite usually beats two single-column indexes.

## Remember
A composite index is a sorted phone book: it only helps if you start from the left.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MySQL manual: multiple-column indexes (leftmost prefix examples)](https://dev.mysql.com/doc/refman/8.4/en/multiple-column-indexes.html) · credit: MySQL / Oracle documentation
- [SolarWinds: the left-prefix index rule](https://www.solarwinds.com/blog/the-left-prefix-index-rule) · credit: SolarWinds
