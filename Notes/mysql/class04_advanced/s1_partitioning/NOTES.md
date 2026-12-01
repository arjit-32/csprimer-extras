# Partitioning (know it exists)

## 1. What
Split one logical table into physical partitions by a rule (`RANGE`, `LIST`, `HASH`, `KEY`). Queries that filter on the partition column read only the matching partitions (**pruning**).

## 2. When it pays
- Huge time-series tables (logs, events) where you drop whole old periods: `ALTER TABLE ... DROP PARTITION` is instant versus a giant `DELETE`.
- It is **not** an automatic speed-up: a good index usually helps more.

## Gotchas
- Every `PRIMARY KEY` / `UNIQUE` key must include the partition column.
- Partitioned InnoDB tables **cannot have foreign keys**.
- Add a `MAXVALUE` partition or inserts beyond the last range fail.
- Check `EXPLAIN` (`partitions` column) to confirm pruning.
