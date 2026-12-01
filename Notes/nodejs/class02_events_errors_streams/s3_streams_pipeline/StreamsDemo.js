// Run: node StreamsDemo.js
// Shows: pipeline (read -> uppercase -> gzip -> write), error propagation, backpressure via write()/drain
const fs = require("node:fs");
const os = require("node:os");
const path = require("node:path");
const zlib = require("node:zlib");
const { Transform, Writable } = require("node:stream");
const { pipeline } = require("node:stream/promises");

const dir = fs.mkdtempSync(path.join(os.tmpdir(), "streams-"));
const input = path.join(dir, "in.txt");
fs.writeFileSync(input, "hello streams\n".repeat(3));

const upper = new Transform({
  transform(chunk, enc, cb) { cb(null, chunk.toString().toUpperCase()); },
});

async function main() {
  const out = path.join(dir, "out.gz");
  await pipeline(fs.createReadStream(input), upper, zlib.createGzip(), fs.createWriteStream(out));
  console.log("1. pipeline ok, gunzipped:", JSON.stringify(zlib.gunzipSync(fs.readFileSync(out)).toString()));

  try {
    await pipeline(fs.createReadStream(path.join(dir, "nope.txt")), fs.createWriteStream(path.join(dir, "x")));
  } catch (e) { console.log("2. pipeline error caught in one place:", e.code); }

  // Backpressure: slow consumer with a tiny buffer
  const slow = new Writable({
    highWaterMark: 4,
    write(chunk, enc, cb) { setTimeout(cb, 10); },
  });
  let drains = 0;
  for (let i = 0; i < 5; i++) {
    const ok = slow.write("abcd"); // false = buffer full, stop writing
    console.log(`3. write #${i + 1} returned`, ok);
    if (!ok) { await new Promise((r) => slow.once("drain", r)); drains++; }
  }
  console.log("4. waited for 'drain' times:", drains);
  slow.end();
  fs.rmSync(dir, { recursive: true });
}
main();
