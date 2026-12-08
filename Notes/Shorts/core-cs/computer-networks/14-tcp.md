# TCP — What Does TCP Actually Guarantee?

- **Series:** Core CS → Computer Networks (#14)
- **Why it matters:** Understand reliable communication.

## Overview
TCP (Transmission Control Protocol) gives applications a **reliable, ordered byte stream** on top of IP, which only offers best-effort delivery (packets can be lost, duplicated or reordered). HTTP, HTTPS, SSH and most database protocols rely on it.

## How It Works
- **Setup:** three-way handshake (`SYN`, `SYN-ACK`, `ACK`); teardown with `FIN`/`ACK`.
- **Reliability:** bytes are numbered; the receiver ACKs; unacknowledged data is retransmitted after a timeout.
- **Ordering and integrity:** the receiver reorders segments and checks a checksum.
- **Control:** flow control (receiver's window) and congestion control keep the sender from overwhelming the receiver or the network.

## Example
```js
const http = require('http');
const agent = new http.Agent({ keepAlive: true }); // reuse TCP connections
```
- Every HTTP request needs a TCP connection; the handshake costs a round trip, so reuse it.
- A drop mid-response shows up as `ECONNRESET` or a timeout.

## Watch Out
- TCP guarantees neither delivery time nor message boundaries: one `send` can arrive as many chunks, or merged.
- An ACK means the remote OS got the bytes, not that the app handled them. Set timeouts and keepalives to catch dead peers.

## Key Takeaways
- TCP gives complete, in-order bytes, or an error.
- It never promises speed or message boundaries.
- Reuse connections to avoid repeated handshakes.

## Remember
TCP promises your bytes arrive complete and in order, or you get an error, but never how fast.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [EventHelix: TCP high-level sequence diagram (handshake, data transfer, teardown)](https://www.eventhelix.com/networking/tcp/tcp-high-level-sequence-diagram.pdf) · credit: EventHelix
- [Loyola Univ. Chicago, An Introduction to Computer Networks: TCP transport basics](https://intronetworks.cs.luc.edu/current/html/tcpA.html) · credit: Loyola University Chicago (intronetworks)
