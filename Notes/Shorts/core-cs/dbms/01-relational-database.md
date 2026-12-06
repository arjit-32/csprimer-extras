# Relational Database — Why Do Databases Use Tables?

- **Series:** Core CS → DBMS (#1)
- **Why it matters:** Understand relational databases.

## Overview
A relational database stores data as tables (relations) of typed rows and columns, linked by shared values and queried with SQL. It exists so data lives in one structured place with rules enforced by the database, instead of scattered files each app parses its own way. The model comes from Codd (1970).

## Diagram
```text
 users                      orders
+----+-------+            +----+---------+-------+
| id | name  |            | id | user_id | total |
+----+-------+            +----+---------+-------+
| 42 | Asha  |<-----------| 7  |   42    |  90   |
| 43 | Ravi  |<-----------| 8  |   43    |  15   |
+----+-------+            +----+---------+-------+
        orders.user_id --> users.id
```
*Two tables linked by a shared key, joined at query time.*

## How It Works
- Each table models one kind of thing: `users`, `orders`.
- Each row is one record, each column a typed attribute.
- Tables connect through keys: `orders.user_id` points at `users.id`.
- SQL is declarative: you describe the result, the engine decides how to get it.
- Unlike a spreadsheet (no enforced types or links) or a document store (nests related data in one document), data is split across tables and joined at query time.

## Example
`GET /users/42/orders` runs one query through `pg` or `mysql2`, and the route returns the rows as JSON.

```sql
SELECT o.id, o.total
FROM orders o JOIN users u ON u.id = o.user_id
WHERE u.id = 42;
```

## Watch Out
- Do not confuse it with a spreadsheet: no enforced types, keys or relationships there.
- Do not confuse it with a document store (MongoDB), which is usually flexible about schema.
- Its guarantees shape how you model and query data, so learn them early (PostgreSQL and MySQL are both relational).

## Remember
A relational database is typed tables linked by keys, queried with SQL.

## Script Overview
- **Hook:** "Why does almost every backend store data in tables?"
  - Show: face-to-camera, then the users/orders diagram
- **Point 1:** "Each table is one kind of thing. Rows are records, columns are typed fields."
  - Show: highlight a row and a column in the diagram
- **Point 2:** "Tables link through keys. An order stores a user id, not a copy of the user."
  - Show: draw the arrow from orders.user_id to users.id
- **Point 3:** "SQL is declarative. You say what you want, the engine decides how."
  - Show: the SELECT ... JOIN query in the code block
- **Example:** "One route runs one join and returns JSON."
  - Show: terminal running the query with its result rows
- **Takeaway:** "A relational database is typed tables linked by keys, queried with SQL."
  - Show: text overlay of the Remember line
