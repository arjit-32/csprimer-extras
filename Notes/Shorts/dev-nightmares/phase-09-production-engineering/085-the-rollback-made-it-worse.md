# The Rollback Made It Worse

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#85)
- **Why it matters:** Rolling back code is easy; rolling back data and schema changes often isn't.

## Overview
Rolling back code is easy; rolling back data and schema changes often isn't. A "quick rollback" can turn a partial outage into a full one.

## Diagram
```text
release N   : ADD COLUMN full_name      (old + new code both work)
release N+1 : code writes/reads full_name, backfill data
release N+2 : DROP COLUMN name          (nothing uses it any more)

 bad: drop + new code in ONE release
   rollback --> old code --> SELECT name --> column missing --> errors
```
*Expand, migrate, then contract so every step can be rolled back.*

## How It Works
- Misconception: if a release goes wrong, redeploy the previous version.
- Reality: a code rollback reverts only code. A destructive or incompatible migration (dropped column, changed type, rewritten data) stays, and the old code can crash on it.
- Use expand/contract: add new columns or tables, deploy code supporting both, migrate data, remove the old structure much later.
- Also: backward-compatible migrations, feature flags, canary releases, and sometimes rolling forward with a quick fix is safer.
- Rehearse rollbacks and keep tested backups.

## Example
```sql
-- release N: expand (safe for old and new code)
ALTER TABLE users ADD COLUMN full_name text;

-- release N+2, after all code uses full_name: contract
ALTER TABLE users DROP COLUMN name;
```
Adding a nullable column leaves rollback safe; dropping `name` waits until nothing uses it. Dropping it in the same release would leave rolled-back code hitting a missing column.

## Watch Out
- Old code often can't read migrated data.
- Don't ship destructive migrations in the same release as the code that needs them.

## Remember
Make every release safe to roll back, especially the database part.

## Script Overview
- **Hook:** "The deploy failed, so we rolled back, and then everything broke."
  - Show: Face-to-camera with a terminal showing a column-not-found error.
- **Point 1:** "Rollback reverts the code, not the migration."
  - Show: Text overlay: "Code: reverted. Database: unchanged."
- **Point 2:** "The new release dropped a column the old code still needs."
  - Show: The Diagram: the "bad" path at the bottom ending in missing column.
- **Point 3:** "Add first, deploy, remove much later; feature flags and canaries help too."
  - Show: Diagram: the three-release expand and contract timeline.
- **Example:** "Expand with `ADD COLUMN`, then contract with `DROP COLUMN` releases later."
  - Show: The SQL block in Example; highlight the release N and N+2 comments.
- **Takeaway:** "Code rolls back easily, data doesn't; plan before you ship."
  - Show: Face-to-camera with the Remember line as a text overlay.
