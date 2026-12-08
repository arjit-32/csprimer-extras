# Normalization — Why Do Databases Split Data Into Tables?

- **Series:** Core CS → DBMS (#5)
- **Why it matters:** Understand duplication and data anomalies.

## Overview
Normalization organizes tables so each fact is stored once. It removes redundancy and the anomalies it causes: update (changed in one place, stale elsewhere), insert (can't record a fact without an unrelated one), and delete (deleting one fact loses another).

## Diagram
```text
BEFORE (email repeated)        AFTER (each fact once)

orders                         customers
+----+---------+-------+       +----+------+---------+
| id | email   | total |       | id | name | email   |
+----+---------+-------+       +----+------+---------+
| 1  | a@x.com |  10   |       | 5  | Asha | a@x.com |
| 2  | a@x.com |  25   |       +----+------+---------+
| 3  | a@x.com |  40   |            ^
+----+---------+-------+            | customer_id (FK)
 change email: 3 rows         orders(id, customer_id, total)
                              change email: 1 row
```
*Moving repeated customer data into its own table leaves one place to update.*

## How It Works
- 1NF: each column holds one atomic value, no lists or repeating groups.
- 2NF: in 1NF, and every non-key column depends on the whole key.
- 3NF: in 2NF, and non-key columns depend only on the key, not on other non-key columns.
- Rule of thumb: "the key, the whole key, and nothing but the key."

## Example
An `orders` table stores `customer_email` on every row. A change hits 50 rows and a missed row goes stale. Fix: a `customers` table, with `orders.customer_id` as a foreign key.

```sql
-- before: orders(id, customer_name, customer_email, total)
-- after:  customers(id, name, email)
--         orders(id, customer_id, total)
```

## Watch Out
- Normalization removes duplication for integrity. Denormalization adds it back for read speed.
- Skipping it causes the "why is this value different in two places?" bugs.

## Key Takeaways
- Store each fact once.
- Split repeated data into its own table and link with a foreign key.
- Normal forms are the key, the whole key, and nothing but the key.

## Remember
Store each fact once, then link to it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Open textbook chapter on normalization (dependency diagrams, partial and transitive)](https://opentextbc.ca/dbdesign01/chapter/chapter-12-normalization) · credit: Database Design (BCcampus Open Textbook)
- [Red Gate: 1NF, 2NF and 3NF walkthrough](https://www.red-gate.com/blog/normalization-1nf-2nf-3nf/) · credit: Red Gate
