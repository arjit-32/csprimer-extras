# IP Address — What Does an IP Address Actually Identify?

- **Series:** Core CS → Computer Networks (#4)
- **Why it matters:** Understand IP networking.

## Overview
An IP address identifies a network **interface** and the network it sits on, not a person and not necessarily one machine. It lets routers deliver packets across many networks. IPv4 uses 32 bits (`192.168.1.10`), IPv6 uses 128 bits (`2001:db8::1`).

## How It Works
- An IPv4 address is 4 bytes (0-255 each), split into a **network part** and a **host part**.
- Routers forward by the network part using routing tables; they don't need to know each host.
- A machine with several interfaces (Wi-Fi, Ethernet, VPN) has several IPs. One IP can also be shared by many devices (NAT) or many servers (load balancer, anycast).
- IPs are usually assigned dynamically (DHCP), so they change when you move networks.

## Example
```js
app.get('/ip', (req, res) => res.json({ ip: req.ip }));
```
- `req.socket.remoteAddress` is the other end of the TCP connection, which may be a proxy or load balancer.
- Behind a proxy, set `app.set('trust proxy', 1)` so `req.ip` reads `X-Forwarded-For`.

## Watch Out
- An IP is a location, not an identity: your phone's IP changes between Wi-Fi and mobile data, and an office shares one public IP.
- Rate limiting by IP is a weak signal: it can block a whole office or miss a user rotating IPs.

## Remember
An IP identifies where an interface sits in the network, not who is using it.

## Script Overview
- **Hook:** "Does an IP address identify you? Not really."
  - Show: Face-to-camera, then your public IP typed into a lookup page.
- **Point 1:** "It identifies a network interface and its network, split into network and host parts."
  - Show: Text overlay of 192.168.1.10 with the first three bytes marked as network.
- **Point 2:** "One machine can have many IPs, and one IP can serve many machines."
  - Show: Text overlay listing Wi-Fi, Ethernet and VPN IPs, then NAT and load balancer.
- **Point 3:** "IPs change when you change networks."
  - Show: Terminal showing the IP before and after switching Wi-Fi to a hotspot.
- **Example:** "Behind a proxy, req.ip needs trust proxy to show the real client."
  - Show: The `/ip` code block, then terminal output with and without `trust proxy`.
- **Takeaway:** "An IP is where an interface sits, not who is using it."
  - Show: Face-to-camera with text overlay of the Remember line.
