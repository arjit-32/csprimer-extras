// Es6EssentialsDemo.js -- run: node Es6EssentialsDemo.js
// Shows const mutation, spread/rest, destructuring, ?? vs ||, ?. and arrow `this`.
const list = [1, 2];
list.push(3); // allowed: const blocks reassignment, not mutation
console.log("const array mutated:", list);

const sum = (...n) => n.reduce((a, b) => a + b, 0); // rest
console.log("spread+rest:", sum(...list, 4));

const { name, age: years = 18 } = { name: "Ann" };
const [first, ...others] = [10, 20, 30];
console.log("destructuring:", name, years, first, others);

console.log("0 || 10 =", 0 || 10, "| 0 ?? 10 =", 0 ?? 10);
const user = { address: null };
console.log("optional chaining:", user?.address?.city, user.fn?.());

function Timer() {
  this.id = "T1";
  this.api = {
    regular: function () { return this && this.id; },
    arrow: () => this.id, // inherits Timer's this
  };
}
const t = new Timer().api; // arrow keeps Timer's `this`; regular gets `t` (no id)
console.log("arrow this:", t.arrow(), "| regular this:", t.regular());
