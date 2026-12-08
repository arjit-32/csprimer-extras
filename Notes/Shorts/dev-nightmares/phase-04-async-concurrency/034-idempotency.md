# The Same Payment Happened Twice

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#34)
- **Why it matters:** Users double-click, clients retry and networks duplicate requests. Money-moving endpoints must tolerate that.

## Overview
Requests get duplicated by double-clicks, client retries, proxies and timeouts where the client never saw the response. An idempotent operation gives the same result when repeated, so a duplicate is harmless.

## Diagram
```text
 Client --POST /pay + Idempotency-Key: k1--> Server
                                               |
                                       key k1 stored?
                                     /                \
                                   no                  yes
                            charge the card       return stored result
                            store the result      (no new charge)
```
*A repeated key replays the saved result instead of charging again.*

## How It Works
- Duplicates are normal, so the second request must be safe.
- The client generates one unique key per intended payment and sends it in a header.
- The server looks the key up: if found, return the stored result; otherwise charge and store.

## Example
```js
const key = req.get('Idempotency-Key');
const saved = await store.get(key);
if (saved) return res.json(saved);   // replay, no new charge
const result = await chargeCard(req.body);
await store.set(key, result);
res.json(result);
```

## Watch Out
- Two concurrent requests with the same key can both miss the lookup. In production use a unique constraint or atomic set-if-absent.
- Stripe supports idempotency keys on POST requests for exactly this reason.

## Key Takeaways
- Duplicate requests are normal, not rare.
- Same key in, same result out, no second charge.
- The key store itself must be atomic.

## Remember
Assume every request can arrive twice, and make the second one harmless.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Stripe API docs: idempotent requests](https://docs.stripe.com/api/idempotent_requests) · credit: Stripe
- [Stripe blog: designing robust and predictable APIs with idempotency](https://stripe.com/gb/blog/idempotency) · credit: Stripe
