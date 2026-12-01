// FunctionalProgrammingDemo.js -- run: node FunctionalProgrammingDemo.js
// Currying, pure/immutable updates, map/filter/reduce, pipe/compose.
const discount = (rate) => (price) => price * (1 - rate);
console.log("curried:", [100, 200, 400].map(discount(0.3)));

const original = [3, 1, 2];
const sorted = [...original].sort(); // copy first: sort() mutates
console.log("original:", original, "| sorted copy:", sorted);

const nums = [1, 2, 3, 4, 5];
const result = nums
  .filter((n) => n % 2 === 1)
  .map((n) => n * n)
  .reduce((acc, n) => acc + n, 0);
console.log("filter/map/reduce:", result); // 1+9+25 = 35

const pipe = (...fns) => (x) => fns.reduce((v, f) => f(v), x);
const compose = (...fns) => (x) => fns.reduceRight((v, f) => f(v), x);
const slug = pipe((s) => s.trim(), (s) => s.toLowerCase(), (s) => s.replaceAll(" ", "-"));
console.log("pipe:", slug("  Hello Functional JS  "));

const add2 = (x) => x + 2, times3 = (x) => x * 3;
console.log("pipe(add2,times3)(5):", pipe(add2, times3)(5), "| compose(add2,times3)(5):", compose(add2, times3)(5));

console.log("map(parseInt) gotcha:", ["1", "2", "3"].map(parseInt));
