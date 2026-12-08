# Composite Index — Why Does Column Order Matter in an Index?

- **Series:** Core CS → DBMS (#9)
- **Why it matters:** Understand practical query performance.

## Overview
A composite (multi-column) index covers several columns in a defined order, e.g. `(country, city)`. It serves queries that filter on several columns together, which a single-column index handles poorly.

## How It Works
- Entries are sorted by the first column, then by the second within equal first values, like a phone book sorted by last name, then first name.
- Leftmost prefix rule: the index helps queries using the first column, or the first and second, and so on.
- `WHERE country = 'IN'` and `WHERE country = 'IN' AND city = 'Pune'` can use `(country, city)`.
- `WHERE city = 'Pune'` alone generally can't use it efficiently (some engines can skip-scan in special cases).
- Put equality columns first, then range columns. A range on one column limits use of columns after it.

## Example
`GET /orders?user_id=5&status=paid`, newest first, is served by one index covering the filter and the sort. A query filtering only on `status` won't benefit.

```sql
CREATE INDEX idx_orders_user_status
  ON orders (user_id, status, created_at);
```

## Watch Out
- Wrong column order gives you an index that exists but isn't used.
- Two single-column indexes are not the same as one composite. The planner may combine them (bitmap scan, index merge), but a composite is usually more efficient.

## Remember
A composite index is a sorted phone book: it only helps if you start from the left.

## Script Overview
- **Hook:** "You added an index, so why is the query still slow?"
  - Show: face-to-camera, EXPLAIN showing a Seq Scan
- **Point 1:** "A composite index sorts by the first column, then by the second."
  - Show: phone book sketch: last name, then first name
- **Point 2:** "Leftmost prefix rule: skip the first column and the index mostly can't help."
  - Show: text overlay of two queries, one with a green tick and one with a cross
- **Point 3:** "Put equality columns first, then range columns."
  - Show: text overlay of the column order
- **Example:** "One index on user_id, status, created_at serves the filter and the sort."
  - Show: the CREATE INDEX code block
- **Takeaway:** "A composite index is a sorted phone book: start from the left."
  - Show: text overlay of the Remember line
