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
- 1NF: each column holds one atomic value, no repeating groups or comma-separated lists.
- 2NF: in 1NF, and every non-key column depends on the whole key (matters for composite keys).
- 3NF: in 2NF, and non-key columns depend only on the key, not on other non-key columns.
- Rule of thumb: "the key, the whole key, and nothing but the key."
- Fix violations by moving data into separate tables linked by foreign keys.

## Example
An `orders` table stores `customer_email` on every row. A customer changes email, the `UPDATE` hits 50 rows, and a missed row is stale. Fix: a `customers` table with `orders.customer_id` as a foreign key. One update, one place.

```sql
-- before: orders(id, customer_name, customer_email, total)
-- after:
-- customers(id, name, email)
-- orders(id, customer_id, total)
```

## Watch Out
- Commonly confused with denormalization: normalization removes duplication for integrity, denormalization adds it back for read speed.
- Skipping it causes the "why is this value different in two places?" class of bugs.

## Remember
Store each fact once, then link to it.

## Script Overview
- **Hook:** "Why does the same customer email show two different values?"
  - Show: face-to-camera, two rows with different emails on screen
- **Point 1:** "Duplicated facts cause update, insert and delete anomalies."
  - Show: the BEFORE side of the diagram with one stale row highlighted
- **Point 2:** "1NF, 2NF, 3NF: the key, the whole key, nothing but the key."
  - Show: text overlay of the three rules, one at a time
- **Point 3:** "Fix it by splitting into tables and linking with foreign keys."
  - Show: the AFTER side of the diagram
- **Example:** "Move customer details out of orders into a customers table."
  - Show: the before/after schema code block
- **Takeaway:** "Store each fact once, then link to it."
  - Show: text overlay of the Remember line
