# HTTP Caching

## 1. Cache-Control
| Directive | Meaning |
|---|---|
| `max-age=N` | fresh for N seconds, no request needed |
| `public` / `private` | shared caches (CDN) may store / only the user's browser |
| `no-cache` | may store, but **must revalidate** before every reuse |
| `no-store` | never store at all (sensitive data) |
| `must-revalidate` | once stale, don't serve without revalidating |
- `no-cache` does NOT mean "don't cache"; `no-store` does.
- Typical: public data `public, max-age=60`; per-user data `private`; secrets `no-store`.

## 2. Validation with ETag
```
GET /drinks/1          -> 200, ETag: "abc"
GET /drinks/1
If-None-Match: "abc"   -> 304 Not Modified (no body, saves bandwidth)
```
- ETag = fingerprint of the representation (hash or version number).

## 3. Vary
- `Vary: Accept-Encoding, Accept-Language` tells caches the response differs by those request headers.
- Missing `Vary` can serve one user's variant to another.

## 4. Safe Writes with If-Match
```
PUT /drinks/1
If-Match: "abc"   -> 412 Precondition Failed if the ETag changed
```
- Prevents lost updates (optimistic concurrency).
- Gotcha: 304 is for GET/HEAD with `If-None-Match`; 412 is for writes with `If-Match`.

Demo: `node EtagDemo.js`
