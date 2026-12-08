# Transaction Anomalies — Three Ways Transactions Can See Inconsistent Data

- **Series:** Core CS → DBMS (#16)
- **Why it matters:** Understand dirty reads, non-repeatable reads and phantom reads.

## Overview
Anomalies are the inconsistent results concurrent transactions can see when isolation is weak. Isolation levels are defined by which anomalies they allow.

## How It Works
- **Dirty read:** you read another transaction's uncommitted data; if it rolls back, you read something that never existed.
- **Non-repeatable read:** you read the same row twice and get different values, because another transaction committed an update in between.
- **Phantom read:** the same conditional query returns different sets of rows, because another transaction inserted or deleted matching rows.
- Other anomalies exist too (lost update, write skew), which is why stricter levels matter.

## Example
```sql
-- Tx A                          -- Tx B
SELECT COUNT(*) FROM orders;
                                 INSERT INTO orders ...; COMMIT;
SELECT COUNT(*) FROM orders;     -- different count: phantom
```
A report runs a count and a sum in one transaction; an insert between them makes them disagree, unless the level gives a stable snapshot.

## Watch Out
- Non-repeatable: an existing row changed. Phantom: rows appeared or disappeared from the result set.
- These explain odd bugs: totals that do not add up, reports that disagree within one request, checks that pass and then become false.

## Remember
Dirty: uncommitted data. Non-repeatable: a row changed. Phantom: the row set changed.

## Script Overview
- **Hook:** "Three ways your transaction can see data that does not add up."
  - Show: Face-to-camera, then three words on screen: dirty, non-repeatable, phantom.
- **Point 1:** "Dirty read: you see uncommitted data that may vanish."
  - Show: Text overlay: Tx B writes, Tx A reads, Tx B rolls back.
- **Point 2:** "Non-repeatable read: same row, different value the second time."
  - Show: Text overlay: one row, value 10 then 20.
- **Point 3:** "Phantom read: same query, a different set of rows."
  - Show: Text overlay: result list gaining a new row.
- **Example:** "A count, another transaction's insert, then a different count."
  - Show: Code block from the Example with the two COUNT lines highlighted.
- **Takeaway:** "Dirty, uncommitted. Non-repeatable, row changed. Phantom, row set changed."
  - Show: Face-to-camera with the three definitions as text overlay.
