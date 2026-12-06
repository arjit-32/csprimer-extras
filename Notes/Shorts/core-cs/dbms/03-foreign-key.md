# Foreign Key — How Do Tables Know About Each Other?

- **Series:** Core CS → DBMS (#3)
- **Why it matters:** Understand relationships between tables.

## Overview
A foreign key (FK) is a column whose values must match an existing primary (or unique) key in another table. It links tables and guarantees referential integrity: no order can point at a user that doesn't exist.

## Diagram
```text
 users (parent)            orders (child)
+----+-------+            +----+---------+
| id | name  |            | id | user_id |
+----+-------+            +----+---------+
| 42 | Asha  |<-----------| 7  |   42    |  OK
+----+-------+            | 9  |   999   |  rejected
                          +----+---------+
      no user 999 exists: FK violation
```
*An FK value must match an existing parent key, or the write fails.*

## How It Works
- `orders.user_id REFERENCES users(id)` declares the link.
- On insert or update, the database checks the referenced row exists. If not, the statement fails.
- Deleting a referenced row follows an action: `RESTRICT`/`NO ACTION` (block it), `CASCADE` (delete children too), or `SET NULL`.
- One-to-many puts the FK on the many side. Many-to-many uses a join table with two FKs.

## Example
`POST /orders` with a nonexistent `user_id: 999` fails with a foreign key violation, so you return 400/409. `DELETE /users/42` fails while orders reference it, unless you chose `CASCADE`.

```sql
CREATE TABLE orders (
  id SERIAL PRIMARY KEY,
  user_id INT NOT NULL REFERENCES users(id) ON DELETE RESTRICT
);
```

## Watch Out
- A PK identifies a row in its own table and is unique. An FK points to another table and can repeat (many orders per user).
- PostgreSQL does not auto-index FK columns. MySQL's InnoDB does. Index them yourself for fast joins.
- `CASCADE` can silently delete a lot of rows, so choose the delete action on purpose.

## Remember
A foreign key is a pointer the database refuses to let dangle.

## Script Overview
- **Hook:** "How does the database stop an order pointing at a user who doesn't exist?"
  - Show: face-to-camera, then the foreign key diagram
- **Point 1:** "A foreign key must match an existing key in another table, or the write fails."
  - Show: the diagram, with the rejected row 999 highlighted
- **Point 2:** "Deleting a parent is your choice: block it, cascade, or set null."
  - Show: text overlay listing RESTRICT, CASCADE, SET NULL
- **Point 3:** "PostgreSQL doesn't index foreign keys for you, so add the index."
  - Show: terminal running CREATE INDEX on orders(user_id)
- **Example:** "Inserting an order for user 999 fails with a foreign key violation."
  - Show: terminal showing the error from the CREATE TABLE schema
- **Takeaway:** "A foreign key is a pointer the database refuses to let dangle."
  - Show: text overlay of the Remember line
