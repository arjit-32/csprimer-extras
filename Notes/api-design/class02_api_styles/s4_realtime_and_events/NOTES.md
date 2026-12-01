# Realtime and Events

## 1. Options
| Technique | How | Direction | Use when |
| :--- | :--- | :--- | :--- |
| Polling | client asks every N s | client to server | simple, updates are rare |
| Long polling | server holds request until data | client to server | no SSE/WS support |
| **SSE** | one long HTTP response, `text/event-stream` | server to client | live feeds, notifications |
| **WebSockets** | upgraded connection, full duplex | both | chat, games, collaboration |
| **Webhooks** | server POSTs to *your* URL on events | server to server | payment/Git events |

## 2. SSE Format
```
data: hello\n\n            (blank line ends an event)
event: price\ndata: 42\n\n (optional named event)
```
- Browser `EventSource` reconnects automatically and sends `Last-Event-ID`.

## 3. Webhook Security
- Sender signs the raw body: `HMAC-SHA256(secret, body)`, sends it in a header.
- Receiver recomputes over the **raw** body and compares with `crypto.timingSafeEqual`.
- Reply 2xx quickly; sender retries on failure, so handle duplicates (idempotency).

## 4. WebSocket Handshake
- Client sends `Upgrade: websocket` + `Sec-WebSocket-Key`.
- Server replies `101 Switching Protocols` with
  `Sec-WebSocket-Accept = base64(sha1(key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"))`.
- Computation:
```js
crypto.createHash("sha1").update(key + GUID).digest("base64");
// key "dGhlIHNhbXBsZSBub25jZQ==" -> "s3pPLMBiTxaQ9kYGzzhZRbK+xOo="
```

## 5. WebSockets in Practice (library)
- Node 22 has a built-in `WebSocket` **client** but no server: use [`ws`](https://www.npmjs.com/package/ws) (or Socket.IO for rooms/reconnect/fallbacks).
```js
const wss = new WebSocketServer({ port: 3000 });
wss.on("connection", (socket) => {
  socket.on("message", (data) => socket.send(`echo: ${data}`));
});
```
- `ws` does the Upgrade handshake for you; after that either side can `send()` at any time.

## 6. Gotchas
- WebSockets are stateful and harder to scale/load-balance than SSE.
- Never compare signatures with `===` (timing attack).
- Verify the signature before parsing the JSON.

## 7. Run the Demos
```bash
node RealtimeDemo.js        # SSE + signed webhook, built-ins only
npm install                 # installs ws
node WebSocketDemo.js       # server + 2 clients, broadcast
```
