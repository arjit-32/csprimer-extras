# Port — IP Finds the Machine. Port Finds the Application.

- **Series:** Core CS → Computer Networks (#12)
- **Why it matters:** Understand how network traffic reaches applications.

## Overview
A port is a 16-bit number (0-65535) that, with the protocol (TCP or UDP), tells a machine which application should receive incoming traffic. A machine has one IP but runs many network programs, so IP alone can't pick the program.

## How It Works
- TCP/UDP put source and destination ports in their header.
- A server **listens** on a port (HTTP 80, HTTPS 443, SSH 22, PostgreSQL 5432) and the OS delivers matching traffic to that process.
- A client gets a temporary **ephemeral port** as source (IANA suggests 49152-65535; Linux commonly uses 32768-60999).
- A connection is `(src IP, src port, dst IP, dst port)` plus protocol, so one server port serves thousands of clients.

## Example
```js
app.listen(process.env.PORT || 3000);
```
- Tells the OS: send TCP traffic for this port to this process.
- A second app on the same port fails with `EADDRINUSE`.
- Docker `-p 8080:3000` maps host port 8080 to container port 3000.

## Watch Out
- TCP port 53 and UDP port 53 are separate. Ports 0-1023 are well-known and usually need elevated privileges to bind on Unix-like systems.
- "Connection refused" means the machine is reachable but nothing listens on that port.

## Key Takeaways
- IP picks the machine; port picks the program.
- Servers listen on fixed ports; clients use temporary ones.
- "Connection refused" means no listener.

## Remember
IP picks the machine, port picks the program.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM: TCP/IP internet addresses and ports (two hosts, ports and processes)](https://www.ibm.com/docs/en/SSGMCP_5.6.0/fundamentals/interfaces/dfhtmc0019.html) · credit: IBM
- [Cloudflare: what is a computer port](https://www.cloudflare.com/learning/network-layer/what-is-a-computer-port) · credit: Cloudflare
