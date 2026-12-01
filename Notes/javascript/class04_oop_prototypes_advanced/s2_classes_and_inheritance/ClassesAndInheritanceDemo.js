// ClassesAndInheritanceDemo.js -- run: node ClassesAndInheritanceDemo.js
// Class, extends/super, overriding, private field, static.
class Car {
  static count = 0;
  static info() { return `Cars created: ${Car.count}`; }
  #engineOn = false;

  constructor(name) { this.name = name; Car.count++; }
  start() { this.#engineOn = true; return `${this.name} started`; }
  get running() { return this.#engineOn; }
}

class ElectricCar extends Car {
  constructor(name, battery) {
    super(name);              // before `this`
    this.battery = battery;
  }
  start() { return super.start() + " silently"; } // override + super
}

const c = new Car("Ferrari");
const e = new ElectricCar("Tesla", "100kWh");
console.log(c.start());
console.log(e.start(), "| running:", e.running);
console.log("static:", Car.info(), "| on instance:", e.info);
console.log("instanceof:", e instanceof ElectricCar, e instanceof Car);
console.log("on prototype:", Object.hasOwn(Car.prototype, "start"), "| private visible:", Object.keys(c));

try { Car("x"); } catch (err) { console.log("no new ->", err.constructor.name); }
