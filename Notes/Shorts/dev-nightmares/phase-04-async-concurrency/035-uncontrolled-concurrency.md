# Promise.all Created a Traffic Spike

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#35)
- **Why it matters:** Mapping a big array into promises fires everything at once and can exhaust sockets, memory, rate limits and downstream services.

## Overview
`Promise.all` waits for parallel work but does not limit it. Mapping a large array into promises starts every call immediately and can flood your own dependencies.

## How It Works
- `ids.map(fetchOne)` starts every call immediately: 10,000 items means 10,000 requests at once.
- The result is pool exhaustion, 429s, memory growth and a flood against the dependency.
- Cap concurrency by processing in batches or with a limiter such as `p-limit`, which queues calls and keeps a fixed number running.

## Example
```js
// 10,000 requests at once
await Promise.all(ids.map(id => fetchUser(id)));

// At most 10 in flight
import pLimit from 'p-limit';
const limit = pLimit(10);
await Promise.all(ids.map(id => limit(() => fetchUser(id))));
```
- Both wait for all results, but the second throttles the work.

## Watch Out
- It can act as a DDoS against your own database or downstream service.
- Rate-limit errors and connection pool exhaustion are the typical symptoms.

## Key Takeaways
- `Promise.all` collects results, it does not limit anything.
- Unbounded fan-out floods your own dependencies.
- Cap in-flight work with a limiter or batches.

## Remember
Promise.all waits for parallel work, it does not limit it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [p-limit README: limiting concurrency with Promise.all](https://chromium.googlesource.com/devtools/devtools-frontend/+show/HEAD/node_modules/p-limit/readme.md) · credit: Sindre Sorhus (p-limit)
