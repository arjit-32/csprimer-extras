# Why Put NGINX in Front of Your App?

- **Series:** Core CS → Computer Networks (#24)
- **Why it matters:** Understand backend infrastructure.

## Overview
A reverse proxy sits in front of one or more backend servers and receives client requests on their behalf. It moves infrastructure work (TLS, caching, compression, routing, protection) out of your app into a fast, battle-tested layer.

## Diagram
```text
 Internet                 Private network
 +--------+    +-------+    +----------------+
 | Client |--->| NGINX |--->| Express :3000  |  /api
 +--------+    | TLS   |    +----------------+
 (HTTPS)       | cache |--->  /static from disk
               | gzip  |
               +-------+
```
*The client only talks to the reverse proxy; the app stays private.*

## How It Works
- `example.com` resolves to the proxy, not your app.
- The proxy picks a backend (by path, host or load balancing) and forwards over a separate connection.
- It can terminate **TLS**, serve **static files**, **cache**, **compress** and **rate limit**.
- It adds `X-Forwarded-For` and `X-Forwarded-Proto` so the app can learn the original client.

## Example
```nginx
location /api/ { proxy_pass http://127.0.0.1:3000; }
```
- NGINX terminates TLS on 443, serves `/static` from disk and proxies `/api` to Express.
- Express sees NGINX's IP, so set `app.set('trust proxy', 1)` to read `req.ip` from `X-Forwarded-For`.

## Watch Out
- A forward proxy hides the **client**; a reverse proxy hides the **servers**.
- Only trust forwarded headers when your own proxy is the one setting them.

## Key Takeaways
- A reverse proxy is the server's front door.
- It handles TLS, caching, compression and routing.
- Configure `trust proxy` so your app sees the real client.

## Remember
A reverse proxy is the server's front desk: clients meet it, and it decides who handles the request.
