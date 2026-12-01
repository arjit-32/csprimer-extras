# Error Handling

## 1. Rules
- One **consistent error shape** for every endpoint; clients write one parser.
- **4xx** = client's fault (fix the request, don't blindly retry). **5xx** = server's fault (retry may help).
- Never leak stack traces, SQL or internals in the body. Log them server-side.
- Include a **request ID** (e.g. `X-Request-Id`) in the body and logs so support can trace it.

## 2. Problem Details (RFC 9457, obsoletes RFC 7807)
`Content-Type: application/problem+json`
```json
{
  "type": "https://api.example.com/errors/validation",
  "title": "Validation failed",
  "status": 422,
  "detail": "price must be a number",
  "instance": "/drinks",
  "errors": [{ "field": "price", "message": "must be a number" }]
}
```
- Standard members: `type`, `title`, `status`, `detail`, `instance`. Extra members (`errors`, `request_id`) are allowed.

## 3. Which Status
| Situation | Code |
|---|---|
| Bad JSON / missing param | 400 |
| Unauthenticated / forbidden | 401 / 403 |
| Not found | 404 |
| Valid syntax, invalid values | 422 |
| Rate limited | 429 + `Retry-After` |
| Unexpected bug | 500 |
| Dependency down / overloaded | 503 |

## 4. Gotchas
- `200` with an error body breaks monitoring, caches and client retry logic.
- Branch client logic on `status` (and `type`), not on the `title`/`detail` text.

Demo: `node ProblemJsonDemo.js`
