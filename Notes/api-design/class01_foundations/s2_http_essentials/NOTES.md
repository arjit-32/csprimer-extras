# HTTP Essentials

## 1. Methods
| Method | Use | Safe | Idempotent |
| :--- | :--- | :--- | :--- |
| GET | read | yes | yes |
| HEAD | headers only | yes | yes |
| POST | create / action | no | **no** |
| PUT | replace whole resource | no | yes |
| PATCH | partial update | no | not guaranteed |
| DELETE | remove | no | yes |

- **Safe** = no state change. **Idempotent** = repeating gives the same server state as doing it once.
- Idempotent does not mean the same response: a second DELETE may return 404.

## 2. Status Classes
- `2xx` success: 200 OK, 201 Created, 204 No Content
- `3xx` redirect / cache: 301, 304 Not Modified
- `4xx` client mistake: 400, 401 (not authenticated), 403 (not allowed), 404, 409, 422, 429
- `5xx` server fault: 500, 502, 503, 504

## 3. Key Headers
- `Content-Type` (body format), `Accept` (wanted format), `Authorization`, `Cache-Control`, `ETag`, `Location`, `Retry-After`.

## 4. Versions in Brief
- **1.1**: text, keep-alive, one request at a time per connection.
- **2**: binary, multiplexing many requests on one connection, header compression.
- **3**: runs over QUIC (UDP), avoids TCP head-of-line blocking.

## 5. Gotchas
- Use PUT/DELETE when you want safe retries; plain POST can create duplicates.
- 401 means "who are you?", 403 means "I know you, no".

Demo: `node HttpEssentialsDemo.js`
