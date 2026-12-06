# Why Does TCP Say Hello Three Times?

- **Series:** Core CS → Computer Networks (#16)
- **Why it matters:** Understand connection establishment.

## Overview
The TCP three-way handshake sets up a connection before any data flows. Both sides must agree they are reachable and exchange initial sequence numbers, which TCP later uses to order bytes and detect loss.

## Diagram
```text
 Client                              Server
   |---- SYN (seq = x) ---------------->|
   |<--- SYN-ACK (seq = y, ack = x+1) --|
   |---- ACK (ack = y+1) -------------->|
   |                                    |
   |====== connection established =====|
   |---- first data byte -------------->|
```
*The three-way handshake: each side announces its sequence number and gets it acknowledged.*

## How It Works
- **SYN:** the client sends its initial sequence number (say `x`).
- **SYN-ACK:** the server replies with its own number (`y`) and acknowledges `x + 1`.
- **ACK:** the client acknowledges `y + 1`. The connection is established.
- Three steps is the minimum: each side needs one SYN and one ACK, and the server's SYN and ACK share a packet.
- Closing is separate: a FIN/ACK exchange (four-step teardown).

## Example
A `fetch` to a new HTTPS server pays DNS, then the TCP handshake (1 round trip), then TLS, then the request. Keep-alive reuses the connection and skips the repeat cost.

```js
const https = require('node:https');
const agent = new https.Agent({ keepAlive: true }); // reuse connections
https.get('https://example.com', { agent });
```

## Watch Out
- **Commonly confused with TLS:** the TCP handshake only opens the connection; TLS runs after it, on top, to negotiate encryption. HTTPS pays for both.
- The handshake costs one full round trip before the first data byte, and is the target of SYN flood attacks.
- With `server.listen(3000)` the OS completes handshakes; connections wait in the kernel's accept queue until Node accepts.

## Remember
SYN, SYN-ACK, ACK: each side proves it can hear and be heard, and agrees where counting starts.

## Script Overview
- **Hook:** "Before your browser sends one byte of data, it swaps three messages. Why three?"
  - Show: Face-to-camera, then the handshake diagram appearing line by line.
- **Point 1:** "The client sends SYN, the server answers SYN-ACK, the client sends ACK."
  - Show: Diagram: highlight each arrow in turn.
- **Point 2:** "Each side must announce its number and hear it confirmed; the server merges two steps."
  - Show: Diagram: circle the SYN-ACK line with a text overlay: "2 messages in 1".
- **Point 3:** "That costs one round trip, and TLS only starts after it."
  - Show: Text overlay: "DNS > TCP > TLS > request".
- **Example:** "Every new HTTPS connection pays this cost; keep-alive reuses the connection."
  - Show: Terminal with the keepAlive agent code block from this file.
- **Takeaway:** "SYN, SYN-ACK, ACK: each side proves it can talk and listen, and agrees where to start counting."
  - Show: Diagram with the Remember line as a text overlay.
