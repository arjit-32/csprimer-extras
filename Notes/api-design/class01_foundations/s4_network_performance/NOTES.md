# Network Performance

## 1. Latency Breakdown
Total time = DNS + connection setup + request travel + server processing + response travel.
- **RTT** (round-trip time): there and back. Light in fibre gives a hard floor; distance matters.
- **Bandwidth** = how much per second. **Latency** = how long one trip takes. They are different problems.

## 2. Handshake Costs
| Step | Cost |
| :--- | :--- |
| TCP handshake | 1 RTT |
| TLS 1.3 handshake | 1 RTT |
| The request itself | 1 RTT + server time |

- Example with RTT = 50 ms: fresh HTTPS connection ~ 50 (TCP) + 50 (TLS) + 50 (request) = **150 ms** + server time.
- A reused (keep-alive) connection skips both handshakes: ~ 50 ms + server time.

## 3. Bandwidth-Delay Product
`BDP = bandwidth x RTT` = bytes "in flight" needed to fill the pipe.
- 100 Mbit/s x 50 ms = 12.5 MB/s x 0.05 s = **625 KB**.
- If the TCP window is smaller than BDP, you cannot use the full bandwidth.

## 4. Gotchas
- Reuse connections (keep-alive, HTTP/2), fewer round trips beats faster code.
- Many small sequential calls cost RTT each; batch or parallelise.
- Put servers/CDN near users to lower RTT.

Demo: `node NetworkPerformanceDemo.js`
