# Private vs Public IP — Why Does Your Laptop Have a Private IP?

- **Series:** Core CS → Computer Networks (#7)
- **Why it matters:** Understand private networks and internet access.

## Overview
A **public IP** is globally unique and routable on the internet. A **private IP** comes from reserved ranges (RFC 1918) that anyone can reuse inside their own network and that internet routers don't forward. IPv4 has only ~4.3 billion addresses, so private ranges let millions of networks reuse the same ones.

## How It Works
- Private IPv4 ranges: `10.0.0.0/8`, `172.16.0.0/12`, `192.168.0.0/16`.
- Other addresses are public, except special ranges like loopback `127.0.0.0/8`.
- Your router has a public IP on the internet side and a private one (often `192.168.1.1`) on the LAN.
- LAN devices get private IPs from DHCP; the router uses NAT to swap in its public IP for internet traffic.

## Example
- `app.listen(3000)` on your laptop is reachable at `192.168.1.10:3000` from your Wi-Fi, not the internet.
- To go public: deploy to a server with a public IP, use a tunnel, or set up port forwarding.
- Production pattern: the load balancer has the public IP; Express containers and the database stay private.

## Watch Out
- `127.0.0.1` is loopback: traffic never leaves your machine. A private IP is reachable by other LAN devices.
- Two home networks can both use `192.168.1.10` without conflict, since they never see each other directly.

## Key Takeaways
- Private IPs are reusable and not routed on the internet.
- Public IPs are globally unique.
- NAT connects the two.

## Remember
Private IPs only work inside your network; public IPs are how the rest of the internet finds you.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Achievable CCNA: public vs private IP addresses diagram](https://app.achievable.me/study/ccna/learn/ip-connectivity-public-vs-private-ip-addresses) · credit: Achievable
- [Netgate pfSense docs: understanding public and private IP addresses](https://docs.netgate.com/pfsense/en/latest/network/addresses.html) · credit: Netgate
