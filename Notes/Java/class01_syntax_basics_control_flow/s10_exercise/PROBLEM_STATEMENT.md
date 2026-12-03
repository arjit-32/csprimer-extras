# Exercise — Learner Manager

Class 1 capstone. Combines: variables, casting, `if`/`switch`, loops, methods, arrays, `Scanner`.

## Background
Build a console **Learner Management System (LMS)** that lets an instructor manage learners from a menu.

## Data per learner
- **Name** (`String`), **Age** (`int`), **XP** (`int`, experience points)

## Menu
```
===== Learner Manager =====
1. Add Learner
2. Display All Learners
3. Calculate Average XP
4. Exit
Select: _
```

## Functional requirements
1. **Add Learner** — read name, age, XP. Age must be **18–100**; otherwise print an error and do **not** add.
   Also reject an empty name and negative XP. When the list is full (10), say so.
2. **Display All Learners** — formatted list; friendly message when empty.
3. **Calculate Average XP** — decimal result with 2 places; friendly message when empty.
4. **Exit** — print a goodbye and stop. Any other choice → "Invalid option".

## Constraints
- A single class with `main`, small helper methods.
- Parallel arrays (`String[] names`, `int[] ages`, `int[] xpValues`) of fixed size 10, plus a `count`.
- `Scanner` for input, `switch` for the menu, `if`/`else` for validation, a `while` loop for the program loop.

## Sample session
```
===== Learner Manager =====
1. Add Learner
...
Select: 1
Enter name: Alice
Enter age: 22
Enter XP: 120
Learner added successfully!

Select: 1
Enter name: Bob
Enter age: 15
Invalid age. Age must be between 18 and 100.

Select: 2
--- Learner List ---
1. Alice | Age: 22 | XP: 120

Select: 3
Average XP: 120.00

Select: 4
Goodbye!
```

## Things to think about (the traps this exercise sets)
- **Newline trap (s14):** mixing `nextInt()` and `nextLine()` skips an input. Either consume the leftover newline
  or read every value with `nextLine()` and parse it.
- **Bad input:** typing `abc` at "Select:" makes `nextInt()` throw `InputMismatchException`. How would you survive that?
- **Average (s4):** `total / count` is integer division. Where must the cast go?
- **Only `count` slots are valid:** looping to `names.length` prints `null` entries.
- **Parallel arrays are fragile.** What breaks if you delete learner 2? (This is the motivation for classes in s9.)

## Stretch goals
- Add "Search by name" (remember: compare strings with `equals`, s12).
- Add "Highest XP learner".
- Add "Remove learner" by shifting later elements left.

## Run
```bash
# from Notes/Java
javac class01_syntax_basics_control_flow/s10_exercise/LearnerManagementSystem.java
java  class01_syntax_basics_control_flow.s10_exercise.LearnerManagementSystem
```
The reference solution is `LearnerManagementSystem.java` in this folder — try it yourself first.
