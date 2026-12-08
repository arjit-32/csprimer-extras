# Foreign Key — How Do Tables Know About Each Other?

- **Series:** Core CS → DBMS (#3)
- **Why it matters:** Understand relationships between tables.

## Overview
A foreign key (FK) is a column whose values must match an existing primary (or unique) key in another table. It guarantees referential integrity: no order can point at a user that doesn't exist.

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
- On insert or update, the database checks the parent row exists. If not, the statement fails.
- Deleting a referenced row follows an action: `RESTRICT`/`NO ACTION` (block it), `CASCADE` (delete children too), or `SET NULL`.
- One-to-many puts the FK on the many side. Many-to-many uses a join table with two FKs.

## Example
`POST /orders` with a nonexistent `user_id: 999` fails with an FK violation. `DELETE /users/42` fails while orders reference it.

```sql
CREATE TABLE orders (
  id SERIAL PRIMARY KEY,
  user_id INT NOT NULL REFERENCES users(id) ON DELETE RESTRICT
);
```

## Watch Out
- PostgreSQL does not auto-index FK columns. MySQL's InnoDB does. Index them yourself for fast joins.
- `CASCADE` can silently delete a lot of rows, so choose the delete action on purpose.

## Key Takeaways
- An FK must match an existing parent key.
- The database rejects dangling references.
- Choose the delete action deliberately.

## Remember
A foreign key is a pointer the database refuses to let dangle.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MySQL manual: foreign key example (parent and child tables)](https://dev.mysql.com/doc/refman/8.4/en/example-foreign-keys.html) · credit: MySQL / Oracle documentation
- [Microsoft Visio: referential integrity in database model diagrams](https://support.microsoft.com/en-us/visio/preserve-referential-integrity-in-database-model-diagrams) · credit: Microsoft
