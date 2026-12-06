# NAT — How Do 100 Devices Share One IP?

- **Series:** Core CS → Computer Networks (#8)
- **Why it matters:** Understand how local networks access the internet.

## Overview
Network Address Translation (NAT) lets many devices on a private network share one public IP address. IPv4 has only ~4.3 billion addresses, so private ranges (`192.168.x.x`, `10.x.x.x`) are reused everywhere and aren't routable on the internet. NAT bridges the two.

## Diagram
```text
  LAN                    Router (NAT)                 Internet
  192.168.1.10:51000 --> 203.0.113.5:40001 --> 93.184.216.34:443
                         |
                         |  NAT table
                         |  40001 <-> 192.168.1.10:51000
                         |
  192.168.1.10:51000 <-- 203.0.113.5:40001 <-- reply
  (unknown inbound port: no table entry -> dropped)
```
*The router rewrites the source on the way out and looks it up on the way back.*

## How It Works
- Your laptop (`192.168.1.10:51000`) sends a packet to `93.184.216.34:443`.
- The router rewrites the **source** to its public IP and a unique port, e.g. `203.0.113.5:40001`.
- It stores the mapping in a **NAT table**: `40001 ↔ 192.168.1.10:51000`.
- The reply to `203.0.113.5:40001` is looked up, its destination rewritten back, and forwarded to your laptop.
- Unknown inbound traffic has no table entry, so it is dropped.

## Example
- An Express app on `192.168.1.10:3000` can call Stripe, because the router creates a mapping on the way out.
- Inbound requests from the internet fail: no mapping exists. Fix with port forwarding, a tunnel, or a server with a public IP.
- An office of 200 people behind one NAT shows the same `req.socket.remoteAddress`, so an IP rate limiter blocks everyone.
- Behind NGINX or a load balancer you see the proxy's IP; set `app.set('trust proxy', 1)` and read `req.ip` (`X-Forwarded-For`).

## Watch Out
- NAT is not a proxy: it rewrites IP and port in headers (network/transport layer) and neither side sees a separate connection. A proxy terminates your connection and opens a new one at the application layer.
- `req.ip` often isn't the real client when NAT or proxies sit in front.

## Remember
NAT is a router keeping a table that maps (private IP, port) to (public IP, port), so replies find their way back.

## Script Overview
- **Hook:** "Your phone, laptop and TV have different IPs, but the internet sees one. How?"
  - Show: Face-to-camera with three device names as text overlay.
- **Point 1:** "Private IPs can't be routed, and IPv4 is short on addresses, so routers use NAT."
  - Show: Text overlay: 192.168.x.x not routable.
- **Point 2:** "The router swaps in its public IP and a unique port, and remembers it in a table."
  - Show: The Diagram, outbound arrow and NAT table highlighted.
- **Point 3:** "Replies follow the table home. Unrequested traffic has no entry and is dropped."
  - Show: The Diagram, reply arrow and the dropped-inbound line highlighted.
- **Example:** "Your app can call Stripe, but nobody can call your laptop. An office shares one IP."
  - Show: Terminal showing `req.socket.remoteAddress` identical for two clients.
- **Takeaway:** "NAT is a table: private IP and port out, replies back in."
  - Show: Face-to-camera with text overlay of the Remember line.
