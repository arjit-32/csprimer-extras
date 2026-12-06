# The Network Can Slow You Down

- **Series:** Core CS → Computer Networks (#18)
- **Why it matters:** Understand how TCP handles network congestion.

## Overview
Congestion control makes TCP senders adapt to the capacity of the network between them, not just the receiver. If everyone sent at full speed, router queues would overflow, packets would drop, retransmits would add load, and throughput would collapse (congestion collapse).

## Diagram
```text
 +------------+  threshold / first loss  +----------------------+
 | Slow start | -----------------------> | Congestion avoidance |
 | cwnd x2    |                          | cwnd +1 segment/RTT  |
 | per RTT    | <----------------------- |                      |
 +------------+  timeout: cwnd reset     +----------+-----------+
                                                    |  ^
                        duplicate ACKs: cut cwnd    |  |  keep probing
                        (Reno halves it)            +--+
```
*Simplified Reno-style states: grow fast, grow slowly, cut on loss, repeat.*

## How It Works
- The sender keeps a **congestion window (cwnd)**: how much data may be in flight. It sends at most `min(cwnd, receive window)`.
- **Slow start:** cwnd begins small (about 10 segments on modern systems) and roughly doubles every round trip.
- **Congestion avoidance:** after a threshold or first loss signal, cwnd grows about one segment per round trip.
- **On loss** (timeout or duplicate ACKs) the sender cuts cwnd sharply and probes again. Reno-style TCP halves it on duplicate ACKs; CUBIC and BBR vary the details.

## Example
- A fresh connection to your Express API starts in slow start, so the first response is window-limited even on fast internet.
- Keep-alive connections have already grown their window, so later responses go faster.
- Large downloads speed up over the first few round trips, then level off or dip on loss.
- Node does not control this; the OS TCP stack does. You influence it with keep-alive, HTTP/2 multiplexing and fewer, longer-lived connections.

## Watch Out
- **Commonly confused with flow control:** flow control is the receiver's buffer; congestion control is the network's capacity. Both are enforced by the sender.
- It explains why new connections start slow and why one TCP stream may not fill a fast link.
- Connection reuse improves throughput because the window stays grown.

## Remember
TCP probes for the network's limit: speed up until something drops, back off, repeat.

## Script Overview
- **Hook:** "The network itself can slow you down, and TCP knows it."
  - Show: Face-to-camera, then the congestion state diagram.
- **Point 1:** "The sender keeps a congestion window and sends at most the smaller of it and the receive window."
  - Show: Text overlay: "min(cwnd, receive window)".
- **Point 2:** "Slow start doubles the window each round trip; after loss it backs off and grows slowly."
  - Show: Diagram: trace the arrows between the two states.
- **Point 3:** "Flow control protects the receiver; congestion control protects the network."
  - Show: Text overlay with two columns: receiver / network.
- **Example:** "A fresh Express connection starts slow; keep-alive connections reuse a grown window."
  - Show: Text overlay comparing first request vs later request on one keep-alive connection.
- **Takeaway:** "TCP probes for the network's limit: speed up until something drops, back off, repeat."
  - Show: Diagram with the Remember line as a text overlay.
