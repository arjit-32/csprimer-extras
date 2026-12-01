// Run: node HttpDemo.js   (needs Node 18+ for global fetch)
const http = require("http");

const server = http.createServer((req, res) => {
  if (req.url === "/users") {
    res.setHeader("Content-Type", "application/json");
    res.end(JSON.stringify([{ name: "Ann" }, { name: "Bob" }]));
  } else {
    res.statusCode = 404;
    res.end("Not found");
  }
});

async function main(base) {
  // 1. Success
  const ok = await fetch(base + "/users");
  console.log("1. ok:", ok.ok, ok.status, (await ok.json()).map((u) => u.name));

  // 2. HTTP error: fetch does NOT reject, you must check response.ok
  const bad = await fetch(base + "/missing");
  console.log("2. 404 resolved! ok =", bad.ok, "status =", bad.status);

  // 3. Checking ok manually and throwing
  try {
    if (!bad.ok) throw new Error("HTTP error: " + bad.status);
  } catch (e) {
    console.log("3. caught:", e.message);
  }

  // 4. Network failure: fetch DOES reject (nothing listening on port 1)
  try {
    await fetch("http://127.0.0.1:1/");
  } catch (e) {
    console.log("4. network error rejected:", e.name + ":", e.message);
  }
}

server.listen(0, "127.0.0.1", async () => {   // port 0 = any free port
  try {
    await main("http://127.0.0.1:" + server.address().port);
  } finally {
    server.close();   // lets the process exit
  }
});
