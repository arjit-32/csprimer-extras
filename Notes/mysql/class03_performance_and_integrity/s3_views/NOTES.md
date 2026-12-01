# Views

## 1. What
A view is a **saved SELECT** you query like a table. It stores no data.
```sql
CREATE VIEW user_spend AS
SELECT u.id, u.name, SUM(o.total) AS spent
FROM users u JOIN orders o ON o.user_id = u.id GROUP BY u.id, u.name;

SELECT * FROM user_spend WHERE spent > 100;
DROP VIEW user_spend;
```

## 2. Use for
- Reuse a complex join/aggregate under one name.
- Hide columns or rows (e.g. a view without `password_hash` for reporting users).
- Keep an old table shape stable after a schema change.

## 3. Updatable views
- Simple views (one table, no `GROUP BY`/`DISTINCT`/aggregates) can be `UPDATE`d/`INSERT`ed through.
- Add `WITH CHECK OPTION` so writes cannot create rows the view would hide.

## Gotchas
- **No materialized views in MySQL**: the query runs every time. For cached results use a summary table.
- A view over a slow query is still slow; indexes on the base tables are what matter.
- `CREATE OR REPLACE VIEW` changes the definition in place.
