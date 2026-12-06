# The Transaction Didn't Protect Us

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#47)
- **Why it matters:** Wrapping code in BEGIN/COMMIT gives atomicity, but not automatic protection from concurrent races.

## Overview
A transaction makes a group of statements all-or-nothing, but that is not the same as protection from concurrent requests. Isolation depends on the level.

## How It Works
- **Misconception:** Putting it in a transaction makes it safe from other requests.
- **Reality:** Postgres defaults to READ COMMITTED, so each statement sees data committed by others and a read-then-write can still lose updates.
- Fixes: lock the row with `SELECT ... FOR UPDATE`, use an atomic UPDATE, or use SERIALIZABLE and retry on serialization failures.
- Default isolation differs by database (for example MySQL InnoDB defaults to REPEATABLE READ).

## Example
```sql
BEGIN;
SELECT balance FROM accounts WHERE id = 1 FOR UPDATE; -- locks the row
UPDATE accounts SET balance = balance - 50 WHERE id = 1;
COMMIT;
-- without FOR UPDATE, two transactions can both read 100
```
FOR UPDATE locks the row until commit; a second transaction waits, then sees the new balance.

## Watch Out
- Overdrafts and oversells can happen even when everything ran "in a transaction".
- Atomicity and isolation are different guarantees.
- SERIALIZABLE requires retry logic.

## Remember
Transactions give atomicity; concurrency safety needs locks or a strict isolation level.

## Script Overview
- **Hook:** "It was in a transaction, and we still overdrew the account."
  - Show: Face to camera, overlay: 'Balance: -50'.
- **Point 1:** "Transactions are all-or-nothing, not automatically isolated."
  - Show: Text overlay: 'Atomicity is not isolation'.
- **Point 2:** "READ COMMITTED lets a read-then-write lose updates."
  - Show: Overlay: two transactions both reading 100.
- **Point 3:** "Use FOR UPDATE, an atomic UPDATE, or SERIALIZABLE with retries."
  - Show: Text overlay listing the three fixes.
- **Example:** "SELECT ... FOR UPDATE before debiting the balance."
  - Show: The Example SQL with FOR UPDATE highlighted.
- **Takeaway:** "Transactions give atomicity. Concurrency safety needs locks or stricter isolation."
  - Show: Remember line as text overlay.
