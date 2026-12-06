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
- **Misconception:** Each request can just open its own database connection.
- **Reality:** Databases cap connections (Postgres defaults to 100), and opening them is slow.
- When all pooled connections are in use, new requests wait in a queue.
- Forgetting to release a connection, or holding one during slow work, drains the pool.
- Pool size times number of app instances must stay under the database's max connections.

## Example
```js
const client = await pool.connect();
try {
  await client.query('SELECT ...');
} finally {
  client.release();   // forget this and the pool slowly drains
}
// simpler for one-off queries: await pool.query('SELECT ...')
```
`finally` guarantees release even if the query throws; `pool.query` borrows and releases automatically.

## Watch Out
- Symptoms are requests hanging with no errors and connection timeouts.
- "Too many connections" errors often appear after scaling out instances.
- Don't hold a connection during slow non-database work.

## Remember
Always release connections in finally, and size the pool against the database limit across all instances.

## Script Overview
- **Hook:** "Requests hung, there were no errors, and the database looked fine."
  - Show: Face to camera, overlay of a spinner.
- **Point 1:** "Databases cap connections, so apps share a pool."
  - Show: Diagram: the pool between requests and database.
- **Point 2:** "A forgotten release slowly drains the pool until everything waits."
  - Show: Diagram: the waiting queue below the pool.
- **Point 3:** "Pool size times instances must stay under the database limit."
  - Show: Overlay: '10 x 12 instances = 120 > 100'.
- **Example:** "pool.connect with release in finally."
  - Show: The Example code block, finally highlighted.
- **Takeaway:** "Release in finally, and size the pool across all instances."
  - Show: Remember line as text overlay.
