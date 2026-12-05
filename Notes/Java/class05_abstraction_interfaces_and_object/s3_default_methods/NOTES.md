# Interface Default Methods & the Diamond Problem

## Why default methods?
Before Java 8, adding a method to an interface broke **every** class implementing it.
A `default` method has a body, so existing implementors keep compiling.
This is how `List.sort()`, `Iterable.forEach()` and `Collection.stream()` were added.

```java
interface Vehicle {
    String name();
    default void start() { System.out.println(name() + " starting"); }
}
```
An implementing class can **inherit** the default or **override** it.

## Multiple interfaces with the same default method
A class may implement many interfaces. If two give it the same default method
signature, Java will not guess — it is a **compile error** unless resolved:

```java
interface Camera { default void turnOn() { ... } }
interface Phone  { default void turnOn() { ... } }

class SmartPhone implements Camera, Phone {
    @Override
    public void turnOn() {
        Camera.super.turnOn();   // InterfaceName.super.method()
        Phone.super.turnOn();
    }
}
```

## Resolution rules (applied in order)
| # | Rule | Example |
|---|------|---------|
| 1 | **Class wins** — a method from the class or its superclass beats any interface default | `Dog extends Animal implements Walker` → `Animal.move()` |
| 2 | **Most specific interface wins** — a sub-interface's override beats its parent's | `FriendlyGreeter extends Greeter` |
| 3 | **Otherwise the class must override** — optionally calling `X.super.m()`, or re-declare it `abstract` to push the choice to subclasses | `SmartPhone`, `Machine` |

## Things to remember
- `X.super.m()` only works for interfaces the class **directly** implements.
- **Static** interface methods are not inherited and never conflict — call `Interface.method()`.
- Same name but **different return types** with abstract methods is still an error (see the comment in `InterfaceDemo`).
- Defaults cannot override `Object` methods (`equals`, `hashCode`, `toString`).
- Interfaces still have **no state**, so this is multiple inheritance of *behaviour*, not of fields — which is why it is safe.

## Abstract class vs interface with defaults
Defaults narrow the gap, but an abstract class can still hold instance fields and constructors; an interface cannot.

## Example in this folder
- `DefaultMethodsDemo.java` — run it to see each rule's output.
