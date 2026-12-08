# Partitioning — Why Split One Huge Table?

- **Series:** Core CS → DBMS (#22)
- **Why it matters:** Understand database scalability.

## Overview
Partitioning splits one large logical table into smaller physical pieces, usually within one server. You still query one table name and the database decides which partitions to touch. Indexes stay smaller, and deleting old data is cheap.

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
- Choose a partition key and method: **range** (by month), **list** (by region), or **hash** (even spread).
- Each row lives in the partition its key maps to.
- Queries that filter on the key skip irrelevant partitions (partition pruning). Others scan all partitions.
- Dropping old data becomes `DROP` or `DETACH` on a partition, not a huge `DELETE`.

## Example
```sql
CREATE TABLE events (id bigint, created_at timestamptz, data jsonb)
  PARTITION BY RANGE (created_at);
CREATE TABLE events_2026_12 PARTITION OF events
  FOR VALUES FROM ('2026-12-01') TO ('2027-01-01');
```

## Watch Out
- Not sharding: partitioning splits a table inside one server, sharding spreads data across servers.
- It helps only if queries filter on the partition key.

## Key Takeaways
- One logical table, many physical pieces on one server.
- Filter on the key so the planner prunes partitions.
- Old data drops instantly.

## Remember
Partitioning splits one big table into smaller pieces on the same server, so filter on the key to benefit.
