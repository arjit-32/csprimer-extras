# The Counter Lost 90% of Its Updates

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#32)
- **Why it matters:** Read-modify-write cycles silently overwrite each other, and nothing throws an error.

## Overview
Incrementing a counter through the app is three steps, not one. When concurrent requests read the same old value, they overwrite each other and most increments vanish, with no error.

## Diagram
```text
 DB: views = 100
 Req 1:  read 100 --> add 1 --> write 101
 Req 2:  read 100 --> add 1 --> write 101   <- same stale value
 ...
 Req 10: read 100 --> add 1 --> write 101
 Final value: 101 (expected 110, nine updates lost)
```
*Each request overwrites the others with the same stale-plus-one value.*

## How It Works
- `count = count + 1` in app code is read, add, write.
- Ten requests read 100 and each writes 101, so nine updates are lost.
- Push the arithmetic into the database so the read and write happen atomically on that row.

## Example
```js
// Lossy: read, modify, write
const { views } = await db.getPost(id);
await db.setViews(id, views + 1);

// Safe: one atomic statement
await db.query('UPDATE posts SET views = views + 1 WHERE id = $1', [id]);
```
- Redis equivalent: `redis.incr('views:' + id)`.

## Watch Out
- No exception or log line tells you the number is wrong.
- The busier the endpoint, the worse the loss: likes, inventory, balances.

## Key Takeaways
- App-level increments are read, add, write, and they race.
- Lost updates fail silently.
- Let the database do the arithmetic atomically.

## Remember
Never read-modify-write in app code when the database can update atomically.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Lost-update timeline of two interleaved transactions (textbook figure)](https://www.acs.uwinnipeg.ca/ychen2/databaseNotes/ch19.pdf) · credit: Elmasri and Navathe, via University of Winnipeg course notes
- [DDIA wiki: Lost Updates](https://stevesuave.github.io/ddia-wiki-quartz/lost-updates) · credit: DDIA wiki
