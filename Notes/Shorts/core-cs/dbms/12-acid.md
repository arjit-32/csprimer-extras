# ACID — The Four Rules of Database Transactions

- **Series:** Core CS → DBMS (#12)
- **Why it matters:** Understand transaction guarantees.

## Overview
ACID is the set of four guarantees a transactional database gives: Atomicity, Consistency, Isolation, Durability. Together they make concurrent, crash-prone systems safe to build money-like logic on.

## How It Works
- Atomicity: all statements apply, or none do (typically via an undo/rollback log).
- Consistency: a transaction moves the database from one valid state to another, with constraints (PK, FK, CHECK) holding. The database enforces declared rules; your app defines business rules.
- Isolation: concurrent transactions don't see each other's half-done work. Strictness depends on the isolation level.
- Durability: committed data survives a crash (typically via a write-ahead log flushed to disk before commit is acknowledged).

## Example
- `POST /checkout` deducts stock, creates an order and records payment in one transaction.
- Crash mid-way: atomicity rolls it back.
- `CHECK (stock >= 0)` violation aborts it: consistency.
- Two buyers at once: isolation stops them corrupting each other.
- After `COMMIT` returns, a restart won't lose the order: durability.

## Watch Out
- ACID consistency means valid data under constraints. CAP consistency means all nodes return the same latest value. They are different concepts.
- ACID isolation is not full serializability unless you pick that level.

## Remember
ACID: all-or-nothing, valid, separate, and permanent.

## Script Overview
- **Hook:** "What does a database actually promise when it says ACID?"
  - Show: face-to-camera, the four letters as text overlay
- **Point 1:** "Atomicity is all or nothing. Consistency means constraints always hold."
  - Show: text overlay: A and C highlighted
- **Point 2:** "Isolation: concurrent transactions don't see each other's half-done work."
  - Show: text overlay: I highlighted, two transactions side by side
- **Point 3:** "Durability: committed data survives a crash."
  - Show: text overlay: D highlighted, a restart icon
- **Example:** "A checkout touches stock, order and payment, and each letter protects it."
  - Show: the five-step checkout list from the Example section
- **Takeaway:** "ACID: all-or-nothing, valid, separate, and permanent."
  - Show: text overlay of the Remember line
