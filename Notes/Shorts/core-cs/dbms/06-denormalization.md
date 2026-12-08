# Denormalization — Why Would Anyone Duplicate Data on Purpose?

- **Series:** Core CS → DBMS (#6)
- **Why it matters:** Understand performance and design trade-offs.

## Overview
Denormalization deliberately stores redundant data to make reads cheaper. Joins and aggregations cost CPU and I/O at scale, so copying or precomputing data avoids them. You trade write complexity and inconsistency risk for read speed.

## How It Works
- Copy a field into another table (`orders.customer_name`).
- Store a computed value (`posts.comment_count`).
- Use summary tables or materialized views refreshed on a schedule.
- Cost: every write must keep the copies in sync (app code, triggers or jobs), or the data drifts.

## Example
A feed shows each post with its comment count. Normalized means a `COUNT(*)` over `comments` on every request. Denormalized means a `comment_count` column updated in the same transaction as the insert.

```sql
BEGIN;
INSERT INTO comments (post_id, body) VALUES (1, 'hi');
UPDATE posts SET comment_count = comment_count + 1 WHERE id = 1;
COMMIT;
```

## Watch Out
- Denormalize deliberately, after normalizing and measuring a real read bottleneck. A schema never normalized is just accidental duplication.
- Every write path must update the copies, or the counts drift.

## Key Takeaways
- Denormalization trades write cost and consistency risk for read speed.
- Do it after normalizing, and only for a measured bottleneck.
- Keep copies in sync, ideally in the same transaction.

## Remember
Normalize first, denormalize only when measured reads justify the write cost.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [SolarWinds: normalized vs denormalized schema (students, courses, enrollments)](https://www.solarwinds.com/database-optimization/normalize-vs-denormalize-database) · credit: SolarWinds
- [Built In: normalization vs denormalization with example tables](https://builtin.com/big-data/denormalization) · credit: Built In
