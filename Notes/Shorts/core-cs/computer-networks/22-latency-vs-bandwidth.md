# Fast Internet Isn't Just About Bandwidth

- **Series:** Core CS → Computer Networks (#22)
- **Why it matters:** Understand network performance.

## Overview
**Latency** is how long one piece of data takes to get from A to B (often measured as round-trip time, RTT, in ms). **Bandwidth** is how much data can be sent per second (Mbps or Gbps). They measure different things, and either can be the bottleneck.

## How It Works
- Latency has a hard floor: light in fiber travels roughly 200,000 km/s, so crossing an ocean takes tens of milliseconds regardless of plan.
- Bandwidth is the width of the pipe; latency is its length.
- Small requests (an API call) are latency-bound; large transfers (a video) are bandwidth-bound.
- Each new connection adds round trips: DNS, TCP, TLS, then the request.

## Example
10 sequential API calls at 100 ms RTT cost at least 1 second of waiting while barely moving any data. Fix with fewer calls, parallel calls, keep-alive, or a CDN.

```js
const [user, orders] = await Promise.all([getUser(id), getOrders(id)]); // 1 wait, not 2
```

## Watch Out
- Bandwidth is link capacity; throughput is what you actually achieve, often lower due to latency, loss and congestion control.
- Upgrading bandwidth won't fix a chatty API. Compression helps bandwidth-bound responses, not latency-bound ones.

## Key Takeaways
- Bandwidth is capacity; latency is delay.
- Most API slowness is round trips, not bandwidth.
- Cut round trips, move closer, reuse connections.

## Remember
Bandwidth is how wide the pipe is, latency is how long it is, and a wider pipe doesn't make it shorter.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Kentik: latency vs throughput vs bandwidth](https://www.kentik.com/kentipedia/latency-vs-throughput-vs-bandwidth/) · credit: Kentik
- [AWS: the difference between throughput and latency](https://aws.amazon.com/compare/the-difference-between-throughput-and-latency) · credit: Amazon Web Services
