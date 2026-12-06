# My Check-Then-Update Wasn't Atomic

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#33)
- **Why it matters:** Time-of-check to time-of-use gaps are a classic source of oversells, duplicate signups and bypassed limits.

## Overview
Checking a condition and then updating leaves a gap in which another request can change the state. This is time-of-check to time-of-use (TOCTOU). The fix is to make check and update one atomic operation.

## How It Works
- **Misconception:** If I check a condition first, it still holds when I update.
- **Reality:** Between the check and the update, another request can change the state.
- Put the check in the write itself: a conditional UPDATE, a unique constraint, or a row lock.
- The database locks the row during the statement, so a second request waits and then sees the new stock.
- The affected row count tells you the outcome: 1 means success, 0 means sold out.

## Example
```sql
-- Racy: SELECT stock, then UPDATE in app code

-- Atomic: the check lives in the WHERE clause
UPDATE items
SET stock = stock - 1
WHERE id = 42 AND stock > 0;
-- rowCount = 0  ->  sold out
```
Check and update happen in one statement, so there is no gap.

## Watch Out
- Overselling, two users claiming one username, and rate limits bypassed by parallel requests are the usual symptoms.
- Always check the affected row count in application code.
- Alternatives are a unique constraint or `SELECT ... FOR UPDATE`.

## Remember
Fold the check into the write: conditional UPDATE, unique constraint, or SELECT ... FOR UPDATE.

## Script Overview
- **Hook:** "You checked first, then updated. Someone got in between."
  - Show: Face to camera, text overlay: 'Check... gap... use'.
- **Point 1:** "Between the check and the update, another request can change state."
  - Show: Text overlay: 'Time of check, time of use' with a gap drawn between.
- **Point 2:** "Move the check into the write itself with a conditional WHERE."
  - Show: SQL snippet from the Example, WHERE stock > 0 highlighted.
- **Point 3:** "Check the affected row count: zero means you lost."
  - Show: Overlay: 'rowCount = 0 -> sold out'.
- **Example:** "One UPDATE does the check and the write together."
  - Show: The atomic SQL statement in the Example code block.
- **Takeaway:** "Fold the check into the write: conditional UPDATE, unique constraint, or FOR UPDATE."
  - Show: Remember line as text overlay.
