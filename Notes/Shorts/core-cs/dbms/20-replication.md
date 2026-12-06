# Replication — Why Do Databases Have Copies?

- **Series:** Core CS → DBMS (#20)
- **Why it matters:** Understand availability and read scaling.

## Overview
Replication keeps copies of the same data on multiple database servers. It gives availability (another server takes over if one dies) and read scaling (spread reads across copies).

## Diagram
```text
 writes                         reads
   |                              |
   v                              v
+---------+   log (WAL/binlog)  +-----------+
| Primary |-------------------->| Replica 1 |
|(leader) |         |           +-----------+
+---------+         |           +-----------+
     ^              +---------->| Replica 2 |
     |                          +-----------+
  failover: promote a replica if the primary dies
```
*The primary ships its log to replicas; writes go to one place, reads can spread out.*

## How It Works
- A **primary** (leader) accepts writes and records them in a log (PostgreSQL: WAL; MySQL: binlog).
- **Replicas** (followers) receive the log and apply the same changes.
- Reads can go to replicas; writes must go to the primary.
- **Synchronous** replication waits for a replica to confirm before commit: safer, slower. **Asynchronous** does not wait: faster, but replicas can lag and a crash can lose recent writes.
- If the primary fails, a replica is promoted (failover).

## Example
```js
const writeDb = new Pool({ host: PRIMARY });
const readDb  = new Pool({ host: REPLICA });
app.get('/products', (req, res) => readDb.query('SELECT ...'));
app.post('/orders',  (req, res) => writeDb.query('INSERT ...'));
```
Two pools: reads go to a replica, writes to the primary.

## Watch Out
- Not a backup: a replica mirrors changes live, including a bad DELETE.
- Not sharding: sharding splits data across servers; replication copies the same data.
- Most production databases are replicated, and it changes how you write read and write code.

## Remember
Replication copies data to other servers for availability and read scaling, and writes go to one place.

## Script Overview
- **Hook:** "Why does your production database exist more than once?"
  - Show: Face-to-camera, then the diagram appearing.
- **Point 1:** "A primary takes writes and ships its log to replicas."
  - Show: Diagram: highlight the Primary and the log arrows.
- **Point 2:** "Replicas serve reads and can be promoted if the primary fails."
  - Show: Diagram: highlight Replicas and the failover line.
- **Point 3:** "Sync is safer but slower. Async is faster but can lose recent writes."
  - Show: Text overlay: Sync vs Async, two short columns.
- **Example:** "Two Node pools: writes to the primary, reads to a replica."
  - Show: Code block from the Example in the editor.
- **Takeaway:** "Replication gives availability and read scaling. Writes go to one place."
  - Show: Face-to-camera with the Remember line as text overlay.
