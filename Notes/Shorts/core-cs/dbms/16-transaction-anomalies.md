# Transaction Anomalies — Three Ways Transactions Can See Inconsistent Data

- **Series:** Core CS → DBMS (#16)
- **Why it matters:** Understand dirty reads, non-repeatable reads and phantom reads.

## Overview
Anomalies are the inconsistent results concurrent transactions can see when isolation is weak. Isolation levels are defined by which anomalies they allow.

## How It Works
- **Dirty read:** you read another transaction's uncommitted data. If it rolls back, you read something that never existed.
- **Non-repeatable read:** you read the same row twice and get different values, because another transaction committed an update in between.
- **Phantom read:** the same conditional query returns a different set of rows, because another transaction inserted or deleted matching rows.
- Others exist too (lost update, write skew).

## Example
```sql
-- Tx A                          -- Tx B
SELECT COUNT(*) FROM orders;
                                 INSERT INTO orders ...; COMMIT;
SELECT COUNT(*) FROM orders;     -- different count: phantom
```

## Watch Out
- Non-repeatable: an existing row changed. Phantom: rows appeared or disappeared.
- They explain reports that disagree within one request, and checks that pass and then become false.

## Key Takeaways
- Dirty, non-repeatable and phantom reads are the classic anomalies.
- Each isolation level allows some and blocks others.
- A stable snapshot prevents most surprises inside one transaction.

## Remember
Dirty: uncommitted data. Non-repeatable: a row changed. Phantom: the row set changed.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Microsoft ODBC docs: isolation levels vs dirty, non-repeatable and phantom reads (table)](https://msdn.microsoft.com/en-us/library/ms709374(v=vs.85).aspx) · credit: Microsoft
- [PostgreSQL manual: transaction isolation (older version) with the phenomena table](https://www.postgresql.org/docs/8/transaction-iso.html) · credit: PostgreSQL Global Development Group
