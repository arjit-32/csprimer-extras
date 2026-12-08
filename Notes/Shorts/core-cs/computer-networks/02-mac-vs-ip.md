# MAC Address vs IP Address

- **Series:** Core CS → Computer Networks (#2)
- **Why it matters:** Understand hardware and logical addressing.

## Overview
A **MAC address** (48 bits, e.g. `3c:22:fb:12:ab:cd`) identifies a network interface on the local link (Layer 2). An **IP address** (e.g. `192.168.1.10`) identifies a host's place in a network (Layer 3) and is routable worldwide. MAC gets a frame to the next device; IP gets a packet across many networks.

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
- A MAC is set by the card's manufacturer (the first half identifies the vendor), though operating systems can randomize it.
- An IP is assigned by the network (usually DHCP) and changes when you change networks.
- Source and destination **IP** stay the same end to end.
- **MAC** pairs are rewritten at every hop, since each router sends to the next hop's MAC.

## Example
```js
os.networkInterfaces(); // each interface with its MAC and IP addresses
```
- A phone calls your Express API across several routers. `req.socket.remoteAddress` is an IP.
- Your server never sees the phone's MAC; it was replaced at the first router.

## Watch Out
- MAC is flat (no location), so it can't be routed globally. IP is hierarchical, so routers forward by prefix.
- Don't rate-limit a public API by MAC. Use IP, user ID or API key.

## Key Takeaways
- MAC works hop to hop on one local link.
- IP works end to end across networks.
- Routers rewrite the MAC at every hop but never the IP.

## Remember
MAC is the hop-to-hop street address; IP is the end-to-end destination.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Ubiquiti: topology showing MAC addresses changing hop to hop while IP stays the same](https://help.ui.com/hc/en-us/articles/115005984408-Intro-to-Networking-Address-Resolution-Protocol-ARP) · credit: Ubiquiti
- [TechTarget: MAC vs IP address, with an illustration of a device's IP and MAC](https://www.techtarget.com/it-infrastructure/answer/MAC-address-vs-IP-address-Whats-the-difference) · credit: TechTarget
