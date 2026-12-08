# My Check-Then-Update Wasn't Atomic

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#33)
- **Why it matters:** Time-of-check to time-of-use gaps are a classic source of oversells, duplicate signups and bypassed limits.

## Overview
Checking a condition and then updating leaves a gap in which another request can change the state. This is time-of-check to time-of-use (TOCTOU). The fix is to make check and update one atomic operation.

## How It Works
- Between the check and the update, another request can change the state.
- Put the check in the write itself: a conditional UPDATE, a unique constraint, or a row lock.
- The database locks the row during the statement, so a second request waits and then sees the new stock.
- The affected row count is the outcome: 1 means success, 0 means sold out.

## Example
```sql
-- Racy: SELECT stock, then UPDATE in app code

-- Atomic: the check lives in the WHERE clause
UPDATE items
SET stock = stock - 1
WHERE id = 42 AND stock > 0;
-- rowCount = 0  ->  sold out
```
- Check and update happen in one statement, so there is no gap.

## Watch Out
- Always check the affected row count in app code, or you will not notice a failure.
- Alternatives: a unique constraint (one username per user) or `SELECT ... FOR UPDATE`.

## Key Takeaways
- A check followed by an update has a gap.
- Fold the check into the write itself.
- Read the affected row count to know what happened.

## Remember
Fold the check into the write: conditional UPDATE, unique constraint, or FOR UPDATE.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MITRE CWE-367: TOCTOU race condition (includes a diagram)](https://cwe.mitre.org/data/definitions/367.html) · credit: MITRE
- [thoughtbot: TOCTOU sequence diagrams](https://thoughtbot.com/blog/toctou) · credit: thoughtbot
