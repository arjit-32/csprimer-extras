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
- A **primary** accepts writes and records them in a log (PostgreSQL: WAL; MySQL: binlog).
- **Replicas** receive the log and apply the same changes.
- Reads can go to replicas; writes go to the primary.
- **Synchronous** replication waits for a replica to confirm: safer, slower. **Asynchronous** doesn't wait: faster, but replicas lag and a crash can lose recent writes.

## Example
```js
const writeDb = new Pool({ host: PRIMARY });
const readDb  = new Pool({ host: REPLICA });
app.get('/products', (req, res) => readDb.query('SELECT ...'));
app.post('/orders',  (req, res) => writeDb.query('INSERT ...'));
```

## Watch Out
- Not a backup: a replica mirrors changes live, including a bad `DELETE`.
- Not sharding: sharding splits data across servers, replication copies the same data.

## Key Takeaways
- Replication copies data for availability and read scaling.
- Writes go to the primary, reads can go to replicas.
- A replica is not a backup.

## Remember
Replication copies data to other servers for availability and read scaling, and writes go to one place.
