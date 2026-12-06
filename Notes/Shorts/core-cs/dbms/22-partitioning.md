# Partitioning — Why Split One Huge Table?

- **Series:** Core CS → DBMS (#22)
- **Why it matters:** Understand database scalability.

## Overview
Partitioning splits one large logical table into smaller physical pieces, usually within a single database server. You still query one table name and the database decides which partitions to touch. It keeps indexes smaller, speeds queries that hit one partition, and makes deleting old data cheap.

## Diagram
```text
        SELECT ... WHERE created_at >= '2026-12-01'
                          |
                          v
                 +-----------------+
                 | events (logical)|
                 +--------+--------+
          pruned          |          scanned
   +----------------+  +--+-------------+
   | events_2026_10 |  | events_2026_12 |
   | events_2026_11 |  +----------------+
   +----------------+   (same server)
```
*One logical table, many physical partitions; the planner skips partitions the key filter rules out.*

## How It Works
- Choose a **partition key** and method: **range** (e.g. by month), **list** (e.g. by region), or **hash** (even spread).
- Each row is stored in the partition its key maps to.
- If the query filters on the partition key, the planner skips irrelevant partitions (**partition pruning**).
- Dropping old data becomes `DROP` or `DETACH` on a partition instead of a huge `DELETE`.
- Queries without a key filter must scan all partitions.

## Example
```sql
CREATE TABLE events (id bigint, created_at timestamptz, data jsonb)
  PARTITION BY RANGE (created_at);
CREATE TABLE events_2026_12 PARTITION OF events
  FOR VALUES FROM ('2026-12-01') TO ('2027-01-01');
```
An events table grows daily and the dashboard queries only the last 7 days: monthly partitions keep queries fast and old months drop instantly.

## Watch Out
- Not sharding: partitioning splits a table inside one server; sharding spreads data across servers. Some tools use "partition" for both.
- It is a common fix for tables with hundreds of millions of rows (logs, events, time series), but only helps with the right key.

## Remember
Partitioning splits one big table into smaller pieces on the same server, so filter on the key to benefit.

## Script Overview
- **Hook:** "Your events table has 500 million rows. Do you scan them all?"
  - Show: Face-to-camera, then a row-count text overlay.
- **Point 1:** "Partitioning splits one logical table into physical pieces by a key."
  - Show: Diagram: highlight the logical box and the partitions below it.
- **Point 2:** "Filter on the key and the planner skips the other partitions."
  - Show: Diagram: mark the pruned and scanned groups.
- **Point 3:** "Dropping an old partition beats a giant DELETE."
  - Show: Text overlay: DROP TABLE events_2026_10 vs DELETE ... WHERE.
- **Example:** "Range-partition events by month; the dashboard touches only recent months."
  - Show: SQL block from the Example in the editor.
- **Takeaway:** "Split one table on the same server, and filter on the key."
  - Show: Face-to-camera with the Remember line as text overlay.
