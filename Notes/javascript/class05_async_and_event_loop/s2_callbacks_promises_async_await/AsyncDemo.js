// Run: node AsyncDemo.js
const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
const getUser = (id, ms = 200) => sleep(ms).then(() => ({ id, name: "User" + id }));
const fail = (ms) => sleep(ms).then(() => { throw new Error("boom"); });

// 1. Callback style (error-first, Node convention)
function getUserCb(id, cb) {
  setTimeout(() => cb(null, { id, name: "User" + id }), 100);
}

async function timed(label, fn) {
  const t = Date.now();
  const result = await fn();
  console.log(`${label}: ${JSON.stringify(result)} (~${Math.round((Date.now() - t) / 100) * 100}ms)`);
}

async function main() {
  getUserCb(1, (err, u) => console.log("callback:", err, u));
  await sleep(150);

  await getUser(1).then((u) => u.name).then((n) => console.log("chain:", n));

  await timed("sequential", async () => [await getUser(1), await getUser(2)]);
  await timed("parallel  ", () => Promise.all([getUser(1), getUser(2)]));

  console.log("allSettled:", JSON.stringify(
    (await Promise.allSettled([getUser(1), fail(50)])).map((r) => r.status)));
  console.log("race      :", (await Promise.race([getUser(1, 300), getUser(2, 50)])).name);

  try {
    await Promise.all([getUser(1), fail(50)]);   // rejects as soon as one rejects
  } catch (e) {
    console.log("all rejected:", e.message);
  }
}
main();
