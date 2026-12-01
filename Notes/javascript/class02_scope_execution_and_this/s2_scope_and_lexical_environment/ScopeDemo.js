/**
 * ScopeDemo - block/function scope, lexical scope, scope chain, shadowing.
 * Run: node ScopeDemo.js
 */
console.log("=== 1. var vs let in a block ===");
if (true) {
  var v = "var leaks";
  let l = "let stays";
}
console.log(v);
console.log("typeof l:", typeof l);

console.log("\n=== 2. Lexical scope ===");
const role = "Admin (Global)";
function manageUser() {
  const role = "Manager (Local)";
  return function displayRole() { return role; };
}
function caller() {
  const role = "Caller (ignored)";
  return manageUser()();
}
console.log(caller()); // Manager (Local)

console.log("\n=== 3. Scope chain ===");
function outer() {
  const a = 1;
  function inner() { return a + (typeof missing); }
  return inner();
}
console.log(outer());

console.log("\n=== 4. Shadowing ===");
let x = 10;
function test() { let x = 20; return x; }
console.log("inner:", test(), "outer:", x);

console.log("\n=== 5. Undeclared assignment ===");
function sloppy() { leaked = 1; }
sloppy();
console.log("global leaked:", leaked);
function strict() { "use strict"; try { notDeclared = 1; } catch (e) { console.log(e.name); } }
strict();
