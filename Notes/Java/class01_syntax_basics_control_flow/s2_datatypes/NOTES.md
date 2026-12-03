# Data Types — Primitives, References, and What a Variable Really Holds

## Two kinds of variable, two kinds of content
```
int age = 25;                       String name = "Asha";
stack frame                         stack frame            heap
┌────────────┐                      ┌──────────────┐       ┌──────────────┐
│ age │  25  │  value itself        │ name │ 0x7A… │ ───▶  │ "Asha" object│
└────────────┘                      └──────────────┘       └──────────────┘
```
- **Primitive** variable holds the *value*. Cannot be `null`. 8 of them.
- **Reference** variable holds a *pointer-like handle* to an object on the heap. May be `null`.
- `==` compares what the variable holds: values for primitives, **handles** for references.

## The 8 primitives — know ranges *and* failure modes
| Type | Bits | Notes |
|---|---|---|
| `byte`/`short`/`int`/`long` | 8/16/32/64 | signed, two's complement; `int` is the default integer |
| `float`/`double` | 32/64 | IEEE 754; `double` is the default decimal |
| `char` | 16 | an unsigned **UTF-16 code unit**, not "a character" (emoji need 2 `char`s) |
| `boolean` | unspecified | JVM-dependent (often a byte); only `true`/`false`, never `0`/`1` |

### Overflow wraps around silently
Two's complement means the range is a circle: one past the max lands on the min.
```java
int max = Integer.MAX_VALUE;          //  2_147_483_647
System.out.println(max + 1);          // -2_147_483_648   no exception!
Math.addExact(max, 1);                // throws ArithmeticException — use for money/counters
```
Real bug class: `int` milliseconds or byte counts overflow at ~24 days / 2 GB. Use `long`.

### `double` cannot represent 0.1
Binary fractions can't store 1/10 exactly, like decimal can't store 1/3.
```java
System.out.println(0.1 + 0.2);        // 0.30000000000000004
System.out.println(0.1 + 0.2 == 0.3); // false
```
- Compare with a tolerance: `Math.abs(a - b) < 1e-9`.
- **Never use `double` for money.** Use `BigDecimal` (built from a `String`) or integer paise/cents.

## Reference types
`String`, arrays, and every class you write. Default is `null`; dereferencing it → `NullPointerException`.

## Pass-by-value (always — even for objects)
Java copies the variable's content into the parameter. For a reference, the content is the
*handle*, so the method gets a **copy of the handle**: it can mutate the shared object, but it
can't re-point the caller's variable.
```java
static void rename(Learner l) { l.name = "Zed"; }        // caller sees change (same object)
static void replace(Learner l) { l = new Learner("Q"); } // caller sees NOTHING (copy re-pointed)
static void swap(int a, int b) { int t = a; a = b; b = t; } // can never swap the caller's ints
```
This is a favourite interview question: "Java is pass-by-value; the value of a reference is its address."

## Wrapper types preview
Each primitive has an object twin (`int`→`Integer`, `double`→`Double`, ...). Needed where objects
are required (collections: `List<Integer>`). Auto-boxing converts silently, but an `Integer` can be
`null` and unboxing a null throws NPE. Full treatment in class 5.

## Pitfalls
- `long big = 3_000_000_000;` fails: the literal is an `int` first. Write `3_000_000_000L`.
- `float f = 3.14;` fails: `3.14` is a `double`. Write `3.14f`.
- Underscores in literals are only readability: `1_000_000`.
