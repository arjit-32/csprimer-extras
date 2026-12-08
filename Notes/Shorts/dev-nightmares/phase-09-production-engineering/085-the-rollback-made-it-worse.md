# The Rollback Made It Worse

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#85)
- **Why it matters:** Rolling back code is easy; rolling back data and schema changes often isn't.

## Overview
Rolling back code is easy; rolling back data and schema changes often isn't. A "quick rollback" can turn a partial outage into a full one.

## Diagram
```text
release N   : ADD COLUMN full_name      (old + new code both work)
release N+1 : code uses full_name, backfill data
release N+2 : DROP COLUMN name          (nothing uses it any more)

 bad: drop + new code in ONE release
   rollback --> old code --> SELECT name --> column missing --> errors
```
*Expand, migrate, then contract so every step can be rolled back.*

## How It Works
- A code rollback reverts only code. A destructive migration (dropped column, changed type, rewritten data) stays, and old code can crash on it.
- Use expand/contract: add new structure, deploy code supporting both, migrate data, remove the old structure much later.
- Also: feature flags, canary releases, and sometimes rolling forward with a fix is safer.

## Example
```sql
-- release N: expand (safe for old and new code)
ALTER TABLE users ADD COLUMN full_name text;
-- release N+2, once nothing uses name: contract
ALTER TABLE users DROP COLUMN name;
```
- Dropping `name` in the same release as the new code leaves rolled-back code hitting a missing column.

## Watch Out
- Old code often can't read migrated data.
- Never ship a destructive migration in the same release as the code that needs it.

## Key Takeaways
- Rollback reverts code, not data.
- Expand, migrate, contract.
- Make every release safe to roll back.

## Remember
Make every release safe to roll back, especially the database part.
