# Sharding — Why Isn't One Database Enough?

- **Series:** Core CS → DBMS (#23)
- **Why it matters:** Understand distributed database architecture.

## Overview
Sharding splits data horizontally across multiple database servers (shards), each holding a subset of rows. One server has limits on storage, memory and write throughput. Replication scales reads but every replica holds all data and writes still hit one primary; sharding scales writes and data size.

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
- The application or a routing layer sends each query to the right shard.
- Queries with the shard key hit one shard; without it they fan out to all shards (scatter-gather).
- Costs: cross-shard joins and transactions are hard, rebalancing is painful, and a bad key creates hot shards.

## Example
```js
const shards = [pool0, pool1, pool2, pool3];
const shardFor = (userId) => shards[userId % shards.length];
app.get('/users/:id', (req, res) =>
  shardFor(Number(req.params.id)).query('SELECT ...', [req.params.id]));
```
Pick the pool by user id. Plain modulo remaps most keys when a shard is added; real systems use consistent hashing or lookup tables.

## Watch Out
- Partitioning splits a table inside one server; replication copies the same data; sharding puts different data on different servers. They are often combined (each shard replicated).
- It is a last-resort step with big complexity costs. Try indexing, caching, replicas and partitioning first.

## Remember
Sharding puts different rows on different servers to scale writes and size, at a high complexity cost.

## Script Overview
- **Hook:** "Replicas scale reads. What happens when writes outgrow one server?"
  - Show: Face-to-camera, then the diagram appearing.
- **Point 1:** "Sharding splits rows across servers using a shard key."
  - Show: Diagram: highlight the four shards.
- **Point 2:** "A query with the key hits one shard. Without it, all of them."
  - Show: Diagram: trace the router to Shard 2, then fan out to all.
- **Point 3:** "The costs: cross-shard joins, rebalancing and hot shards."
  - Show: Text overlay: three bullet costs.
- **Example:** "A Node function picks a pool by user id modulo shard count."
  - Show: JS block from the Example in the editor.
- **Takeaway:** "Sharding scales writes and size at high cost, so try everything else first."
  - Show: Face-to-camera with the Remember line as text overlay.
