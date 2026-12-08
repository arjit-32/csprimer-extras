# What Happens When an API Request Arrives?

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#19)
- **Why it matters:** Understanding the path of a request tells you where latency, blocking, and errors can happen.

## Overview
A request does not go straight to your handler. It passes through the OS, libuv, the HTTP parser, and middleware first, and each stop can stall or fail.

## Diagram
```text
 client
   | TCP
   v
 OS accepts connection --> libuv wakes the event loop
                                   |
                                   v
                    Node HTTP parser: line, headers, body
                                   |  emits "request"
                                   v
            Express middleware 1 -> 2 -> 3 -> route handler
                                   |
 client <------- socket <---- res.end() flushes response
```
*Every stop on the path can stall, block or fail.*

## How It Works
- The OS accepts the TCP connection and libuv wakes the event loop.
- Node's HTTP parser reads the request line, headers, and body, then emits `request` with `req` and `res`.
- Express runs the middleware chain in order, then the matching route handler.
- `res.end()` flushes the response back over the socket.

## Example
```js
http.createServer((req, res) => {
  // parsed method, url, headers are ready here
  res.statusCode = 200;
  res.end("ok");
}).listen(3000);
```
- By the time this callback runs, the parser has already built `req`.

## Watch Out
- A blocked loop delays accepting connections.
- Without a body parser, `req.body` is `undefined` (or empty), and no timeout lets slow clients hold connections.

## Key Takeaways
- A request crosses the OS, libuv, the parser, and middleware before your handler.
- Each stop can stall, block, or fail.
- Know the path to find where it breaks.

## Remember
A request passes through the OS, libuv, the parser, and middleware before your handler, so know each stop.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Node.js guide: anatomy of an HTTP transaction (server, request, response flow)](https://nodejs.org/en/learn/http/anatomy-of-an-http-transaction) · credit: Node.js project
