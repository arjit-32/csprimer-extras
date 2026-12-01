// Run: node ClusterDemo.js
// Shows: primary forks 2 workers, each serves HTTP on a shared port, IPC message, clean exit
const cluster = require("node:cluster");
const http = require("node:http");

if (cluster.isPrimary) {
  console.log(`1. primary ${process.pid} forking 2 workers`);
  let ready = 0;
  const workers = [cluster.fork(), cluster.fork()];

  for (const w of workers) {
    w.on("message", async (msg) => {
      if (msg.listening && ++ready === 2) {
        const pids = new Set();
        for (let i = 0; i < 6; i++) {
          const r = await fetch(`http://127.0.0.1:${msg.port}/`, { headers: { connection: "close" } });
          pids.add(await r.text());
        }
        console.log("3. replies came from worker pids:", [...pids].join(", "));
        workers.forEach((x) => x.send("stop")); // IPC: primary -> worker
      }
    });
  }
  cluster.on("exit", (w) => console.log(`4. worker ${w.process.pid} exited`));
} else {
  const server = http.createServer((req, res) => res.end(String(process.pid)));
  server.listen(0, () => {
    // port 0 in a cluster worker is shared: all workers get the same port
    process.send({ listening: true, port: server.address().port }); // IPC: worker -> primary
    console.log(`2. worker ${process.pid} listening on shared port ${server.address().port}`);
  });
  process.on("message", (m) => { if (m === "stop") process.exit(0); });
}
