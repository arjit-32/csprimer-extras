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
- Postgres supports transactional DDL, so a failure can roll back cleanly; MySQL DDL commits implicitly, so a failure can leave a half-applied schema.
- Some ALTERs lock the table and block traffic.
- Safer approach: small migrations, expand and contract, backups and a tested rollback plan.

## Example
```sql
ALTER TABLE users ADD COLUMN full_name text;  -- 1 expand (nullable)
-- 2 backfill in small batches
-- 3 deploy code that uses full_name
-- 4 drop the old column in a later release
```

## Watch Out
- Table locks can cause production downtime.
- Schema drift between environments and failed deploys that can't roll back are common.

## Key Takeaways
- Migrations are not always all-or-nothing.
- Expand, backfill, deploy, then contract.
- Assume any step can fail and plan the rollback.

## Remember
Make migrations small and backward-compatible, and assume any step can fail.
