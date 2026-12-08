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
- **Misconception:** Incrementing a counter is one operation, so concurrent increments all count.
- **Reality:** `count = count + 1` in app code is read, add, write.
- Ten requests read 100, each writes 101, so the final value is 101 instead of 110: nine updates lost.
- Push the arithmetic to where the data lives so the database does the read and write atomically on that row.

## Example
```js
// Lossy: read, modify, write
const { views } = await db.getPost(id);
await db.setViews(id, views + 1);

// Safe: one atomic statement
await db.query('UPDATE posts SET views = views + 1 WHERE id = $1', [id]);
// Redis equivalent: await redis.incr(`views:${id}`)
```
The first version loses updates under concurrency; the second is atomic.

## Watch Out
- No exception or log line tells you the number is wrong.
- The busier the endpoint, the worse the loss.
- Affects view counts, likes, inventory and balances.

## Remember
Never read-modify-write in application code when the database can do the update atomically.

## Script Overview
- **Hook:** "Ten requests incremented the counter, and it went up by one."
  - Show: Terminal or text overlay showing views: 100 then 101.
- **Point 1:** "Incrementing in app code is really read, add, write."
  - Show: Diagram: the three steps for Req 1.
- **Point 2:** "Concurrent requests read the same value and overwrite each other."
  - Show: Diagram: Req 1 to Req 10 all writing 101.
- **Point 3:** "Let the database or Redis INCR do the math atomically."
  - Show: Text overlay: 'views = views + 1'.
- **Example:** "Lossy read-write versus one atomic UPDATE."
  - Show: Both snippets from the Example code block, side by side.
- **Takeaway:** "Don't read, change, write. Make the database do the change."
  - Show: Face to camera with the Remember line as overlay.
