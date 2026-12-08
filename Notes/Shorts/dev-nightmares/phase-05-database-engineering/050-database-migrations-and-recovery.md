# The Migration Failed Halfway Through

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#50)
- **Why it matters:** Schema changes touch live data. A failed or blocking migration can cause downtime and leave the schema inconsistent.

## Overview
Schema changes touch live data, and a migration does not always run all-or-nothing. A failed or blocking migration can cause downtime or leave the schema half-applied.

## Diagram
```text
 1 Expand    ADD COLUMN full_name (nullable)
      |
 2 Backfill  fill full_name in small batches
      |
 3 Deploy    code reads and writes full_name
      |
 4 Contract  drop the old column in a later release
```
*Each step is small, backward-compatible and safe to stop after.*

## How It Works
- **Misconception:** A migration either fully runs or doesn't happen at all.
- **Reality:** It depends on the database. Postgres supports transactional DDL, so a failure can roll back cleanly; MySQL DDL commits implicitly, so a failure can leave a half-applied schema.
- Some ALTERs lock the table and block traffic.
- Safer approach: small migrations, expand and contract, plus backups and tested rollback plans.

## Example
```sql
-- Step 1 (expand): add nullable column, no lock-heavy rewrite
ALTER TABLE users ADD COLUMN full_name text;
-- Step 2: backfill in small batches
-- Step 3: deploy code that uses full_name
-- Step 4 (contract): drop old column in a later release
```
Expand backward-compatibly, backfill in batches, deploy code, then remove the old column once nothing uses it.

## Watch Out
- Table locks can cause production downtime.
- Schema drift between environments and failed deploys that can't roll back are common.
- Assume any step can fail.

## Remember
Make migrations small and backward-compatible, and assume any step can fail.

## Script Overview
- **Hook:** "The migration died halfway, and the schema was stuck."
  - Show: Terminal showing a failed migration error.
- **Point 1:** "Postgres can roll back DDL; MySQL DDL commits implicitly."
  - Show: Text overlay comparing the two databases.
- **Point 2:** "Some ALTERs lock the table and block live traffic."
  - Show: Overlay: 'Table locked: requests waiting'.
- **Point 3:** "Expand, backfill in batches, deploy, then contract."
  - Show: The Diagram: the four steps.
- **Example:** "Add a nullable full_name, backfill, switch code, drop the old column later."
  - Show: The Example SQL steps, one at a time.
- **Takeaway:** "Make migrations small and backward-compatible, and assume any step can fail."
  - Show: Remember line as text overlay.
