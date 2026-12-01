// Run: node CoreModulesDemo.js
// Shows: path, os, fs/promises, URL and a tiny http server (random port, self-closing)
const path = require("node:path");
const os = require("node:os");
const fs = require("node:fs/promises");
const http = require("node:http");

async function main() {
  const p = path.join(__dirname, "views", "index.html");
  console.log("1. path:", path.basename(p), path.extname(p), path.basename(path.dirname(p)));
  console.log("2. os  :", os.platform(), "| cores:", os.availableParallelism());

  const file = path.join(os.tmpdir(), "core-demo.txt");
  await fs.writeFile(file, "Learning core modules");
  console.log("3. fs  :", await fs.readFile(file, "utf8"));
  await fs.rm(file);

  const u = new URL("http://localhost:3000/api/items?sort=desc");
  console.log("4. URL :", u.pathname, u.searchParams.get("sort"));

  const server = http.createServer((req, res) => {
    res.writeHead(200, { "Content-Type": "text/plain" });
    res.end(`hello, you asked for ${req.url}`);
  });
  await new Promise((r) => server.listen(0, r)); // port 0 = any free port
  const { port } = server.address();
  const res = await fetch(`http://127.0.0.1:${port}/ping`); // global fetch (Node 18+)
  console.log("5. http:", res.status, await res.text());
  server.close();
}
main();
