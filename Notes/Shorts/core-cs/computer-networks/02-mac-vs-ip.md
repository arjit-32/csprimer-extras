# MAC Address vs IP Address

- **Series:** Core CS → Computer Networks (#2)
- **Why it matters:** Understand hardware and logical addressing.

## Overview
A **MAC address** (48 bits, e.g. `3c:22:fb:12:ab:cd`) identifies a network interface on the local link (Layer 2). An **IP address** (e.g. `192.168.1.10`) identifies a host's position in a network (Layer 3) and is routable worldwide. MAC gets a frame to the next device; IP gets a packet across many networks.

## Diagram
```text
  Phone            Router A          Router B         Server
 IP: P  ----------------------------------------------> IP: S
 hop 1:  MAC phone -> MAC A
 hop 2:            MAC A  -> MAC B
 hop 3:                      MAC B -> MAC server

 IP src/dst (P -> S): same on every hop
 MAC src/dst: rewritten at every hop
```
*The IP pair stays fixed; the MAC pair changes at each hop.*

## How It Works
- A MAC is assigned to the network card by the manufacturer (the first half identifies the vendor). It is mostly fixed, though operating systems can randomize or change it.
- An IP is assigned by the network (usually via DHCP) and changes when you change networks.
- A packet keeps the same source and destination **IP** end to end.
- **MAC** addresses are rewritten at every hop: each router sets its own MAC as source and the next hop's MAC as destination.

## Example
```js
os.networkInterfaces(); // lists each interface with its mac and IP addresses
```
- A request from a phone to your Express API crosses several routers. `req.socket.remoteAddress` is an IP.
- Your server never sees the phone's MAC; it was replaced at the first router.

## Watch Out
- MAC is flat (no location info), so it can't be routed globally. IP is hierarchical (network + host), so routers forward by prefix.
- Blocking or rate-limiting by MAC makes no sense for a public API. Use IP, user ID or API key.

## Remember
MAC is the hop-to-hop street address; IP is the end-to-end destination.

## Script Overview
- **Hook:** "Your device has two addresses. Why?"
  - Show: Face-to-camera, then `os.networkInterfaces()` output in a terminal showing a MAC and an IP.
- **Point 1:** "A MAC names the network card on the local link, set by the manufacturer."
  - Show: Text overlay of a MAC like 3c:22:fb:12:ab:cd with the vendor half highlighted.
- **Point 2:** "An IP says where you sit in a network, and it changes when you change networks."
  - Show: Text overlay of 192.168.1.10 switching to another network range.
- **Point 3:** "IP stays the same end to end. MAC gets rewritten at every hop."
  - Show: The Diagram, traced hop by hop.
- **Example:** "Your Express server sees the phone's IP, never its MAC."
  - Show: Terminal printing `req.socket.remoteAddress`, beside the Diagram.
- **Takeaway:** "MAC is the hop-to-hop address; IP is the end-to-end destination."
  - Show: Face-to-camera with text overlay of the Remember line.
