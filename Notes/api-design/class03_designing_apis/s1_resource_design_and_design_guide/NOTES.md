# Resource Design & Design Guide

## 1. Naming
- URLs are **nouns, plural**: `/orders`, `/orders/42`. The verb is the HTTP method.
- Nest only one level for ownership: `/customers/7/orders`. Deeper than that, use `/orders/42` with filters.
- Non-CRUD actions: model as a sub-resource `POST /orders/42/cancel`.

## 2. Methods and Status Codes
| Call | Meaning | Success | Safe / Idempotent |
|---|---|---|---|
| GET | read | 200 | yes / yes |
| POST | create / action | 201 + `Location` | no / no |
| PUT | **replace** whole resource | 200 or 204 | no / yes |
| PATCH | **partial** update (merge) | 200 | no / not guaranteed |
| DELETE | remove | 204 | no / yes |

- PUT: missing fields are dropped. PATCH: missing fields are kept.
- 400 malformed, 404 not found, 409 conflict with current state (e.g. cancel a shipped order), 422 well-formed but invalid values.

## 3. Pick a Style
| Style | Choose when |
|---|---|
| REST | public APIs, caching, simple CRUD |
| GraphQL | many clients need different shapes of the same data |
| gRPC | internal service-to-service, streaming, low latency |

```
POST /orders  -> 201 Created, Location: /orders/1
```

## 4. Gotchas
- `201` without a `Location` header makes clients guess the new URL.
- Don't use 200 with `{"error": ...}` in the body.

Demo: `node ResourceDesignDemo.js`
