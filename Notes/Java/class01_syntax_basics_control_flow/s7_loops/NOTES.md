# Loops — Repetition Without Off-by-One Bugs

## Pick by the question you're asking
| Question | Loop |
|---|---|
| "Do this N times / for each index" | `for` |
| "Visit every element, index not needed" | for-each |
| "Keep going while something is true; may be 0 times" | `while` |
| "Do it once, *then* decide whether to repeat" (menus, retry, read-then-validate) | `do-while` |

## Think in invariants
A loop is correct if you can state what is **true at the top of every iteration** and why the
condition ending it gives the answer.
```java
// Invariant: 'sum' holds the total of scores[0 .. i-1]
int sum = 0;
for (int i = 0; i < scores.length; i++) sum += scores[i];
// when i == length the invariant says: sum = total of everything
```
Off-by-one bugs are almost always a mismatched invariant. Memorise the idiom for 0-based, n elements:
`for (int i = 0; i < n; i++)` — **`<`, not `<=`** (`<= length` → `ArrayIndexOutOfBoundsException`).

## for-each: prefer it when you don't need the index
```java
for (String name : names) { ... }       // no index to get wrong
```
- It iterates a **copy of each element's value** into `name`; reassigning `name` doesn't change the array.
  (For objects, you can still mutate the object it points to.)
- Don't structurally modify a collection inside a for-each → `ConcurrentModificationException` (class 7).
- Use the indexed loop when you need `i`, need to go backwards, skip around, or write back to the array.

## Jump statements
- `break` leaves the **innermost** loop (or switch). `continue` jumps to the next iteration.
- To leave **nested** loops use a label:
```java
search:
for (int r = 0; r < seats.length; r++) {
    for (int c = 0; c < seats[r].length; c++) {
        if (seats[r][c] == FREE) { found = r + "," + c; break search; }
    }
}
```
- `return` exits the whole method — often clearer than a flag variable.

## Infinite loops are a tool when they have a real exit
```java
while (true) {                      // menu loop, server loop
    int choice = readChoice();
    if (choice == EXIT) break;
    handle(choice);
}
```
Accidental infinite loops: forgetting the update, updating the wrong variable, or a floating-point
counter (`for (double d = 0; d != 1.0; d += 0.1)` never hits `1.0` exactly — s2).

## Gotchas
- A `for` counter declared in the header is scoped to the loop (s3).
- `while (i < n)` then modifying `n` or the collection inside is a recipe for surprises; keep loop
  bounds stable or re-derive them explicitly.
- `do-while` needs the trailing `;`.
