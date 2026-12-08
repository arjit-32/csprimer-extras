# ACID — The Four Rules of Database Transactions

- **Series:** Core CS → DBMS (#12)
- **Why it matters:** Understand transaction guarantees.

## Overview
ACID is the four guarantees a transactional database gives: Atomicity, Consistency, Isolation, Durability. Together they make concurrent, crash-prone systems safe to build money-like logic on.

## How It Works
- Atomicity: all statements apply, or none do.
- Consistency: constraints (PK, FK, CHECK) hold before and after. The database enforces declared rules, and your app defines business rules.
- Isolation: concurrent transactions don't see each other's half-done work. Strictness depends on the isolation level.
- Durability: once `COMMIT` returns, data survives a crash (typically via a write-ahead log flushed to disk).

## Example
`POST /checkout` deducts stock, creates an order and records payment in one transaction.
- Crash mid-way: atomicity rolls it back.
- `CHECK (stock >= 0)` fails: consistency aborts it.
- After `COMMIT`: durability keeps the order across a restart.

## Watch Out
- ACID consistency means valid data under constraints. CAP consistency means all nodes return the latest value. Different concepts.
- ACID isolation is not full serializability unless you pick that level.

## Key Takeaways
- ACID: all-or-nothing, valid, separate, permanent.
- It protects data from crashes and concurrency.
- Isolation strength is a setting you choose.

## Remember
ACID: all-or-nothing, valid, separate, and permanent.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [freeCodeCamp: ACID databases explained](https://www.freecodecamp.org/news/acid-databases-explained/) · credit: freeCodeCamp
- [IBM: ACID properties of transactions](https://www.ibm.com/docs/SSGMCP_5.4.0/product-overview/acid.html) · credit: IBM
