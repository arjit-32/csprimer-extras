# Why Does TCP Say Hello Three Times?

- **Series:** Core CS → Computer Networks (#16)
- **Why it matters:** Understand connection establishment.

## Overview
The TCP three-way handshake sets up a connection before any data flows. Both sides confirm they are reachable and exchange initial sequence numbers, which TCP later uses to order bytes and detect loss.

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
*Each side announces its sequence number and gets it acknowledged.*

## How It Works
- **SYN:** the client sends its initial sequence number `x`.
- **SYN-ACK:** the server sends its own number `y` and acknowledges `x + 1`.
- **ACK:** the client acknowledges `y + 1`. Connection established.
- Three is the minimum: each side needs a SYN and an ACK, and the server's two share one packet.

## Example
A `fetch` to a new HTTPS server pays DNS, then the TCP handshake (1 round trip), then TLS, then the request. Keep-alive skips the repeat cost.

```js
const https = require('node:https');
const agent = new https.Agent({ keepAlive: true });
https.get('https://example.com', { agent });
```

## Watch Out
- The TCP handshake only opens the connection; TLS runs after it to negotiate encryption. HTTPS pays for both.
- It costs a full round trip before the first data byte, and is the target of SYN flood attacks.

## Key Takeaways
- SYN, SYN-ACK, ACK sets up a connection.
- It exchanges the sequence numbers TCP counts from.
- It costs one round trip, so reuse connections.

## Remember
SYN, SYN-ACK, ACK: each side proves it can hear and be heard, and agrees where counting starts.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MDN: TCP handshake glossary entry](https://developer.mozilla.org/docs/Glossary/TCP_handshake) · credit: MDN Web Docs
- [Comer, TCP/IP vol. 1: figure 11.14, three-way handshake sequence diagram](https://www.cs.purdue.edu/homes/comer/downloads/TCP-IP_Books/TCPIP-vol1.figures/figure-11.14.pdf) · credit: Douglas Comer, Purdue
