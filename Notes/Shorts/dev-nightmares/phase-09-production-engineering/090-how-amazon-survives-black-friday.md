# How Amazon Survives Black Friday

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#90)
- **Why it matters:** High-traffic design combines the whole series: caching, queues, scaling, limits, and graceful degradation.

## Overview
Surviving huge traffic combines the whole series: scaling, caching, queues, limits and graceful degradation. Adding servers only helps if the rest of the design lets them.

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
- Misconception: surviving huge traffic just means adding more servers.
- These are general patterns, not a description of Amazon's internals.
- Scale and cache: stateless services behind load balancers with autoscaling (plus pre-scaling for known events); CDN and Redis caches; read replicas and sharding.
- Absorb and protect: queues for spikes and async work; rate limiting and load shedding; timeouts, retries with backoff and circuit breakers so one failing dependency doesn't cascade.
- Degrade and prepare: turn off recommendations before checkout; load test ahead of the event.
- Core ideas: remove single points of failure, avoid work on the hot path, decide in advance what to sacrifice.

## Example
```js
// load shedding: refuse early rather than collapse
let inFlight = 0;
app.use((req, res, next) => {
  if (inFlight >= 500) return res.status(503).set('Retry-After', '5').end();
  inFlight++;
  res.on('finish', () => inFlight--);
  next();
});
```
Over the limit, return 503 with `Retry-After` immediately; fast failure for some beats slow failure for all. `finish` doesn't fire if the client disconnects early, so production code would also handle `close`.

## Watch Out
- Outages usually come from overload cascading: slow dependency, queued requests, memory exhaustion, total outage.
- More capacity without caching, queues or limits just moves the bottleneck.

## Remember
Scale out, cache, queue, limit and degrade gracefully; plan the failure before the traffic arrives.

## Script Overview
- **Hook:** "Surviving Black Friday isn't about having more servers."
  - Show: Face-to-camera, then a text overlay: "More servers != survival".
- **Point 1:** "Cache so the database sees less traffic, and queue the slow work."
  - Show: The Diagram: the cache, queue and workers path.
- **Point 2:** "Rate limit and shed load when you're overloaded."
  - Show: Diagram: highlight the rate limit and load shed step.
- **Point 3:** "Turn off nonessential features before checkout breaks."
  - Show: Diagram: highlight the degrade line at the bottom.
- **Example:** "Middleware that returns 503 with Retry-After past 500 in-flight requests."
  - Show: The code block in Example; highlight the `inFlight >= 500` check.
- **Takeaway:** "Don't just add capacity; design how your system fails."
  - Show: Face-to-camera with the Remember line as a text overlay.
