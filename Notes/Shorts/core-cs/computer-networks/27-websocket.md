# How Does a Server Push Data to Your Browser?

- **Series:** Core CS → Computer Networks (#27)
- **Why it matters:** Understand real-time, two-way communication between browser and server.

## Overview
A WebSocket is a persistent, full-duplex connection between client and server over a single TCP connection. HTTP is request-response, so the server cannot speak first. For chat, live dashboards or games, polling wastes requests and adds delay; WebSockets let either side send at any time.

## Diagram
```text
 Client                                     Server
   |-- GET /chat  Upgrade: websocket -------->|
   |<-- 101 Switching Protocols --------------|
   |====== same TCP connection, now WS ======|
   |-- frame: "hi" -------------------------->|
   |<-- frame: "echo: hi" --------------------|
   |<-- frame: server pushes any time --------|
```
*An HTTP upgrade turns one TCP connection into a two-way frame channel.*

## How It Works
- The client sends a normal HTTP request with `Upgrade: websocket` and `Connection: Upgrade` headers (plus `Sec-WebSocket-Key`).
- The server replies `101 Switching Protocols`; the same TCP connection now speaks WebSocket, not HTTP.
- Both sides send small **frames** (text or binary) at any time with little overhead.
- The connection stays open until either side closes it; ping/pong frames detect dead connections.
- `ws://` is plain, `wss://` runs over TLS; use `wss://` in production.

## Example
Express handles the HTTP upgrade through the underlying server and a library like `ws` takes over the socket. Behind a load balancer, a message arriving at server A must reach users on server B: use pub/sub such as Redis, and enable sticky sessions or WebSocket support on the balancer.

```js
const { WebSocketServer } = require('ws');
const wss = new WebSocketServer({ server: httpServer });
wss.on('connection', ws => ws.on('message', m => ws.send(`echo: ${m}`)));
```

## Watch Out
- **Commonly confused with polling and SSE:** polling repeatedly asks "anything new?"; Server-Sent Events is one-way server-to-client over HTTP; WebSocket is two-way.
- **Commonly confused with Socket.IO:** it is a library on top of WebSockets (fallbacks, rooms, reconnect), not the same protocol.
- Each open connection uses server resources and complicates scaling.

## Remember
HTTP asks and waits; a WebSocket is a phone line left open, where either side can talk.

## Script Overview
- **Hook:** "HTTP can't let a server speak first. So how does a chat message reach you?"
  - Show: Face-to-camera, then the WebSocket diagram.
- **Point 1:** "A WebSocket starts as an HTTP upgrade and gets 101 Switching Protocols."
  - Show: Diagram: highlight the first two lines.
- **Point 2:** "Then the same TCP connection carries frames, and either side can send any time."
  - Show: Diagram: highlight the frame lines.
- **Point 3:** "Don't confuse it with SSE, which is one-way, or Socket.IO, which is a library."
  - Show: Text overlay: WebSocket = two-way, SSE = one-way, Socket.IO = library.
- **Example:** "A ws echo server shows the whole pattern; scaling across servers needs pub/sub like Redis."
  - Show: Code block with the WebSocketServer snippet from this file.
- **Takeaway:** "HTTP asks and waits; a WebSocket is a phone line left open."
  - Show: Face-to-camera with the Remember line as a text overlay.
