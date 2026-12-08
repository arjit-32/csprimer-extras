# The Connection Pool Ran Out

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#42)
- **Why it matters:** Database connections are limited and expensive. Leaking or hogging them hangs the whole app.

## Overview
Opening a database connection is slow, and databases cap them. A pool keeps a fixed set open and lends them out, so leaking or hogging connections hangs everything.

## Diagram
```text
 Requests --> [ Pool: 10 connections ] --> Database (max 100)
                  |  all busy?
                  v
             waiting queue (requests hang)
 pool size x app instances must stay under the database limit
```
*When the pool is drained, new requests wait instead of failing loudly.*

## How It Works
- Databases cap connections (Postgres defaults to 100) and opening them is slow.
- When all pooled connections are in use, new requests queue up.
- Forgetting to release, or holding a connection during slow non-database work, drains the pool.
- Pool size times app instances must stay under the database max.

## Example
```js
const client = await pool.connect();
try {
  await client.query('SELECT ...');
} finally {
  client.release();   // forget this and the pool slowly drains
}
// one-off queries: await pool.query('SELECT ...') releases for you
```

## Watch Out
- Symptoms: requests hanging with no errors, then connection timeouts.
- "Too many connections" often appears right after scaling out instances.

## Key Takeaways
- Connections are scarce, so pool them.
- Always release in `finally`.
- Pool size times instances must fit under the database limit.

## Remember
Release in finally, and size the pool against the database limit across all instances.
