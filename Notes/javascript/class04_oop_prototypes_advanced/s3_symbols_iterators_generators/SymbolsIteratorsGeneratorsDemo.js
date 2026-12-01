// SymbolsIteratorsGeneratorsDemo.js -- run: node SymbolsIteratorsGeneratorsDemo.js
// Symbols as keys, a hand-written iterator, and generators.
const a = Symbol("id"), b = Symbol("id");
console.log("symbols equal:", a === b, "| registry equal:", Symbol.for("k") === Symbol.for("k"));

const user = { name: "Ann", [a]: 123 };
console.log("keys:", Object.keys(user), "| symbols:", Object.getOwnPropertySymbols(user));
console.log("JSON:", JSON.stringify(user));

const range = {
  from: 1, to: 4,
  [Symbol.iterator]() {
    let i = this.from; const to = this.to;
    return { next: () => (i <= to ? { value: i++, done: false } : { value: undefined, done: true }) };
  },
};
console.log("manual iterator:", [...range]);

function* counter() { yield 1; yield 2; return "end"; }
console.log("generator:", [...counter()], "(return value skipped)");

function* naturals() { let n = 1; while (true) yield n++; } // infinite, lazy
const firstFive = [];
for (const n of naturals()) { if (n > 5) break; firstFive.push(n); }
console.log("infinite, take 5:", firstFive);

const g = counter();
console.log("next():", g.next(), g.next(), g.next(), g.next());
