/**
 * ThisDemo - this in methods, lost this, call/apply/bind, arrow functions.
 * Run: node ThisDemo.js   (CommonJS, sloppy mode)
 */
const user = {
  name: "Arjit",
  greet() { return this.name; },
  arrow: () => this.name, // 'this' = module.exports, not user
  later() { return [1].map(() => this.name)[0]; }, // arrow keeps method's this
};

console.log("=== 1. Method call ===");
console.log(user.greet());

console.log("\n=== 2. Lost this ===");
const fn = user.greet;
console.log("fn()      :", fn());

console.log("\n=== 3. call / apply / bind ===");
console.log("call      :", fn.call(user));
console.log("apply     :", fn.apply({ name: "Sara" }));
const bound = fn.bind(user);
console.log("bind      :", bound(), "| rebind attempt:", bound.call({ name: "X" }));

console.log("\n=== 4. Arrow functions ===");
console.log("arrow method :", user.arrow());
console.log("arrow in method:", user.later());

console.log("\n=== 5. Strict mode plain call ===");
function strictFn() { "use strict"; return this; }
console.log(strictFn());

console.log("\n=== 6. Top-level this (CommonJS) ===");
console.log(this === module.exports);
