/**
 * VariablesDemo - var/let/const, typeof, float precision, copies.
 * Run: node VariablesDemo.js
 */
console.log("=== 1. var hoisting vs let TDZ ===");
console.log("hoistedVar:", hoistedVar); // undefined
var hoistedVar = "hello";
try { console.log(hoistedLet); } catch (e) { console.log("let:", e.name); }
let hoistedLet = "world";

console.log("\n=== 2. const: no reassign, but mutable ===");
const arr = [1];
arr.push(2);
console.log(arr);
try { eval("const c = 1; c = 2;"); } catch (e) { console.log("reassign:", e.name); }

console.log("\n=== 3. typeof ===");
for (const v of ["s", 1, true, null, undefined, Symbol(), 10n, [], {}, () => {}]) {
  console.log(String(typeof v).padEnd(10), Array.isArray(v) ? "(array)" : "");
}

console.log("\n=== 4. Float precision ===");
console.log(0.1 + 0.2, "| fixed:", +(0.1 + 0.2).toFixed(2));

console.log("\n=== 5. Shallow vs deep copy ===");
const o = { a: { b: 1 } };
const shallow = { ...o }, deep = structuredClone(o);
o.a.b = 2;
console.log("shallow:", shallow.a.b, "deep:", deep.a.b);
