/**
 * DatesDemo - creating, reading and comparing Dates.
 * Run: node DatesDemo.js
 */
console.log("=== 1. Create ===");
const d = new Date(Date.UTC(2024, 1, 29, 10, 0, 0)); // month 1 = February
console.log(d.toISOString());

console.log("\n=== 2. Read (UTC getters, so output is stable) ===");
console.log("year :", d.getUTCFullYear());
console.log("month:", d.getUTCMonth(), "(0-based)");
console.log("date :", d.getUTCDate(), "| weekday:", d.getUTCDay(), "(0=Sun)");
console.log("ms   :", d.getTime());

console.log("\n=== 3. Arithmetic ===");
const next = new Date(d);
next.setUTCDate(next.getUTCDate() + 1);
console.log("next day:", next.toISOString());
console.log("diff in days:", (next - d) / 86400000);

console.log("\n=== 4. Invalid date ===");
const bad = new Date("not a date");
console.log(String(bad), isNaN(bad));

console.log("\n=== 5. Epoch ===");
console.log(new Date(0).toISOString());
