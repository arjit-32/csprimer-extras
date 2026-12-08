# Why Would Anyone Use UDP?

- **Series:** Core CS → Computer Networks (#15)
- **Why it matters:** Understand speed versus reliability trade-offs.

## Overview
UDP (User Datagram Protocol) sends independent messages called datagrams with no connection, no acknowledgements and no retransmission. TCP's guarantees cost handshakes, waiting and retransmits. For some traffic a late packet is worse than a lost one, so UDP skips all of it.

## How It Works
- The header is just 8 bytes: source port, destination port, length, checksum.
- No handshake: the sender fires a datagram at an IP and port immediately.
- No ordering, retransmission or delivery guarantee; datagrams can be lost, duplicated or reordered.
- Message boundaries are preserved: one `send` is one datagram.

## Example
Node's `dgram` module sends UDP, e.g. StatsD metrics. Losing one data point is fine; blocking the request is not.

```js
const dgram = require('node:dgram');
const sock = dgram.createSocket('udp4');
sock.send('page_views:1|c', 8125, '127.0.0.1', () => sock.close());
```

## Watch Out
- UDP is not a worse TCP, it is a different trade-off: DNS, video calls, games and streaming rely on it.
- If you need reliability on UDP, you build it yourself (QUIC, under HTTP/3, does exactly this).

## Key Takeaways
- UDP is connectionless: send now, no guarantees.
- Use it when late is worse than lost.
- Reliability on top of UDP is your job.

## Remember
UDP trades guarantees for speed: send it now, and if it gets lost, move on.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [UBC lecture notes: UDP and TCP headers reproduced from RFC 768 and RFC 793](https://people.ece.ubc.ca/edc/4550.fall2017/lec15.pdf) · credit: University of British Columbia
