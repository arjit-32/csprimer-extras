# Control Flow — Choosing a Path

## if / else-if / else
Conditions are evaluated top to bottom; **the first true branch wins**, the rest are skipped.
That makes *order* part of the logic:
```java
if (score >= 60)      grade = "C";
else if (score >= 90) grade = "A";     // unreachable in practice: 95 already matched >= 60
```
Order from most specific to least specific, or use bounded ranges.

Always use braces, even for one line. The "dangling else" and the "added a second line that isn't
in the if" bugs (Apple's `goto fail`) are real.

The condition must be a `boolean`, so C's `if (x = 5)` is a compile error. The one hole is booleans:
`if (flag = true)` compiles and assigns. Write `if (flag)`.

## Classic switch — fall-through is the trap
```java
switch (day) {
    case "SAT":            // no break: falls into the next case
    case "SUN":
        type = "weekend";  break;
    default:
        type = "weekday";
}
```
- Execution jumps to the matching label and **continues through every later case** until `break`.
  Occasionally useful (grouping labels, above), usually an accidental bug.
- Works on `int`-like types, `char`, enums, and `String` (uses `hashCode` then `equals`).
  Not on `long`, `double`, `boolean`.
- `switch (null)` throws `NullPointerException`.

## Modern switch (Java 14+) — prefer it
Arrow form: **no fall-through, no `break`**, can be an *expression* that yields a value, and the
compiler checks you covered all cases when the input is an enum/sealed type.
```java
String type = switch (day) {
    case "SAT", "SUN" -> "weekend";
    case "MON", "TUE", "WED", "THU", "FRI" -> "weekday";
    default -> throw new IllegalArgumentException("Unknown day: " + day);
};

int fee = switch (plan) {                 // block with yield when you need statements
    case "PRO" -> {
        int base = 100;
        yield base + 20;
    }
    case "FREE" -> 0;
    default -> 50;
};
```
Pattern matching in `switch` (type patterns, guards) arrives in class 11.

## if-else vs switch — how to choose
- **Ranges or compound conditions** (`age >= 18 && hasId`) → `if`.
- **One value compared with a fixed set of constants** (menu choice, status code, enum) → `switch`.
- Choosing a *behaviour* by type or state repeatedly is a design smell; polymorphism (class 4) replaces it.

## Example: guard clauses beat nesting
```java
if (amount <= 0)          return "Invalid amount";
if (amount > balance)     return "Insufficient balance";
return "OK";              // happy path stays un-indented
```
