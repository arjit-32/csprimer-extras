# Relational Database — Why Do Databases Use Tables?

- **Series:** Core CS → DBMS (#1)
- **Why it matters:** Understand relational databases.

## Overview
A relational database stores data as tables of typed rows and columns, linked by shared key values and queried with SQL. The database enforces the rules, instead of every app parsing its own files. The model comes from Codd (1970).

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

## Example
`GET /users/42/orders` runs one query, and the route returns the rows as JSON.

```sql
SELECT o.id, o.total
FROM orders o JOIN users u ON u.id = o.user_id
WHERE u.id = 42;
```

## Watch Out
- A spreadsheet has no enforced types, keys or relationships. A relational database does.
- A document store (MongoDB) nests related data in one document. A relational database splits it across tables and joins at query time.

## Key Takeaways
- Data lives in typed tables, one per kind of thing.
- Keys link tables, and joins combine them at query time.
- The database enforces the rules, not each app.

## Remember
A relational database is typed tables linked by keys, queried with SQL.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Open textbook chapter on the relational data model (tables, rows, keys)](https://opentextbc.ca/dbdesign01/chapter/chapter-7-the-relational-data-model/) · credit: Database Design (BCcampus Open Textbook)
- [Cornell: tables, columns and rows in a relational database](https://cvw.cac.cornell.edu/RelationalDBs/intro/tables-columns-rows) · credit: Cornell Virtual Workshop
