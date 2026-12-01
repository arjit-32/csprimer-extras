# Foreign Keys

## 1. What they do
A foreign key makes a column point at another table's key; the database rejects orphan rows.
```sql
CREATE TABLE orders (
  id      INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;
```

## 2. Delete / update actions
| Action | When the parent row goes away |
|---|---|
| `RESTRICT` / `NO ACTION` (default) | delete is refused |
| `CASCADE` | children are deleted too |
| `SET NULL` | child column becomes NULL (must be nullable) |

## 3. Relationships
- One-to-many: FK on the "many" side (`orders.user_id`).
- Many-to-many: link table with two FKs (`order_items`).
- One-to-one: FK that is also `UNIQUE`.

## Gotchas
- InnoDB only; both columns need the same type (and signedness).
- MySQL indexes the FK column automatically.
- `CASCADE` can delete a lot silently; prefer soft delete for important data.
- Partitioned InnoDB tables cannot have foreign keys.
