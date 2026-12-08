# Sharding — Why Isn't One Database Enough?

- **Series:** Core CS → DBMS (#23)
- **Why it matters:** Understand distributed database architecture.

## Overview
Sharding splits data horizontally across multiple database servers (shards), each holding a subset of rows. Replication scales reads but every replica holds all data and writes still hit one primary. Sharding scales writes and data size.

## Diagram
```text
         query: user_id = 42
                  |
                  v
        +-------------------+
        | router            |   hash(42) % 4 = 2
        +-------------------+
          |     |     |     |
          v     v     v     v
     +-------+-------+-------+-------+
     |Shard 0|Shard 1|Shard 2|Shard 3|
     | 0,4,8 | 1,5,9 | 2,6,42| 3,7,11|
     +-------+-------+-------+-------+
                        ^
                 only this shard answers
```
*A shard key maps each row to one server; a query without the key must ask every shard.*

## How It Works
- Choose a **shard key** (e.g. `user_id`).
- A rule maps key to shard: hash (`hash(user_id) % N`), range, or lookup table.
- Queries with the key hit one shard. Without it they fan out to all (scatter-gather).
- Costs: cross-shard joins and transactions are hard, rebalancing is painful, and a bad key creates hot shards.

## Example
```js
const shards = [pool0, pool1, pool2, pool3];
const shardFor = (userId) => shards[userId % shards.length];
app.get('/users/:id', (req, res) =>
  shardFor(Number(req.params.id)).query('SELECT ...', [req.params.id]));
```
Plain modulo remaps most keys when a shard is added. Real systems use consistent hashing or lookup tables.

## Watch Out
- Partitioning splits a table inside one server, replication copies the same data, sharding puts different data on different servers. Often combined.
- Last resort: try indexing, caching, replicas and partitioning first.

## Key Takeaways
- Sharding spreads rows across servers to scale writes and size.
- The shard key decides everything.
- It carries big complexity costs, so try the simpler fixes first.

## Remember
Sharding puts different rows on different servers to scale writes and size, at a high complexity cost.
