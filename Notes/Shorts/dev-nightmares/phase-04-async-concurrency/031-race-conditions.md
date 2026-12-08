# Two Requests Bought the Last Item

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#31)
- **Why it matters:** Concurrent requests interleave at every `await`, so correct-looking code can oversell, double-spend or corrupt data.

## Overview
Node runs one piece of JS at a time, yet race conditions still happen. Every `await` lets another request run, so a read-then-write on shared state can interleave. It passes in dev because you test one request at a time.

## Diagram
```text
 Request A              Database            Request B
    |--- read stock ------->| (stock = 1)       |
    |                       |<----- read stock -|
    | 1 > 0, ok             |             1 > 0, ok
    |--- write stock = 0 -->|                   |
    |                       |<-- write stock = 0|
 Result: stock is 0, but TWO orders exist for ONE item
```
*Both requests read before either writes, so both pass the check.*

## How It Works
- Single-threaded does not mean safe: every `await` yields control, so two requests interleave between a read and a write.
- The shared state is the database, hit by many requests (and many server instances) at once.
- Both read stock = 1, both pass the check, both create an order.
- The fix is to make check and update one atomic step in the database.

## Example
```js
const item = await db.getItem(id);          // stock = 1
if (item.stock > 0) {
  await db.setStock(id, item.stock - 1);    // both write 0
  await createOrder(id);                    // 2 orders
}
```
- While request A awaits, request B reads the same stock.

## Watch Out
- Overselling, double-booked seats and negative balances only show up under real traffic.
- Testing one request at a time will never catch it.

## Key Takeaways
- Single-threaded code still races at every `await`.
- Read, await, write on shared state can interleave.
- Make the check and the update one atomic database step.

## Remember
Single-threaded is not race-free: the gaps are the awaits.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Prisma blog: two concurrent requests sold one ticket twice](https://www.prisma.io/blog/race-conditions-in-serverless-apps) · credit: Prisma
- [PortSwigger Web Security Academy: race conditions](https://portswigger.net/web-security/race-conditions) · credit: PortSwigger
