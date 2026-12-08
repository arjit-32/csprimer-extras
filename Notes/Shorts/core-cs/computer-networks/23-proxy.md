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
- The proxy can filter, cache, log or require authentication. For HTTPS it tunnels with `CONNECT`, or inspects traffic if the client trusts its certificate.

## Example
Node's `https` does not read `HTTP_PROXY` by default, so pass an agent. Check your Node version's docs for built-in proxy support.

```js
const { HttpsProxyAgent } = require('https-proxy-agent');
const agent = new HttpsProxyAgent('http://proxy.corp:8080');
https.get('https://api.example.com', { agent });
```

## Watch Out
- A forward proxy represents the **client**; a reverse proxy represents the **server**.
- NAT rewrites packet headers; a proxy terminates the connection and opens a new one.

## Key Takeaways
- A forward proxy is the client's middleman.
- The server sees the proxy, not you.
- Proxies filter, cache, log and anonymize.

## Remember
A forward proxy is the client's middleman: the server talks to the proxy and never meets you.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Baeldung: proxy vs reverse proxy (client-side and server-side diagrams)](https://www.baeldung.com/cs/proxy-vs-reverse-proxy) · credit: Baeldung
- [Cloudflare: what is a proxy server](https://www.cloudflare.com/learning/network-layer/what-is-a-proxy-server/) · credit: Cloudflare
