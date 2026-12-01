// Run: node EventLoopPhasesDemo.js
// Shows: nextTick -> promise -> timers/immediate, and setImmediate-before-timeout inside I/O
const fs = require("node:fs");

console.log("1. sync start");
setTimeout(() => console.log("5. timers phase (top level, may swap with 6)"), 0);
setImmediate(() => console.log("6. check phase (top level, may swap with 5)"));
Promise.resolve().then(() => console.log("4. promise microtask"));
process.nextTick(() => console.log("3. nextTick (before promises)"));

fs.readFile(__filename, () => {
  console.log("7. poll phase: I/O callback");
  setTimeout(() => console.log("9. timeout inside I/O (always after immediate)"), 0);
  setImmediate(() => console.log("8. setImmediate inside I/O (always first)"));
});

console.log("2. sync end");
