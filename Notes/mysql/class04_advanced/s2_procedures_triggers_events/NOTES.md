# Stored Procedures, Triggers, Events (know they exist)

## 1. Overview
| Object | Runs | Typical use |
|---|---|---|
| Stored procedure | when you `CALL` it | multi-step logic close to the data |
| Function | inside a query | reusable calculation |
| Trigger | automatically before/after `INSERT`/`UPDATE`/`DELETE` | audit log, derived values |
| Event | on a schedule | purge old rows, nightly rollups |

## 2. Syntax shape
```sql
DELIMITER $$
CREATE PROCEDURE add_stock(IN p_id INT, IN p_amount INT)
BEGIN
  UPDATE items SET qty = qty + p_amount WHERE id = p_id;
END$$
DELIMITER ;
CALL add_stock(1, 5);
```
- `DELIMITER` is a **client** command so `;` inside the body doesn't end the statement.
- Triggers use `OLD.col` / `NEW.col`.

## Gotchas
- Business logic hidden in triggers is hard to see, test and version: prefer app code unless you need DB-level guarantees.
- Triggers do **not** fire for cascaded foreign-key actions.
- `updated_at` does not need a trigger: use `ON UPDATE CURRENT_TIMESTAMP`.
- Events need `event_scheduler = ON` (default in 8.0); `SET GLOBAL` is lost on restart, use `SET PERSIST`.
