// PrototypesDemo.js -- run: node PrototypesDemo.js
// Prototype chain, shared methods, shadowing, Object.create.
function Product(name, price) { this.name = name; this.price = price; }
Product.prototype.getDetails = function () { return `${this.name} costs $${this.price}`; };

const p1 = new Product("Phone", 500);
const p2 = new Product("Laptop", 1000);
console.log("shared method:", p1.getDetails === p2.getDetails);
console.log("details:", p1.getDetails());
console.log("chain:", Object.getPrototypeOf(p1) === Product.prototype,
  Object.getPrototypeOf(Product.prototype) === Object.prototype,
  Object.getPrototypeOf(Object.prototype));

console.log("own vs inherited:", Object.hasOwn(p1, "name"), Object.hasOwn(p1, "getDetails"));
p1.getDetails = () => "shadowed"; // write goes on p1 only
console.log("shadowing:", p1.getDetails(), "|", p2.getDetails());

const animal = { speak() { return `${this.sound}!`; } };
const dog = Object.create(animal);
dog.sound = "Woof";
console.log("Object.create:", dog.speak(), "| for...in keys:", (() => { const k = []; for (const x in dog) k.push(x); return k; })());
