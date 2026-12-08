# Isolation — Why Can Two Queries See Different Data?

- **Series:** Core CS → DBMS (#14)
- **Why it matters:** Understand concurrent transaction behavior.

## Overview
Isolation is the "I" in ACID. It controls how much a running transaction can see of changes made by other concurrent transactions. Perfect isolation is expensive, so databases let you choose how strict to be.

## How It Works
- Many transactions run at once, reading and writing the same tables.
- The database uses locks or versioned snapshots (see MVCC) to hide in-progress work.
- Without isolation, you could read another transaction's half-finished, uncommitted changes.
- Strictness is set by the isolation level: stricter means fewer surprises but more waiting or aborted transactions.

## Example
- Request A starts a transaction and reads a product's stock: 1.
- Request B buys the last item and commits.
- Request A reads again, or acts on its first read. Whether it sees 0 or 1 depends on the isolation level.

## Watch Out
- Atomicity is one transaction, all or nothing. Isolation is how several transactions see each other.
- Overselling stock and wrong totals often appear only under real concurrent traffic, not in testing.

## Key Takeaways
- Isolation controls what concurrent transactions see of each other.
- Stricter isolation costs concurrency.
- Concurrency bugs hide until real traffic.

## Remember
Isolation decides what concurrent transactions are allowed to see of each other's work.
