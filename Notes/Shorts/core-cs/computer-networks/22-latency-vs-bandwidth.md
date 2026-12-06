# Fast Internet Isn't Just About Bandwidth

- **Series:** Core CS → Computer Networks (#22)
- **Why it matters:** Understand network performance.

## Overview
**Latency** is how long one piece of data takes to get from A to B (often measured as round-trip time, RTT, in ms). **Bandwidth** is how much data can be sent per second (Mbps or Gbps). They measure different things, and either can be the bottleneck.

## How It Works
- Latency has a hard floor: the speed of light in fiber (roughly 200,000 km/s). Crossing an ocean takes tens of milliseconds regardless of plan.
- Bandwidth is the width of the pipe; latency is its length.
- Small requests (an API call) are latency-dominated; large transfers (a video) are bandwidth-dominated.
- Each new connection adds round trips: DNS, TCP handshake, TLS handshake, then the request.

## Example
A page makes 10 sequential API calls at 100 ms RTT: at least 1 second of waiting with almost no data moved. Fix with fewer calls, parallel independent calls, keep-alive, or a CDN or regional deployment.

```js
const [user, orders] = await Promise.all([getUser(id), getOrders(id)]); // 1 wait, not 2
```

## Watch Out
- **Commonly confused with throughput:** bandwidth is link capacity; throughput is what you actually achieve, often lower due to latency, loss and congestion control.
- Upgrading bandwidth does not fix slow APIs; fewer round trips, closer servers and connection reuse do.
- Compression helps bandwidth-bound responses, not latency-bound ones.

## Remember
Bandwidth is how wide the pipe is, latency is how long it is, and a wider pipe doesn't make it shorter.

## Script Overview
- **Hook:** "You doubled your bandwidth and the page is still slow. Why?"
  - Show: Face-to-camera with a text overlay: "1 Gbps, still slow".
- **Point 1:** "Latency is the time for data to arrive; bandwidth is how much fits per second."
  - Show: Text overlay: pipe analogy, width = bandwidth, length = latency.
- **Point 2:** "Small API calls are latency-bound; big downloads are bandwidth-bound."
  - Show: Text overlay: API call vs video download.
- **Point 3:** "Each new connection adds round trips: DNS, TCP, TLS, then the request."
  - Show: Text overlay: four round-trip steps stacked up.
- **Example:** "Ten sequential 100 ms calls waste a second; Promise.all and fewer calls fix it."
  - Show: Code block with the Promise.all line from this file.
- **Takeaway:** "A wider pipe doesn't make it shorter."
  - Show: Face-to-camera with the Remember line as a text overlay.
