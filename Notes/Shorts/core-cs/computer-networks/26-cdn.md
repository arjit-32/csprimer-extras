# Why Does a CDN Make Websites Faster?

- **Series:** Core CS → Computer Networks (#26)
- **Why it matters:** Understand caching and global content delivery.

## Overview
A Content Delivery Network (CDN) is a globally distributed network of cache servers (edge servers). Distance creates latency, and no bandwidth upgrade beats the speed of light. A CDN serves content from near the user and takes load off your origin.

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
- Your domain points at the CDN (DNS or CNAME); DNS or anycast routing sends each user to a nearby edge.
- **Hit:** the edge has the file and returns it, with no trip to your origin.
- **Miss:** the edge fetches from origin, stores it and serves it; the next nearby user gets a hit.
- Your headers control caching, e.g. `Cache-Control: public, max-age=31536000, immutable` for fingerprinted assets.

## Example
```js
app.use('/assets', express.static('dist', { maxAge: '1y', immutable: true }));
```
- Use hashed filenames (`app.3f9a1c.js`) so a new deploy gets new URLs and bypasses stale caches.
- For user-specific responses use `private` or `no-store`.

## Watch Out
- A CDN is a distributed set of caching reverse proxies; the browser cache is private to one user.
- Never let a CDN cache personalized responses, or one user's data leaks to another.

## Key Takeaways
- A CDN serves content from an edge near the user.
- Hits skip your origin entirely.
- Cache static assets long, personal data never.

## Remember
A CDN moves content closer to the user, and the best request is the one that never reaches your server.
