# Denormalization — Why Would Anyone Duplicate Data on Purpose?

- **Series:** Core CS → DBMS (#6)
- **Why it matters:** Understand performance and design trade-offs.

## Overview
Denormalization deliberately stores redundant data to make reads cheaper. Joins and aggregations cost CPU and I/O at scale, and precomputing or copying data avoids them. You trade write complexity and risk of inconsistency for read speed.

## How It Works
- Copy a field into another table (e.g. `orders.customer_name`).
- Store a computed value (`posts.comment_count`, `orders.total`).
- Use summary tables or materialized views refreshed on a schedule.
- Cost: every write must keep the copies in sync (app code, triggers, or jobs), or data drifts.

## Example
A feed shows each post with its comment count. Normalized means `COUNT(*)` over `comments` on every request. Denormalized means a `comment_count` column incremented in the same transaction as the insert, so reads are a plain column fetch.

```sql
BEGIN;
INSERT INTO comments (post_id, body) VALUES (1, 'hi');
UPDATE posts SET comment_count = comment_count + 1 WHERE id = 1;
COMMIT;
```

## Watch Out
- It is a deliberate step from a normalized schema, taken after measuring a real read bottleneck. A schema never normalized is just accidental duplication.
- Writes must never forget to update the copies, or the counts drift.

## Remember
Normalize first, denormalize only when measured reads justify the write cost.

## Script Overview
- **Hook:** "Why would anyone duplicate data on purpose?"
  - Show: face-to-camera, a slow COUNT(*) query on screen
- **Point 1:** "Joins and counts get expensive at scale, so precompute reads."
  - Show: terminal: EXPLAIN ANALYZE of a COUNT over comments
- **Point 2:** "The cost: every write must keep the copies in sync."
  - Show: text overlay: write now touches two places
- **Point 3:** "Do it only after measuring a real read bottleneck."
  - Show: text overlay: measure, then denormalize
- **Example:** "A comment_count column, incremented in the same transaction as the insert."
  - Show: the BEGIN ... COMMIT code block
- **Takeaway:** "Normalize first, denormalize only when measured reads justify the write cost."
  - Show: text overlay of the Remember line
