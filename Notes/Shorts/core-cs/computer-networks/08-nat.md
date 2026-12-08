# NAT — How Do 100 Devices Share One IP?

- **Series:** Core CS → Computer Networks (#8)
- **Why it matters:** Understand how local networks access the internet.

## Overview
Network Address Translation (NAT) lets many devices on a private network share one public IP. Private ranges (`192.168.x.x`, `10.x.x.x`) aren't routable on the internet, so the router translates between them and its public address.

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
- The router rewrites the **source** to its public IP and a unique port (`203.0.113.5:40001`).
- It records the mapping in a **NAT table**.
- The reply is looked up, rewritten back and forwarded. Unknown inbound traffic has no entry and is dropped.

## Example
- An Express app on `192.168.1.10:3000` can call Stripe: the router creates a mapping on the way out.
- Inbound requests from the internet fail: no mapping. Fix with port forwarding, a tunnel or a public server.
- An office of 200 people behind one NAT shares one public IP, so an IP rate limiter blocks everyone.

## Watch Out
- NAT is not a proxy: it rewrites IP and port in packet headers. A proxy terminates your connection and opens a new one.
- `req.ip` often isn't the real client when NAT or proxies sit in front.

## Key Takeaways
- NAT maps (private IP, port) to (public IP, port).
- Outbound creates the mapping; unsolicited inbound is dropped.
- Many users can share one public IP.

## Remember
NAT is a router keeping a table so replies find their way back.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [HowStuffWorks: NAT, how network address translation works](https://www.howstuffworks.com/nat.htm) · credit: HowStuffWorks
- [Cisco: how private networks connect to public networks via NAT](https://www.cisco.com/c/en/us/products/routers/network-address-translation.html) · credit: Cisco
