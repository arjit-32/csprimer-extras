# N+1 Query — How Did One Query Become 101?

- **Series:** Core CS → DBMS (#26)
- **Why it matters:** Spot and fix the hidden performance bug where loading a list triggers one extra query per item.

## Overview
The N+1 problem: one query fetches N parent rows, then one more query per parent fetches related data, so N+1 queries total. It usually hides in a loop or an ORM's lazy loading. Each query is fast, but N round trips add up.

## Diagram
```text
N+1 (101 round trips)              Fixed (1 round trip)
App            DB                  App            DB
 |--posts------>|                   |--JOIN-------->|
 |<-100 rows----|                   |<-100 rows+name|
 |--user 1----->|
 |<-------------|
 |--user 2----->|
 |<-------------|
 |   ... x 100  |
```
*A loop sends one query per row; a JOIN fetches everything in a single trip.*

## How It Works
- Query 1: `SELECT * FROM posts LIMIT 100`.
- For each post, code runs `SELECT * FROM users WHERE id = ?`: 101 queries.
- It looks fine in dev with 5 rows and falls over in production with thousands.
- Fix: a JOIN, batching with `WHERE id IN (...)` (2 queries), ORM eager loading (`include`, `select_related`), or a DataLoader in GraphQL.

## Example
```js
// N+1: 1 + N queries
for (const p of posts)
  p.author = (await pool.query('SELECT * FROM users WHERE id=$1', [p.user_id])).rows[0];
// Fixed: 1 query
await pool.query('SELECT p.*, u.name FROM posts p JOIN users u ON u.id = p.user_id LIMIT 100');
```

## Watch Out
- Every individual query is fast and indexed, so a slow-query log won't flag it. Count queries per request.
- It is one of the most common causes of slow endpoints in ORM apps.

## Key Takeaways
- N+1 is one query plus one per row.
- It hides in loops and lazy loading.
- Join or batch instead.

## Remember
If you query inside a loop, you probably have N+1, so join or batch instead.
