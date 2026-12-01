# Joins

## 1. Types
| Join | Keeps |
|---|---|
| `INNER JOIN` (`JOIN`) | rows matching on both sides |
| `LEFT JOIN` | all left rows, NULLs when no match |
| `RIGHT JOIN` | all right rows (rarely used: swap the tables) |
| `CROSS JOIN` | every pair (cartesian product) |
| self join | same table twice with different aliases |

## 2. Patterns
```sql
-- users with their orders (Eli, who has none, is dropped)
SELECT u.name, o.id FROM users u JOIN orders o ON o.user_id = u.id;

-- users WITHOUT orders (anti-join)
SELECT u.name FROM users u LEFT JOIN orders o ON o.user_id = u.id WHERE o.id IS NULL;
```
- Many-to-many: join through the link table (`orders -> order_items -> products`).

## 3. Full outer join
MySQL has no `FULL OUTER JOIN`: `LEFT JOIN ... UNION ... RIGHT JOIN ...`.

## Gotchas
- A filter on the right table of a `LEFT JOIN` in `WHERE` turns it into an inner join; put it in `ON`.
- Self join with `JOIN` drops rows without a parent (the CEO); use `LEFT JOIN`.
- Joining two one-to-many tables multiplies rows; aggregate before joining.
