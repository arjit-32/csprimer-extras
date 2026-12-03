# Operators — Only the Parts That Bite

You know `+ - * / %`. The notes below are the behaviours that cause real bugs and interview questions.

## Arithmetic edge cases
| Expression | Result | Why |
|---|---|---|
| `10 / 3` | `3` | int ÷ int truncates (toward zero) |
| `-7 / 2`, `-7 % 2` | `-3`, `-1` | `%` takes the sign of the **dividend**; `(a/b)*b + a%b == a` |
| `5 / 0` | `ArithmeticException` | integer division by zero is an error |
| `5.0 / 0` | `Infinity` | floating point never throws |
| `0.0 / 0` | `NaN` | and `NaN == NaN` is **false**; use `Double.isNaN(x)` |
| `Integer.MAX_VALUE + 1` | `-2147483648` | silent wraparound (s2) |

`n % 2 == 1` is **wrong** for negative odd n (`-3 % 2 == -1`). Use `n % 2 != 0`.

## `==` : values for primitives, identity for references
```java
int a = 5, b = 5;                       a == b            // true
new Learner("A") == new Learner("A")    // false — two objects
"x".equals("x")                         // content comparison (s12)
```
Floating point: never `==` the results of calculations (s2). Compare with a tolerance.

## Logical operators short-circuit — use it deliberately
`&&` stops at the first `false`, `||` at the first `true`; the right side may never run.
```java
if (learner != null && learner.getXp() > 100) { ... }   // safe: no NPE when learner is null
if (count != 0 && total / count > 50)         { ... }   // safe: no divide by zero
```
Non-short-circuit `&` and `|` evaluate both sides (rarely wanted on booleans).
Also: side effects on the right (`x > 0 && ++y > 0`) may silently not happen.

## Increment: prefix vs postfix, and the self-assignment trap
```java
int i = 5;
int a = i++;      // a = 5, i = 6   (use, then add)
int b = ++i;      // i = 7, b = 7   (add, then use)

int k = 5;
k = k++;          // k is STILL 5: k++ yields old value 5, increments, then assignment overwrites with 5
```
Rule: don't put `++` inside larger expressions or use the same variable twice in one statement.

## Compound assignment
`x += y` is `x = (T)(x + y)` — includes a hidden cast (s4). `x *= 1.5` on an `int` compiles and truncates.

## Ternary — an expression, not a statement
```java
String status = xp >= 100 ? "Top" : "Learning";
```
Keep it to one level; nested ternaries are unreadable. Mixed types promote: `true ? 1 : 2.0` gives `1.0`.

## Precedence — don't memorise it, parenthesize
`&&` binds tighter than `||`; `a || b && c` means `a || (b && c)`. Add parentheses to make intent obvious.

## Bitwise (know they exist)
`& | ^ ~ << >> >>>` operate on bits: flags, masks, hashing. `x << 1` is `x * 2`; `>>` keeps sign, `>>>` fills with zeros.
