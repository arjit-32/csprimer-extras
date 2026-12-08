# IP Address — What Does an IP Address Actually Identify?

- **Series:** Core CS → Computer Networks (#4)
- **Why it matters:** Understand IP networking.

## Overview
An IP address identifies a network **interface** and the network it sits on, not a person and not necessarily one machine. It lets routers deliver packets across networks. IPv4 uses 32 bits (`192.168.1.10`), IPv6 uses 128 bits (`2001:db8::1`).

## How It Works
- An IPv4 address is 4 bytes (0-255 each), split into a **network part** and a **host part**.
- Routers forward by the network part using routing tables; they don't track each host.
- A machine with several interfaces (Wi-Fi, Ethernet, VPN) has several IPs. One IP can also be shared by many devices (NAT) or many servers (load balancer, anycast).
- IPs are usually assigned by DHCP, so they change when you change networks.

## Example
```js
app.set('trust proxy', 1);                       // only if behind a proxy
app.get('/ip', (req, res) => res.json({ ip: req.ip }));
```
- `req.socket.remoteAddress` is the other end of the TCP connection, which may be a proxy.
- With `trust proxy`, `req.ip` reads `X-Forwarded-For`.

## Watch Out
- An IP is a location, not an identity: your phone's IP changes between Wi-Fi and mobile data, and an office shares one public IP.
- Rate limiting by IP is a weak signal: it can block a whole office or miss a user rotating IPs.

## Key Takeaways
- An IP names an interface's place in a network.
- Routers use the network part to forward.
- Never treat an IP as a person.

## Remember
An IP identifies where an interface sits in the network, not who is using it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Oracle: IP address structure, network part vs host part of 129.144.50.56](https://docs.oracle.com/cd/E19683-01/806-4075/6jd69oaa2/index.html) · credit: Oracle
