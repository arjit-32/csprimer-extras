# Performance Patterns

## 1. Reduce the Work
| Pattern | Idea |
|---|---|
| Payload reduction | field selection (`?fields=id,name`), pagination, no over-fetching |
| Compression | `Accept-Encoding: gzip, br` -> `Content-Encoding`; helps text/JSON, not images |
| Batching | one request for many items (`/drinks?ids=1,2,3`) instead of N calls |
| Caching layers | client/browser -> CDN -> API gateway -> app cache (Redis) -> DB |

## 2. Rate Limiting
- Protects against abuse and overload (OWASP API4). Over the limit -> **429 Too Many Requests** + `Retry-After: <seconds>`.
- **Token bucket**: bucket holds up to `capacity` tokens, refills at `rate`/sec; each request takes one. Allows short bursts, enforces the average rate.
- Limit per API key/user (not only per IP). Commonly expose `RateLimit-*` headers (IETF draft; `X-RateLimit-*` is the older convention).
- Gotcha: in-memory limiters are per process; use shared storage (Redis) when scaled out.

## 3. API Gateway
- One entry point in front of services: auth, rate limiting, TLS, routing, logging, caching.
- Keep business logic out of it.

## 4. Monitoring Basics
- Track: request rate, **error rate**, **latency percentiles (p50/p95/p99, not just average)**, saturation.
- Log a request ID per call; alert on symptoms (errors, latency), not only CPU.

Demo: `node RateLimitDemo.js`
