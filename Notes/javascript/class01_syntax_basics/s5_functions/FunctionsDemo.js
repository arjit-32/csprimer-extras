/**
 * FunctionsDemo - declaration, expression, arrow, IIFE, callbacks, rest/default.
 * Run: node FunctionsDemo.js
 */
console.log("=== 1. Declaration is hoisted ===");
console.log(add(2, 3));
function add(a, b) { return a + b; }

console.log("\n=== 2. Expression / arrow not hoisted ===");
try { mul(2, 3); } catch (e) { console.log(e.name); }
const mul = (a, b) => a * b;
console.log(mul(2, 3));

console.log("\n=== 3. IIFE ===");
const msg = (function () { return "ran immediately"; })();
console.log(msg);

console.log("\n=== 4. Callbacks ===");
function ask(ok, yes, no) { return ok ? yes() : no(); }
console.log(ask(false, () => "yes", () => "no"));

console.log("\n=== 5. Default + rest ===");
const greet = (name = "Guest") => `Hi ${name}`;
const sum = (...nums) => nums.reduce((a, b) => a + b, 0);
console.log(greet(), "|", greet("Arjit"), "|", sum(1, 2, 3));

console.log("\n=== 6. No return ===");
console.log(((x) => { x * 2; })(4));
