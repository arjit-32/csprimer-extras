/**
 * ClosuresDemo - counter, private state, factory, loop gotcha.
 * Run: node ClosuresDemo.js
 */
console.log("=== 1. Counter ===");
function makeCounter() { let n = 0; return () => ++n; }
const c1 = makeCounter(), c2 = makeCounter();
console.log(c1(), c1(), c1(), "| independent c2:", c2());

console.log("\n=== 2. Private state ===");
function createAccount(balance) {
  return {
    deposit(n) { balance += n; return balance; },
    check() { return balance; },
  };
}
const acc = createAccount(100);
acc.deposit(50);
console.log("balance:", acc.check(), "| acc.balance:", acc.balance);

console.log("\n=== 3. Factory ===");
const multiplier = (f) => (n) => n * f;
console.log(multiplier(2)(5), multiplier(3)(5));

console.log("\n=== 4. Loop gotcha ===");
const withVar = [], withLet = [];
for (var i = 0; i < 3; i++) withVar.push(() => i);
for (let j = 0; j < 3; j++) withLet.push(() => j);
console.log("var:", withVar.map(f => f()));
console.log("let:", withLet.map(f => f()));
