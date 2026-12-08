# The Network Can Slow You Down

- **Series:** Core CS → Computer Networks (#18)
- **Why it matters:** Understand how TCP handles network congestion.

## Overview
Congestion control makes TCP senders adapt to the capacity of the network between them, not just the receiver. If everyone sent at full speed, router queues would overflow, packets would drop, retransmits would add load, and throughput would collapse.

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
- The sender keeps a **congestion window (cwnd)** and sends at most `min(cwnd, receive window)`.
- **Slow start:** cwnd starts small (about 10 segments on modern systems) and roughly doubles each round trip.
- **Congestion avoidance:** after a threshold or first loss, cwnd grows about one segment per round trip.
- **On loss**, cwnd is cut sharply (Reno halves it on duplicate ACKs; CUBIC and BBR differ) and probing resumes.

## Example
- A fresh connection to your API starts in slow start, so the first response is window-limited even on fast internet.
- Keep-alive connections have a grown window, so later responses go faster.
- The OS controls this, not Node. You help with keep-alive and HTTP/2.

## Watch Out
- Flow control is the receiver's buffer; congestion control is the network's capacity. The sender enforces both.
- One short TCP connection may never fill a fast link, so reusing connections improves throughput.

## Key Takeaways
- TCP probes for the network's limit and backs off on loss.
- New connections start slow.
- Reuse connections to keep the window grown.

## Remember
TCP probes for the network's limit: speed up until something drops, back off, repeat.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Univ. of Aberdeen lecture slides: TCP congestion control (cwnd vs RTT plot)](https://erg.abdn.ac.uk/useRS/gorry/couRSe/docs/TCP-CC.pdf) · credit: University of Aberdeen
