// Run: node ThreadPoolDemo.js
// Shows: 5 pbkdf2 calls on a 4-thread pool, then a CPU loop moved into a worker thread
const crypto = require("node:crypto");
const { Worker, isMainThread, parentPort, workerData } = require("node:worker_threads");

if (!isMainThread) {
  // ---- worker side: heavy loop runs here, not on the main thread ----
  let sum = 0;
  for (let i = 0; i < workerData.n; i++) sum += i;
  parentPort.postMessage(sum);
} else {
  const start = Date.now();
  let done = 0;
  console.log("1. launching 5 pbkdf2 (pool size 4 by default)");
  for (let i = 1; i <= 5; i++) {
    crypto.pbkdf2("pass", "salt", 200000, 64, "sha512", () => {
      console.log(`   hash ${i} done at ${Date.now() - start}ms`);
      if (++done === 5) runWorker();
    });
  }
}

function runWorker() {
  console.log("2. 5th hash usually finishes later: it waited for a free pool thread");
  const worker = new Worker(__filename, { workerData: { n: 1e8 } });
  const ticker = setInterval(() => console.log("   main thread still responsive"), 30);
  worker.on("message", (sum) => console.log("3. worker result:", sum));
  worker.on("exit", (code) => { clearInterval(ticker); console.log("4. worker exit code:", code); });
}
