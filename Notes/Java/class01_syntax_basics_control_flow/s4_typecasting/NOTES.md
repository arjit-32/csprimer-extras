# Type Casting — Where Silent Data Loss Hides

## Widening is automatic and *usually* safe
```
byte → short → int → long → float → double      char → int
```
Gotcha: **`int`/`long` → `float`/`double` can lose precision.** A `float` has only 24 bits of mantissa.
```java
int big = 16_777_217;
float f = big;                // 1.6777216E7  — the "+1" is gone, compiler says nothing
```
A `double` holds any `int` exactly, but not every `long`.

## Narrowing needs an explicit cast — *you* accept the loss
```java
double price = 99.99;
int whole = (int) price;      // 99  (truncates toward zero, does NOT round)
int rounded = (int) Math.round(price);   // 100

byte b = (byte) 200;          // -56 : keeps only the low 8 bits, so the value wraps
int  n = (int) 3_000_000_000L;// -1294967296
```
Mental model: narrowing a whole number = chop off high-order bits. No exception, ever.

## Hidden casts you did not write
1. **Compound assignment casts for you:**
```java
byte b = 127;
b += 1;                       // compiles! means b = (byte)(b + 1)  → -128
b = b + 1;                    // compile error: b + 1 is an int
```
2. **Arithmetic promotes to at least `int`:** `byte + byte` is an `int`, `char + int` is an `int`.
3. **Integer division happens *before* widening:**
```java
int sum = 7, count = 2;
double wrong = sum / count;            // 3.0  — int/int = 3, THEN widened
double right = (double) sum / count;   // 3.5  — cast binds tighter than /
double alsoWrong = (double) (sum / count);   // 3.0 again; cast the operand, not the result
```
This is the #1 source of wrong averages and percentages.

## What a cast can't do
- Primitive ↔ `String` is not a cast: use `String.valueOf(n)` / `Integer.parseInt(s)`.
- `boolean` can't be cast to or from numbers.
- Casting *references* (`(Dog) animal`) is a different mechanism — see class 4.

## Quick rule
If the target type has fewer bits or drops the fraction, the compiler makes you write the cast.
If it *doesn't* make you and yet data can be lost (`long`→`float`, `+=`), you must remember.
