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
- Clients connect to one address (the balancer's, via DNS); it picks a backend per connection or request.
- Common algorithms: **round robin**, **least connections**, and **hashing** (e.g. by client IP).
- **Health checks** poll each backend (e.g. `GET /health`); failing servers leave rotation and return when healthy.
- **Layer 4** balancers route by IP and port (fast); **Layer 7** balancers read HTTP, route by path, host or header, and can terminate TLS.
- In-memory session state needs **sticky sessions**, or move state to a shared store like Redis.

## Example
Run Express on 3 servers behind an AWS ALB, NGINX or HAProxy and expose a health endpoint. A login on server A then a request on server B breaks in-memory `express-session`; use Redis or JWTs.

```js
app.get('/health', (req, res) => res.sendStatus(200));
```

## Watch Out
- **Commonly confused with DNS round robin:** it returns multiple IPs but has no health checks and clients cache answers.
- A load balancer is a reverse proxy whose job is distribution and failover.
- It forces you to write stateless services. Node's `cluster` module only spreads connections across processes on one machine.

## Remember
One address in front, many servers behind, and a health-checked chooser in the middle.

## Script Overview
- **Hook:** "How does one domain reach 100 servers?"
  - Show: Face-to-camera, then the load balancer diagram.
- **Point 1:** "A load balancer picks a backend per request: round robin, least connections or hashing."
  - Show: Diagram: highlight the Picks by line.
- **Point 2:** "Health checks remove failing servers and add them back when healthy."
  - Show: Diagram: highlight Server C and the health check line.
- **Point 3:** "Layer 4 routes by IP and port; layer 7 reads HTTP."
  - Show: Text overlay: L4 = IP and port, L7 = path, host, header.
- **Example:** "Servers behind it must be stateless: in-memory sessions break, so use Redis or JWTs."
  - Show: Code block with the /health route, plus a text overlay about login on A, request on B.
- **Takeaway:** "One address in front, many servers behind, a health-checked chooser in the middle."
  - Show: Diagram with the Remember line as a text overlay.
