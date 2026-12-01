// PerformancePatternsDemo.js -- run: node PerformancePatternsDemo.js
// Fires 5 rapid calls (every 20ms) through debounce and throttle, then memoizes.
function debounce(fn, delay) {
  let timer;
  return (...args) => { clearTimeout(timer); timer = setTimeout(() => fn(...args), delay); };
}
function throttle(fn, limit) {
  let waiting = false;
  return (...args) => {
    if (waiting) return;
    fn(...args); waiting = true;
    setTimeout(() => (waiting = false), limit);
  };
}
function memoize(fn) {
  const cache = new Map();
  return (x) => {
    if (!cache.has(x)) { console.log("  computing", x); cache.set(x, fn(x)); }
    return cache.get(x);
  };
}

const start = Date.now();
const log = (label) => (i) => console.log(`${label} ran with ${i} at ~${Date.now() - start}ms`);
const d = debounce(log("debounce"), 100);
const t = throttle(log("throttle"), 50);

let i = 0;
const id = setInterval(() => {
  i++; d(i); t(i);
  if (i === 5) clearInterval(id); // debounce then fires once ~100ms later
}, 20);

const square = memoize((x) => x * x);
console.log("memoize:", square(5), square(5)); // computes only once
