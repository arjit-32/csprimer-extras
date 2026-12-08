# Why Every Backend Uses a Reverse Proxy

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#70)
- **Why it matters:** Exposing Node directly to the internet misses TLS, load balancing, and protection that a reverse proxy gives cheaply.

## Overview
A reverse proxy such as NGINX sits in front of your app and forwards client requests to it. It gives you TLS, load balancing and edge protection cheaply, so Node only does application logic.

## Diagram
```text
                                   +--> Node :3000
 client --HTTPS--> NGINX (reverse proxy) --+
                    | TLS termination      +--> Node :3001
                    | load balancing
                    | static files, gzip   plain HTTP inside
                    | rate limit, buffer slow clients
 X-Forwarded-For / X-Forwarded-Proto carry the real client info
```
*The proxy handles the edge; Node only sees plain HTTP and app logic.*

## How It Works
- Misconception: Node handles HTTP, so expose it directly on port 80.
- A proxy commonly handles TLS termination, load balancing, static files, compression, rate limiting, buffering slow clients and path routing.
- Behind a proxy, client IP and protocol arrive in headers like `X-Forwarded-For` and `X-Forwarded-Proto`.
- In Express, configure `app.set('trust proxy', ...)` correctly to read them.

## Example
```nginx
upstream app { server 127.0.0.1:3000; server 127.0.0.1:3001; }
server {
  listen 80;
  location / { proxy_pass http://app; }
}
```
NGINX listens on 80 and forwards each request to one of two Node instances (round-robin by default).

## Watch Out
- Without a proxy, one slow client can tie up resources, TLS lives in app code, and multi-instance scaling is manual.
- With a misconfigured proxy, `req.ip` shows the proxy's address, breaking rate limits and logs.

## Remember
Let the proxy handle the edge; let Node handle the logic.

## Script Overview
- **Hook:** "Why is there always NGINX in front of Node?"
  - Show: Face-to-camera, then a terminal showing `curl -I` hitting NGINX.
- **Point 1:** "NGINX handles HTTPS, load balancing, static files and slow clients."
  - Show: The Diagram: the list of proxy jobs next to the NGINX box.
- **Point 2:** "That leaves Node to run only your application logic."
  - Show: Diagram: highlight the two Node boxes on the right.
- **Point 3:** "Behind a proxy the real client IP is in a header; set Express trust proxy."
  - Show: Diagram: highlight the X-Forwarded-For line, then show `app.set('trust proxy', ...)`.
- **Example:** "An NGINX config forwarding requests to two Node instances."
  - Show: The code block in Example; highlight `upstream` and `proxy_pass`.
- **Takeaway:** "The proxy handles the edge; Node handles the app."
  - Show: Face-to-camera with the Remember line as a text overlay.
