# Classes & Inheritance

## 1. Classes
`class` is syntax over prototypes. Methods live on `Class.prototype`, shared by all instances.
```js
class Car {
  constructor(name) { this.name = name; }   // runs on `new`
  start() { return `${this.name} started`; }
}
new Car("Ferrari").start();
```
- Calling a class without `new` throws.
- Classes are not usable before their declaration (temporal dead zone).

## 2. extends / super
```js
class ElectricCar extends Car {
  constructor(name, battery) {
    super(name);            // must come before using `this`
    this.battery = battery;
  }
}
```
- `super(...)` calls the parent constructor; required in a subclass constructor that defines one.

## 3. Overriding
Child method replaces the parent's; call the parent's with `super.method()`.
```js
start() { return super.start() + " silently"; }
```

## 4. Private Fields
```js
class Account {
  #balance = 0;
  deposit(n) { this.#balance += n; }
  get balance() { return this.#balance; }
}
```
- `#x` is only accessible inside the class body; outside access is a **SyntaxError**.
- Not on the prototype and not reachable by reflection (unlike the `_x` convention).

## 5. Static
Belong to the class, not instances: `static info() {}` called as `Car.info()`.
- Subclasses inherit statics; `this` inside a static method is the class.
- `static #count` gives private static state.

## Gotchas
- `this` is lost if a method is detached (`const f = obj.start; f()`) -- bind or use arrow.
- Instances have no access to statics (`car.info` is `undefined`).
- `instanceof` checks the prototype chain.
