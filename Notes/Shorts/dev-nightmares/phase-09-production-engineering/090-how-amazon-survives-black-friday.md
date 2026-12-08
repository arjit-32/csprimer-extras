# How Amazon Survives Black Friday

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#90)
- **Why it matters:** High-traffic design combines the whole series: caching, queues, scaling, limits, and graceful degradation.

## Overview
Surviving huge traffic combines scaling, caching, queues, limits and graceful degradation. These are general patterns, not a description of Amazon's internals.

## Diagram
```text
 users --> CDN/cache --> load balancer (autoscaled, stateless)
                               |
       rate limit / load shed -+-> app --> queue --> workers
                               |
                    cache (Redis) --> DB (replicas, shards)
 timeouts + circuit breakers around every dependency
 degrade: switch off recommendations first, protect checkout
```
*Scaling, caching, queues, limits and degradation work together.*

## How It Works
- Scale and cache: stateless services with autoscaling (pre-scaled for known events), CDN and Redis caches, read replicas.
- Absorb and protect: queues for spikes, rate limiting and load shedding, timeouts and circuit breakers so one failing dependency doesn't cascade.
- Degrade and prepare: turn off recommendations before checkout; load test ahead of the event.
- Decide in advance what to sacrifice.

## Example
```js
let inFlight = 0;
app.use((req, res, next) => {
  if (inFlight >= 500) return res.status(503).set('Retry-After', '5').end();
  inFlight++; res.on('close', () => inFlight--);
  next();
});
```
- Over the limit, fail fast with 503; fast failure for some beats slow failure for all.

## Watch Out
- Outages usually come from overload cascading: slow dependency, queued requests, memory exhaustion, total outage.
- More capacity without caching, queues or limits just moves the bottleneck.

## Key Takeaways
- More servers alone is not a plan.
- Cache, queue, limit and isolate failures.
- Degrade non-critical features to protect checkout.

## Remember
Scale out, cache, queue, limit and degrade gracefully; plan the failure before the traffic arrives.
