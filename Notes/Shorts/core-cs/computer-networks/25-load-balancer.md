# How Does One Domain Reach 100 Servers?

- **Series:** Core CS → Computer Networks (#25)
- **Why it matters:** Understand traffic distribution and scalability.

## Overview
A load balancer spreads incoming requests across multiple servers. One server has limited capacity and is a single point of failure; a load balancer lets you scale horizontally and survive failures.

## Diagram
```text
                       +--> Server A  (healthy)
 Client --> [ Load   ] +--> Server B  (healthy)
            [Balancer]  X   Server C  (failed health check, skipped)

 One address in front; health checks: GET /health
 Picks by: round robin / least connections / hash
```
*The balancer picks among healthy backends and skips failed ones.*

## How It Works
- Clients connect to one address (the balancer's); it picks a backend per connection or request.
- Common algorithms: **round robin**, **least connections**, **hashing** (e.g. by client IP).
- **Health checks** (e.g. `GET /health`) remove failing servers from rotation until they recover.
- **Layer 4** balancers route by IP and port; **Layer 7** balancers read HTTP, route by path or host, and can terminate TLS.

## Example
```js
app.get('/health', (req, res) => res.sendStatus(200));
```
- Run Express on 3 servers behind an ALB, NGINX or HAProxy, with this endpoint.
- In-memory `express-session` breaks when a login hits server A and the next request hits B. Use Redis or JWTs.

## Watch Out
- DNS round robin returns multiple IPs but has no health checks and clients cache answers.
- It forces stateless services. Node's `cluster` module only spreads connections across processes on one machine.

## Key Takeaways
- One address in front, many servers behind.
- Health checks keep traffic off dead servers.
- Keep services stateless or share state.

## Remember
One address in front, many servers behind, and a health-checked chooser in the middle.
