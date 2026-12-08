# TCP — What Does TCP Actually Guarantee?

- **Series:** Core CS → Computer Networks (#14)
- **Why it matters:** Understand reliable communication.

## Overview
TCP (Transmission Control Protocol) gives applications a **reliable, ordered byte stream** on top of IP, which only offers best-effort delivery (packets can be lost, duplicated or reordered). HTTP, HTTPS, SSH and most database protocols rely on it.

## How It Works
- **Setup:** three-way handshake: `SYN`, `SYN-ACK`, `ACK`.
- **Reliability:** bytes are numbered (sequence numbers); the receiver ACKs; unacknowledged data is retransmitted after a timeout.
- **Ordering and integrity:** the receiver reorders segments and uses a checksum to detect corruption.
- **Flow control:** the receiver advertises a window so the sender doesn't overwhelm it. **Congestion control** slows the sender when the network looks overloaded.
- **Teardown:** `FIN`/`ACK` exchange.

## Example
```js
const http = require('http');
const agent = new http.Agent({ keepAlive: true }); // reuse TCP connections
```
Every HTTP request needs a TCP connection (plus TLS for HTTPS); the handshake costs a round trip, so reuse connections. If a client or proxy drops mid-response you get `ECONNRESET` or a timeout.

## Watch Out
- TCP does not guarantee delivery in bounded time, or message boundaries (one `send` can arrive as many chunks, or merged).
- An ACK means the remote OS received the data, not that the app handled it.
- A dead peer may go unnoticed for a long time without timeouts or keepalives; set `server.keepAliveTimeout` and request timeouts.
- UDP has no handshake, retransmission or ordering: fast datagrams (DNS queries, video calls, games, QUIC). TCP trades some latency for reliability.

## Remember
TCP promises your bytes arrive complete and in order, or you get an error, but never promises how fast.

## Script Overview
- **Hook:** "TCP is reliable. But what does it actually guarantee?"
  - Show: Face-to-camera, then the word reliable with a question mark.
- **Point 1:** "IP is best effort. TCP adds a handshake, sequence numbers, ACKs and retransmission."
  - Show: Text overlay listing SYN, SYN-ACK, ACK, then numbered bytes.
- **Point 2:** "It also reorders data, checks integrity, and applies flow and congestion control."
  - Show: Text overlay of the four features appearing one by one.
- **Point 3:** "It does not guarantee speed, message boundaries, or that your app processed the data."
  - Show: Text overlay of three crossed-out guarantees.
- **Example:** "A keep-alive agent reuses connections, so you skip repeated handshakes."
  - Show: The `http.Agent({ keepAlive: true })` code block.
- **Takeaway:** "Bytes arrive complete and in order, or you get an error. Never a speed promise."
  - Show: Face-to-camera with text overlay of the Remember line.
