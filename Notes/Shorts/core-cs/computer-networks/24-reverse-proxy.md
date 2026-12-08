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
*The client only ever talks to the reverse proxy; the app stays private.*

## How It Works
- The client connects to `example.com`, which resolves to the proxy, not your app.
- The proxy picks a backend (by path, host or load balancing) and forwards over a separate connection.
- It can terminate **TLS**, serve **static files**, **cache**, **compress** and **rate limit**.
- It adds `X-Forwarded-For` and `X-Forwarded-Proto` so the app can learn the original client.
- Your app can stay on a private network.

## Example
NGINX listens on 443, terminates TLS, serves `/static` from disk and proxies `/api` to Express on `localhost:3000`. Express then sees NGINX's IP, so set `app.set('trust proxy', 1)` to read `req.ip` from `X-Forwarded-For`.

```nginx
location /api/ { proxy_pass http://127.0.0.1:3000; }
```

## Watch Out
- **Commonly confused with forward proxy:** a forward proxy hides the **client**; a reverse proxy hides the **servers**.
- A load balancer is a reverse proxy whose main job is spreading traffic.
- Only trust forwarded headers when the proxy really is the one setting them.

## Remember
A reverse proxy is the server's front desk: clients meet it, and it decides who actually handles the request.

## Script Overview
- **Hook:** "Why would you put another server in front of your own app?"
  - Show: Face-to-camera, then the reverse proxy diagram.
- **Point 1:** "Clients talk only to the reverse proxy, which forwards to a chosen backend."
  - Show: Diagram: highlight the arrows through the NGINX box.
- **Point 2:** "It handles TLS, static files, caching, compression and rate limits so Node doesn't have to."
  - Show: Diagram: highlight the TLS, cache and gzip labels.
- **Point 3:** "It hides the servers; a forward proxy hides the client."
  - Show: Text overlay: reverse = server side, forward = client side.
- **Example:** "NGINX proxies /api to Express; set trust proxy to see real client IPs."
  - Show: Code block with the nginx location line from this file.
- **Takeaway:** "A reverse proxy is the server's front desk."
  - Show: Face-to-camera with the Remember line as a text overlay.
