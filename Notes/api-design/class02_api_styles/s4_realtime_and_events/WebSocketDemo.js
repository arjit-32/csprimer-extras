// WebSocketDemo.js - WebSockets with the `ws` library: a tiny broadcast server and two clients.
// The HTTP "Upgrade" handshake is handled by `ws`; after that, both sides can send at any time.
// Run: npm install && node WebSocketDemo.js
const { once } = require("node:events");
const { WebSocketServer, WebSocket } = require("ws");

(async () => {
  // ---- Server: broadcast every message to everyone connected ----
  const wss = new WebSocketServer({ port: 0 }); // port 0 = pick a free port
  await once(wss, "listening");
  const url = `ws://127.0.0.1:${wss.address().port}`;

  wss.on("connection", (socket) => {
    socket.on("message", (data) => {
      for (const client of wss.clients) {
        if (client.readyState === WebSocket.OPEN) client.send(`broadcast: ${data}`);
      }
    });
  });

  // ---- Two clients ----
  const a = new WebSocket(url);
  const b = new WebSocket(url);
  await Promise.all([once(a, "open"), once(b, "open")]);
  console.log("1. both clients connected (HTTP upgraded to WebSocket)");

  const received = Promise.all([once(a, "message"), once(b, "message")]);
  a.send("hello everyone"); // client A speaks...
  const [[fromA], [fromB]] = await received; // ...both A and B get it, no polling
  console.log("2. A received:", fromA.toString());
  console.log("3. B received:", fromB.toString());

  a.close();
  b.close();
  await new Promise((resolve) => wss.close(resolve));
  console.log("4. closed");
})();
