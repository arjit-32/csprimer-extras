# Two Requests Bought the Last Item

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#31)
- **Why it matters:** Concurrent requests interleave at every `await`, so correct-looking code can oversell, double-spend or corrupt data.

## Overview
Node runs one piece of JS at a time, yet race conditions still happen. Every `await` lets another request run, so a read-then-write sequence on shared state can interleave. It passes in dev because you test one request at a time.

## Diagram
```text
 Request A              Database            Request B
    |--- read stock ------->| (stock = 1)       |
    |                       |<----- read stock -|
    | 1 > 0, ok             |             1 > 0, ok
    |--- write stock = 0 -->|                   |
    |                       |<-- write stock = 0|
    |--- create order       |       create order|
 Result: stock is 0, but TWO orders exist for ONE item
```
*Both requests read before either writes, so both pass the check.*

## How It Works
- **Misconception:** Node is single-threaded, so my code can't have race conditions.
- **Reality:** Every `await` yields control, so two requests can interleave between a read and a write.
- The shared state is the database, which lives outside your process and is hit by many requests (and many server instances) at once.
- Both requests read stock = 1, both pass the check, both write 0 and both create an order: one item, two sales.

## Example
```js
app.post('/buy', async (req, res) => {
  const item = await db.getItem(req.body.id);   // stock = 1
  if (item.stock > 0) {
    await db.setStock(item.id, item.stock - 1); // both write 0
    await createOrder(item.id);                 // 2 orders
  }
  res.sendStatus(200);
});
```
While request A awaits, request B reads the same stock, so one item produces two orders.

## Watch Out
- Single-threaded does not mean safe; the gaps are the awaits.
- The check and the update must be one atomic step in the database.
- Overselling, double-booked seats and negative balances only show up under real traffic.

## Remember
Single-threaded is not race-free: any read, await, write sequence on shared state can interleave.

## Script Overview
- **Hook:** "Node is single-threaded, so race conditions are impossible, right?"
  - Show: Face to camera, then text overlay: 'Last item. Two orders.'
- **Point 1:** "Every await lets another request run in the middle of your code."
  - Show: Highlight the awaits in the Example code block.
- **Point 2:** "Both requests read stock equal to one, so both pass the check."
  - Show: The Diagram: two request lanes around the database.
- **Point 3:** "Check and update must be one atomic step in the database."
  - Show: Text overlay: 'Atomic in the DB' next to the Diagram.
- **Example:** "One item in stock, two orders created."
  - Show: The /buy handler on screen with the two writes marked.
- **Takeaway:** "Single-threaded is not race-free. Read, await, write can interleave."
  - Show: Remember line as text overlay.
