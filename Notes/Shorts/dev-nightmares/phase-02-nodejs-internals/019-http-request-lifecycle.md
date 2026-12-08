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
- **Misconception:** the request goes straight to my route handler.
- **Reality:** the OS accepts the TCP connection and libuv wakes the event loop.
- Node's HTTP parser reads the request line, headers, and body, then emits `request` with `req` and `res`.
- Express runs the middleware chain in order, then the matching route handler.
- `res.end()` flushes the response bytes back over the socket.

## Example
```js
http.createServer((req, res) => {
  // parsed method, url, headers are ready here
  res.statusCode = 200;
  res.end("ok");
}).listen(3000);
```
By the time this callback runs, the parser has already built `req`.

## Watch Out
- A blocked loop delays accepting connections.
- A missing body parser leaves the body empty.
- No timeout lets slow clients hold connections.

## Remember
A request passes through the OS, libuv, the HTTP parser, middleware, and handler, so know each stop to find where it breaks.

## Script Overview
- **Hook:** "Your route handler is not the first thing that sees a request."
  - Show: Face-to-camera, then the Diagram building up.
- **Point 1:** "The OS accepts the TCP connection and libuv wakes the loop."
  - Show: The Diagram, top three lines.
- **Point 2:** "Node's parser builds `req` and `res`, then Express runs middleware in order."
  - Show: The Diagram, middle section.
- **Point 3:** "Each stop can stall: a blocked loop, a missing parser, no timeout."
  - Show: Text overlay naming one failure per stop.
- **Example:** "By the time your callback runs, the parser has already built `req`."
  - Show: The Example code block, `req.method` and `req.url` logged.
- **Takeaway:** "Know each stop on the path to find where a request breaks."
  - Show: Face-to-camera with the Remember line as text.
