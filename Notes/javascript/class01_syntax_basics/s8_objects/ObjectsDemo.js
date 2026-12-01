/**
 * ObjectsDemo - object basics, destructuring, optional chaining, JSON, references.
 * Run: node ObjectsDemo.js
 */
const person = { firstName: "Arjit", skills: ["C", "Java"], address: { city: "Dehradun" } };

console.log("=== 1. Keys / values / entries ===");
console.log(Object.keys(person), Object.entries(person.address));

console.log("\n=== 2. Destructuring ===");
const { firstName, address: { city } } = person;
console.log(firstName, city);

console.log("\n=== 3. Optional chaining ===");
console.log(person.address?.city, person.contact?.email, person.contact?.email ?? "n/a");

console.log("\n=== 4. Reference vs copy ===");
const alias = person, copy = { ...person };
person.firstName = "Changed";
console.log("alias:", alias.firstName, "| copy:", copy.firstName);
console.log("nested shared in copy:", copy.address === person.address);

console.log("\n=== 5. JSON ===");
const json = JSON.stringify({ a: 1, f() {}, u: undefined, d: new Date(0) });
console.log(json, "->", JSON.parse(json));
