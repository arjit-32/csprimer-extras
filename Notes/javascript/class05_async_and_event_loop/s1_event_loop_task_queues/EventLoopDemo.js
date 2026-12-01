// Run: node EventLoopDemo.js
// Proves order: sync -> nextTick -> promise microtasks -> timers (macrotasks)

console.log("1. sync: start");

setTimeout(() => console.log("6. macrotask: setTimeout 0"), 0);
setImmediate(() => console.log("7. macrotask: setImmediate (Node only)"));

Promise.resolve().then(() => {
  console.log("4. microtask: promise.then");
  // A microtask queued by a microtask still runs before any macrotask
  queueMicrotask(() => console.log("5. microtask: queued from a microtask"));
});

process.nextTick(() => console.log("3. nextTick (Node: before promise microtasks)"));

console.log("2. sync: end");

// Microtask starvation demo: the timer below fires only after the loop of microtasks ends
let n = 0;
function spin() {
  if (++n < 3) queueMicrotask(spin);
  else console.log("   (microtask chain done after " + n + " runs; timers had to wait)");
}
queueMicrotask(spin);
