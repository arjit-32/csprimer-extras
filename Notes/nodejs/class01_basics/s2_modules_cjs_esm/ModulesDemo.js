// Run: node ModulesDemo.js
// Shows: CJS exports, require cache, __dirname, and importing an ESM file via import()
const fs = require("node:fs");
const os = require("node:os");
const path = require("node:path");

const dir = fs.mkdtempSync(path.join(os.tmpdir(), "mods-"));
fs.writeFileSync(path.join(dir, "counter.js"),
  "console.log('   (counter.js body runs)'); let n = 0; module.exports = { inc: () => ++n };");
fs.writeFileSync(path.join(dir, "greet.mjs"),
  "export const hi = (n) => `hi ${n}`; export default 'esm default';");

console.log("1. __dirname ends with:", path.basename(__dirname));

const a = require(path.join(dir, "counter.js")); // body runs here
const b = require(path.join(dir, "counter.js")); // cached: body does NOT run again
a.inc();
console.log("2. same cached object:", a === b, "| shared count:", b.inc());

(async () => {
  const esm = await import(path.join(dir, "greet.mjs")); // CJS -> ESM via dynamic import
  console.log("3. ESM named export  :", esm.hi("node"));
  console.log("4. ESM default export:", esm.default);
  fs.rmSync(dir, { recursive: true });
})();
