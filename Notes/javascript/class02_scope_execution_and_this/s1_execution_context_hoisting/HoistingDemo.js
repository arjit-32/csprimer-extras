/**
 * HoistingDemo - hoisting, TDZ, and the call stack.
 * Run: node HoistingDemo.js
 */
console.log("=== 1. var / let / function hoisting ===");
console.log("var x      :", x);
var x = 5;
try { console.log(y); } catch (e) { console.log("let y     :", e.name); }
let y = 1;
console.log("function f :", f());
function f() { return "usable before its line"; }

console.log("\n=== 2. Function expression is not hoisted ===");
try { g(); } catch (e) { console.log("var g()   :", e.name); }
var g = function () {};

console.log("\n=== 3. Call stack (push/pop) ===");
function greet() { console.log("  stack:", new Error().stack.split("\n")[1].trim().split(" ")[1]); }
function sayName() { greet(); console.log("  back in sayName"); }
sayName();

console.log("\n=== 4. Stack overflow ===");
function recurse() { return recurse(); }
try { recurse(); } catch (e) { console.log(e.name, "-", e.message); }
