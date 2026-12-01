# Idempotency & Retries

## 1. Idempotent Methods
- Idempotent = repeating the call leaves the server in the same state as doing it once.
- **GET, PUT, DELETE** (and HEAD, OPTIONS) are idempotent. **POST** and usually PATCH are not.
- Networks drop responses, so clients must retry; retrying POST `/charges` can charge twice.

## 2. Idempotency-Key
```
POST /charges
Idempotency-Key: 7c9e-...(client-generated UUID)
```
- Server stores the key with the first response; a repeat with the same key returns the **stored response** and does not re-run the action.
- `Idempotency-Key` is an **IETF draft / industry convention** (Stripe popularised it), not a final RFC.
- Reject the same key with a different body (422/409). Expire keys after ~24h.

## 3. Retry Policy
- Retry only: network errors, timeouts, 429, 502, 503, 504. Never 4xx like 400/404/422.
- **Exponential backoff + jitter**: `delay = random(0, min(cap, base * 2^attempt))`. Jitter stops all clients retrying in sync.
- Honour `Retry-After`. Cap attempts (3-5).
- Always set a **timeout** (`AbortSignal.timeout(ms)`), or a hung call blocks forever.

## 4. Gotchas
- Retrying non-idempotent calls without a key is the classic double-charge bug.
- Retries multiply load on a struggling server; backoff is what makes them safe.

Demo: `node RetryDemo.js`
