# What Does a Proxy Actually Do?

- **Series:** Core CS → Computer Networks (#23)
- **Why it matters:** Understand intermediary network servers.

## Overview
A proxy is a server between a client and a destination that makes requests on the client's behalf, to control, filter, cache or hide traffic. The word usually means a **forward proxy**: it works for the client.

## Diagram
```text
 +--------+     +-------+     +-------------+
 | Client | --> | Proxy | --> | Destination |
 +--------+     +-------+     +-------------+
  asks proxy     filters,       sees only the
  for the page   caches, logs   proxy's IP
```
*A forward proxy makes the request on the client's behalf.*

## How It Works
- The client is configured (or forced by the network) to send requests to the proxy.
- The proxy opens its own connection to the destination and forwards the request.
- The destination sees the **proxy's IP**, not the client's.
- The proxy can filter, cache, log or require authentication. For HTTPS it can tunnel with `CONNECT` without reading contents, or inspect traffic if the client trusts its certificate.

## Example
Your company routes outbound traffic through a proxy. Node's `fetch` and `https` do not use `HTTP_PROXY` by default (check current docs for runtime proxy settings), so configure an agent. Debugging with mitmproxy works the same way.

```js
const { HttpsProxyAgent } = require('https-proxy-agent');
const agent = new HttpsProxyAgent('http://proxy.corp:8080');
https.get('https://api.example.com', { agent });
```

## Watch Out
- **Commonly confused with reverse proxy:** a forward proxy represents the **client**; a reverse proxy represents the **server**.
- **Commonly confused with NAT:** NAT rewrites packet headers; a proxy terminates the connection and opens a new one.
- Corporate networks, scrapers with rotating IPs and tools like Charles or mitmproxy all rely on proxies.

## Remember
A forward proxy is the client's middleman: the server talks to the proxy and never meets you.

## Script Overview
- **Hook:** "What if the server you're talking to never actually sees you?"
  - Show: Face-to-camera, then the proxy diagram.
- **Point 1:** "A forward proxy makes requests for the client, so the server sees the proxy's IP."
  - Show: Diagram: highlight the Proxy box and the destination note.
- **Point 2:** "It can filter, cache, log, or tunnel HTTPS with CONNECT."
  - Show: Text overlay: filter, cache, log, CONNECT.
- **Point 3:** "Don't confuse it with a reverse proxy, which fronts servers, or with NAT."
  - Show: Text overlay: forward = client side, reverse = server side.
- **Example:** "In Node you configure a proxy agent, and mitmproxy shows every outbound request."
  - Show: Code block with the HttpsProxyAgent snippet from this file.
- **Takeaway:** "The server talks to the proxy and never meets you."
  - Show: Diagram with the Remember line as a text overlay.
