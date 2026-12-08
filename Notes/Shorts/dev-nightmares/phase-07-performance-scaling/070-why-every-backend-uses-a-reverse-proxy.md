# Why Every Backend Uses a Reverse Proxy

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#70)
- **Why it matters:** Exposing Node directly to the internet misses TLS, load balancing, and protection that a reverse proxy gives cheaply.

## Overview
A reverse proxy such as NGINX sits in front of your app and forwards client requests to it. It handles TLS, load balancing and edge protection cheaply, so Node only does application logic.

## Diagram
```text
                              +--> Node :3000
client --HTTPS--> NGINX ------+
                  | TLS termination
                  | load balancing    +--> Node :3001
                  | static files, gzip, rate limit
 plain HTTP inside; X-Forwarded-For / -Proto carry client info
```
*The proxy handles the edge; Node only sees plain HTTP and app logic.*

## How It Works
- A proxy commonly handles TLS termination, load balancing, static files, compression, rate limiting and buffering slow clients.
- Behind it, the client IP and protocol arrive in headers like `X-Forwarded-For` and `X-Forwarded-Proto`.
- In Express, set `app.set('trust proxy', ...)` correctly to read them.

## Example
```nginx
upstream app { server 127.0.0.1:3000; server 127.0.0.1:3001; }
server {
  listen 80;
  location / { proxy_pass http://app; }
}
```
- NGINX forwards each request to one of two Node instances (round-robin by default).

## Watch Out
- Without a proxy, one slow client can tie up resources and TLS lives in app code.
- With a misconfigured proxy, `req.ip` shows the proxy's address, breaking rate limits and logs.

## Key Takeaways
- A reverse proxy fronts your app at the edge.
- It gives TLS, load balancing and buffering for free.
- Configure forwarded headers so Node sees the real client.

## Remember
Let the proxy handle the edge; let Node handle the logic.
