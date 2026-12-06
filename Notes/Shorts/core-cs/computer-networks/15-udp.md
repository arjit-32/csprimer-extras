# Why Would Anyone Use UDP?

- **Series:** Core CS → Computer Networks (#15)
- **Why it matters:** Understand speed versus reliability trade-offs.

## Overview
UDP (User Datagram Protocol) sends independent messages called datagrams with no connection, no acknowledgements and no retransmission. TCP's guarantees cost handshakes, waiting and retransmits. For some traffic a late packet is worse than a lost one, so UDP skips all of it.

## How It Works
- The header is just 8 bytes: source port, destination port, length, checksum.
- No handshake: the sender fires a datagram at an IP and port immediately.
- No ordering, retransmission or delivery guarantee. Datagrams can be lost, duplicated or reordered.
- Message boundaries are preserved: one `send` arrives as one datagram, not as a byte stream.

## Example
Express cannot use UDP (HTTP/1.1 and HTTP/2 run over TCP), but Node's built-in `dgram` module can, e.g. for StatsD metrics. Sending a metric is fire and forget: losing one data point is fine, blocking the request is not.

```js
const dgram = require('node:dgram');
const sock = dgram.createSocket('udp4');
sock.send('page_views:1|c', 8125, '127.0.0.1', () => sock.close());
```

## Watch Out
- **Commonly confused with TCP:** TCP is a reliable, ordered byte stream; UDP is unreliable, unordered messages.
- If you need reliability on UDP, you build it in the application (QUIC, under HTTP/3, does exactly this).
- UDP is not a worse TCP, it is a different trade-off: DNS, video calls, games and streaming rely on it.

## Remember
UDP trades guarantees for speed: send it now, and if it gets lost, move on.

## Script Overview
- **Hook:** "TCP guarantees delivery, so why does half the internet skip it?"
  - Show: Face-to-camera, then text overlay: "TCP = reliable, UDP = ???"
- **Point 1:** "UDP just fires small independent datagrams: no handshake, no acks, no retransmits."
  - Show: Text overlay listing the 8-byte header fields: source port, destination port, length, checksum.
- **Point 2:** "In a video call, a retransmitted audio packet arrives too late to matter."
  - Show: Face-to-camera with a text overlay: "late = useless".
- **Point 3:** "Fresh beats perfect. If you need reliability, build only what you need, like QUIC."
  - Show: Text overlay: DNS, games, video calls, QUIC.
- **Example:** "Node's dgram sends a metric in one fire-and-forget call."
  - Show: Terminal with the dgram code block from this file, highlighting the send line.
- **Takeaway:** "UDP trades guarantees for speed: send it now, and if it's lost, move on."
  - Show: Face-to-camera with the Remember line as a text overlay.
