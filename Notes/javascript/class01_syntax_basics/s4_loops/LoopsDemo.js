/**
 * LoopsDemo - for, for...of, for...in, entries.
 * Run: node LoopsDemo.js
 */
console.log("=== 1. for ===");
for (let i = 0; i < 3; i++) console.log("i =", i);

console.log("\n=== 2. for...of (values) ===");
for (const v of ["a", "b"]) console.log(v);
for (const ch of "hi") console.log("char", ch);

console.log("\n=== 3. for...in (keys) ===");
const person = { name: "Arjit", city: "Bengaluru" };
for (const k in person) console.log(k, ":", person[k]);

console.log("\n=== 4. for...in on array gives string indices ===");
for (const k in ["x", "y"]) console.log(k, typeof k);

console.log("\n=== 5. Object.entries + for...of ===");
for (const [k, v] of Object.entries(person)) console.log(k, "=", v);

console.log("\n=== 6. break / continue ===");
for (let i = 0; i < 6; i++) {
  if (i === 1) continue;
  if (i === 4) break;
  console.log("i =", i);
}
