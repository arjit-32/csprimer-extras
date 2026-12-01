/**
 * IntroDemo - where are we running? Run: node IntroDemo.js
 */
console.log("=== 1. Runtime ===");
console.log("Node version :", process.version);
console.log("V8 version   :", process.versions.v8);

console.log("\n=== 2. Global object ===");
console.log("typeof globalThis :", typeof globalThis);
console.log("typeof window     :", typeof window, "(browser only)");

console.log("\n=== 3. Dynamic typing ===");
let x = 42;
console.log(x, typeof x);
x = "now a string";
console.log(x, typeof x);
