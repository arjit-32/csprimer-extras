# Private vs Public IP — Why Does Your Laptop Have a Private IP?

- **Series:** Core CS → Computer Networks (#7)
- **Why it matters:** Understand private networks and internet access.

## Overview
A **public IP** is globally unique and routable on the internet. A **private IP** comes from reserved ranges (RFC 1918) that anyone can reuse inside their own network and that internet routers don't forward. IPv4 has only ~4.3 billion addresses, so private ranges let millions of networks reuse the same ones.

## How It Works
- Private IPv4 ranges: `10.0.0.0/8`, `172.16.0.0/12`, `192.168.0.0/16`.
- Everything else (outside special ranges like loopback `127.0.0.0/8`) is public.
- Your router has a public IP on its internet side and a private IP (often `192.168.1.1`) on the LAN.
- LAN devices get private IPs from DHCP; the router uses NAT to swap in its public IP for internet traffic.
- Two home networks can both use `192.168.1.10` without conflict, as they are never directly visible to each other.

## Example
- `app.listen(3000)` on your laptop is reachable at `192.168.1.10:3000` from your Wi-Fi, not from the internet.
- To go public: deploy to a server or load balancer with a public IP, use a tunnel, or set up port forwarding.
- Production pattern: the load balancer has the public IP; Express containers and the database use private IPs only.

## Watch Out
- `127.0.0.1` is loopback: traffic never leaves your machine. A private IP is reachable by other LAN devices.
- A private IP is not reachable from the internet without NAT, port forwarding or a tunnel.

## Remember
Private IPs only work inside your network; public IPs are how the rest of the internet finds you.

## Script Overview
- **Hook:** "Why does your laptop have an IP the internet can't reach?"
  - Show: Face-to-camera, then terminal output showing 192.168.x.x.
- **Point 1:** "Private ranges are reusable and the internet doesn't route them."
  - Show: Text overlay: 10.0.0.0/8, 172.16.0.0/12, 192.168.0.0/16.
- **Point 2:** "Your router holds the public IP and uses NAT for the LAN."
  - Show: Simple sketch: laptop, router with two IPs, internet.
- **Point 3:** "Two homes can both use 192.168.1.10 with no conflict."
  - Show: Split screen of two home networks with the same IP.
- **Example:** "Your dev server works on Wi-Fi but not from outside. In production, only the load balancer is public."
  - Show: The `app.listen(3000)` code, then a sketch of a public load balancer with private containers.
- **Takeaway:** "Private IPs work inside your network; public IPs reach the world."
  - Show: Face-to-camera with text overlay of the Remember line.
