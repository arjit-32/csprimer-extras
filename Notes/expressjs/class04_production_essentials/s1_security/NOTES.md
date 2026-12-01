# Security Essentials

## 1. Checklist
| Concern | Tool / action |
|---|---|
| Security headers | `helmet()` (CSP, no `X-Powered-By`, HSTS, ...) |
| Cross-origin browser calls | `cors({ origin: [allowed list] })` |
| Brute force / abuse | `express-rate-limit` |
| Big payloads | `express.json({ limit: "100kb" })` |
| Injection | parameterized queries / ORM; validate input (Zod) |
| Secrets | env vars / secret manager; never commit `.env` |
| Cookie sessions | `httpOnly`, `secure`, `sameSite`, CSRF protection |
| Dependencies | `npm audit`, keep packages updated |

## 2. Setup
```js
app.use(helmet());                                          // first
app.use(cors({ origin: ["https://myapp.com"] }));           // never "*" with credentials
app.use(rateLimit({ windowMs: 15 * 60 * 1000, limit: 100 })); // `limit` (was `max`)
```
- Stricter limiter on `/login`.

## 3. Behind a Proxy (nginx, load balancer, PaaS)
- Set `app.set("trust proxy", 1)`. Otherwise every client appears as the proxy's IP: **one shared rate limit** for everyone, and `secure` cookies fail.
- Number = how many proxy hops to trust. Don't use `true` blindly (clients can spoof `X-Forwarded-For`).
- Multiple server instances: use a shared store (Redis) for rate limits.

## 4. Gotchas
- Helmet **mitigates** (defence in depth), it does not fix XSS: still escape output.
- CORS is enforced by browsers only; it is not authentication.
- Don't leak details in errors (see class02 error handling).

Demo: `node SecurityDemo.js`
