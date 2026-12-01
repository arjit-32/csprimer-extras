/**
 * ArraysDemo - mutating vs non-mutating methods, sort gotcha, map/filter/reduce.
 * Run: node ArraysDemo.js
 */
const nums = [10, 9, 1];

console.log("=== 1. map / filter / reduce ===");
console.log(nums.map(n => n * 2), nums.filter(n => n > 5), nums.reduce((a, n) => a + n, 0));

console.log("\n=== 2. find / some / every ===");
console.log(nums.find(n => n < 10), nums.some(n => n > 9), nums.every(n => n > 5));

console.log("\n=== 3. slice does not mutate ===");
const names = ["Arjit", "Ananay", "Samay"];
console.log(names.slice(1, 3), "| original:", names);

console.log("\n=== 4. splice mutates ===");
names.splice(1, 1, "Replaced");
console.log(names);

console.log("\n=== 5. sort gotcha ===");
console.log("default  :", [...nums].sort());
console.log("numeric  :", [...nums].sort((a, b) => a - b));

console.log("\n=== 6. reverse mutates (no copy!) ===");
const rev = names.reverse();
console.log("same array:", rev === names);

console.log("\n=== 7. flat / spread ===");
console.log([[1, 2], [3, [4]]].flat(), [...nums, 99]);
