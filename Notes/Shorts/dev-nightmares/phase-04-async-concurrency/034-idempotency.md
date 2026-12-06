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
                                   |                    |
                            charge the card       return stored result
                            store the result      (no new charge)
```
*A repeated key replays the saved result instead of charging again.*

## How It Works
- **Misconception:** Each request I receive is a unique, intentional action.
- **Reality:** Duplicates are normal, so the second request must be safe.
- The client generates a unique idempotency key per intended payment and sends it in a header.
- The server looks the key up; if found, it returns the stored result without charging. Otherwise it charges and stores the result.

## Example
```js
app.post('/pay', async (req, res) => {
  const key = req.get('Idempotency-Key');
  const saved = await store.get(key);
  if (saved) return res.json(saved);      // replay, no new charge

  const result = await chargeCard(req.body);
  await store.set(key, result);
  res.json(result);
});
```
A repeated key returns the earlier result instead of charging again.

## Watch Out
- Two concurrent requests with the same key can both miss the lookup, so in production use a unique constraint or an atomic set-if-absent.
- Duplicate charges, orders and emails are the symptoms.
- Payment providers such as Stripe support idempotency keys for exactly this reason.

## Remember
Assume every request can arrive twice, and make the second one harmless.

## Script Overview
- **Hook:** "Why was the customer charged twice for one click?"
  - Show: Face to camera, then overlay: '2 charges, 1 click'.
- **Point 1:** "Double-clicks, retries and lost responses all duplicate requests."
  - Show: Text overlay listing the three duplicate sources.
- **Point 2:** "The client sends a unique idempotency key per intended payment."
  - Show: Diagram: the Idempotency-Key header on the request arrow.
- **Point 3:** "The server stores the result and replays it for repeated keys."
  - Show: Diagram: the yes branch returning the stored result.
- **Example:** "A /pay handler that looks up the key before charging."
  - Show: The Example code block with the replay line highlighted.
- **Takeaway:** "Assume every request arrives twice, and make the second one harmless."
  - Show: Remember line as text overlay.
