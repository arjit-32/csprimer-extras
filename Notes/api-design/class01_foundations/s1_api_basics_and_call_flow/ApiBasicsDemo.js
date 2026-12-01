// Run: node ApiBasicsDemo.js
// Shows: the anatomy of one request/response (line, headers, status, body)
const http = require("node:http");

const server = http.createServer((req, res) => {
  let body = "";
  req.on("data", (c) => (body += c));
  req.on("end", () => {
    console.log("SERVER got:", req.method, req.url, "HTTP/" + req.httpVersion);
    res.writeHead(201, { "Content-Type": "application/json", Location: "/drinks/1" });
    res.end(JSON.stringify({ id: 1, ...JSON.parse(body) }));
  });
});

server.listen(0, async () => {
  const url = `http://127.0.0.1:${server.address().port}/drinks`;
  console.log("1. CLIENT request line: POST /drinks");
  const res = await fetch(url, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ name: "latte" }),
  });
  console.log("2. status:", res.status, res.statusText);
  console.log("3. headers:", res.headers.get("content-type"), "|", res.headers.get("location"));
  console.log("4. body:", await res.text());
  server.close();
});
