# Why Does a CDN Make Websites Faster?

- **Series:** Core CS → Computer Networks (#26)
- **Why it matters:** Understand caching and global content delivery.

## Overview
A Content Delivery Network (CDN) is a globally distributed network of cache servers (edge servers or points of presence). Distance creates latency, and no bandwidth upgrade beats the speed of light. A CDN serves content from near the user and takes load off your origin.

## Diagram
```text
 User (Paris) --> Edge Paris --hit---> file returned
 User (Tokyo) --> Edge Tokyo --miss--> Origin (far away)
                     ^                      |
                     +---- store a copy <---+
 Next Tokyo user: hit, origin never contacted
```
*Edges answer from cache; only a miss travels to the origin.*

## How It Works
- The domain points at the CDN (via DNS or CNAME); routing, typically DNS or anycast, sends each user to a nearby edge.
- **Cache hit:** the edge already has the file and returns it with no trip to your origin.
- **Cache miss:** the edge fetches from origin, stores it, and serves it; the next nearby user gets a hit.
- Your headers control caching: `Cache-Control: public, max-age=31536000, immutable` for fingerprinted assets, `s-maxage` for shared caches.
- Content can be purged. Many CDNs also add TLS, DDoS protection and edge compute.

## Example
Serve JS, CSS and images through a CDN with hashed filenames (`app.3f9a1c.js`) so they cache for a year; new filenames bypass stale caches after a deploy. For user-specific responses use `private` or `no-store` so one user's data is never cached and leaked to another.

```js
app.use('/assets', express.static('dist', { maxAge: '1y', immutable: true }));
```

## Watch Out
- **Commonly confused with reverse proxy:** a CDN is a geographically distributed set of caching reverse proxies; a single NGINX is one location.
- **Commonly confused with browser cache:** the browser cache is private to one user.
- Never let a CDN cache personalised responses.

## Remember
A CDN moves the content closer to the user, and the best request is the one that never reaches your server.

## Script Overview
- **Hook:** "No bandwidth upgrade can beat the speed of light. So how do CDNs get faster?"
  - Show: Face-to-camera, then the CDN diagram.
- **Point 1:** "Distance causes latency, so a CDN serves content from an edge near the user."
  - Show: Diagram: highlight the two User to Edge arrows.
- **Point 2:** "A hit returns immediately; a miss fetches from origin and stores a copy."
  - Show: Diagram: highlight the hit line, then the miss and store lines.
- **Point 3:** "Your Cache-Control headers decide what gets cached and for how long."
  - Show: Text overlay: Cache-Control: public, max-age=31536000, immutable.
- **Example:** "Hashed asset filenames cached for a year; private or no-store for user data."
  - Show: Code block with the express.static line, plus a text overlay of app.3f9a1c.js.
- **Takeaway:** "The best request is the one that never reaches your server."
  - Show: Face-to-camera with the Remember line as a text overlay.
