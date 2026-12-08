# How Does a Server Push Data to Your Browser?

- **Series:** Core CS → Computer Networks (#27)
- **Why it matters:** Understand real-time, two-way communication between browser and server.

## Overview
A WebSocket is a persistent, full-duplex connection between client and server over a single TCP connection. HTTP is request-response, so the server can't speak first. For chat, live dashboards or games, polling wastes requests and adds delay; WebSockets let either side send at any time.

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
- The client sends a normal HTTP request with `Upgrade: websocket` (plus `Sec-WebSocket-Key`).
- The server replies `101 Switching Protocols`; the same TCP connection now speaks WebSocket.
- Both sides send small **frames** at any time; ping/pong frames detect dead connections.
- `ws://` is plain; use `wss://` (over TLS) in production.

## Example
```js
const { WebSocketServer } = require('ws');
const wss = new WebSocketServer({ server: httpServer });
wss.on('connection', ws => ws.on('message', m => ws.send(`echo: ${m}`)));
```
- Behind a load balancer, a message arriving at server A must reach users on server B: use pub/sub such as Redis.
- Enable sticky sessions or WebSocket support on the balancer.

## Watch Out
- Polling repeatedly asks "anything new?"; Server-Sent Events is one-way server-to-client over HTTP; WebSocket is two-way. Socket.IO is a library on top, not the same protocol.
- Each open connection uses server resources and complicates scaling.

## Key Takeaways
- WebSocket upgrades HTTP into a persistent two-way channel.
- Either side can send at any time.
- Plan for scaling: many open connections, shared pub/sub.

## Remember
HTTP asks and waits; a WebSocket is a phone line left open, where either side can talk.
