// Run: node JsonRpcDemo.js
// Shows: minimal JSON-RPC 2.0 server + client over HTTP (success and error)
const http = require("node:http");

const methods = {
  add: ([a, b]) => a + b,
  getUser: ({ id }) => ({ id, name: "Ana" }),
};

const server = http.createServer((req, res) => {
  let raw = "";
  req.on("data", (c) => (raw += c));
  req.on("end", () => {
    const { id, method, params } = JSON.parse(raw);
    const reply = { jsonrpc: "2.0", id };
    if (methods[method]) reply.result = methods[method](params);
    else reply.error = { code: -32601, message: "Method not found" };
    res.writeHead(200, { "Content-Type": "application/json" });
    res.end(JSON.stringify(reply));
  });
});

server.listen(0, async () => {
  const url = `http://127.0.0.1:${server.address().port}/rpc`;
  let n = 0;
  const rpc = async (method, params) => {
    const body = { jsonrpc: "2.0", id: ++n, method, params };
    console.log("->", JSON.stringify(body));
    const r = await fetch(url, { method: "POST", body: JSON.stringify(body) });
    console.log("<-", await r.text());
  };
  await rpc("add", [2, 3]);
  await rpc("getUser", { id: 1 });
  await rpc("nope", []);
  server.close();
});
