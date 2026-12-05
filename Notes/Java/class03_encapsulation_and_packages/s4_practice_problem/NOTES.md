# Practice Problem: Student Report Card System

## Problem Statement
Design a `StudentReportCard` class that stores a student's information and grades securely
using encapsulation.

### Requirements:
1. The class should have the following **private** fields:
   - `name` (String) - student's name
   - `rollNumber` (int) - student's roll number
   - `mathScore` (double) - marks in Math (0-100)
   - `scienceScore` (double) - marks in Science (0-100)
   - `englishScore` (double) - marks in English (0-100)

2. Provide a **constructor** that takes `name` and `rollNumber`.

3. Provide **public getters** for all fields.

4. Provide **public setters** for the three scores with **validation**:
   - Score must be between 0 and 100 (inclusive).
   - If an invalid score is passed, print an error message and do NOT update the score.

5. Write a **public method** `getPercentage()` that returns the average of the three scores.

6. Write a **public method** `getGrade()` that returns:
   - "A" if percentage >= 80
   - "B" if percentage >= 60
   - "C" if percentage >= 40
   - "F" if percentage < 40

7. Write a **public method** `printReportCard()` that prints all details in this format:
   ```
   === Report Card ===
   Name: Rahul
   Roll Number: 101
   Math: 85.0
   Science: 72.0
   English: 90.0
   Percentage: 82.33%
   Grade: A
   ===================
   ```

### Test your class:
Write a `Main` class that:
1. Creates a student with name "Rahul" and roll number 101.
2. Sets math=85, science=72, english=90 and prints the report card.
3. Tries to set an invalid score (e.g., math = -10) and verifies it gets rejected.
4. Creates another student "Priya" with roll number 102, sets scores, and prints her report card.

## Solution
See the `solution/` folder after you have attempted the problem.

```bash
# from Notes/Java/
javac -d out class03_encapsulation_and_packages/s4_practice_problem/solution/*.java
java -cp out class03_encapsulation_and_packages.s4_practice_problem.solution.Main
```

Expected output (first card, then the rejected score, then Priya):
```
=== Report Card ===
Name: Rahul
Roll Number: 101
Math: 85.0
Science: 72.0
English: 90.0
Percentage: 82.33%
Grade: A
===================

Trying to set invalid math score (-10):
Invalid math score: -10.0. Must be between 0 and 100.
Math score is still: 85.0
...
```

## Self-check
- Can any code outside the class put a score of 150 into a card? (It must be impossible.)
- Is `getPercentage()` stored in a field, or computed? Why is computing better? (A stored copy can go stale when a score changes: derived data should be derived.)
- Which fields never change after construction, and could therefore be `final`? (`name`, `rollNumber`.)

## Discussion & extensions
The spec says "print an error and do NOT update". That is fine for a first exercise, but in real code printing from inside a model class is poor design: the caller can't tell the update failed, and a UI/API layer can't decide how to report it. Try these refinements:
1. **Throw instead of print**: `throw new IllegalArgumentException("Math score must be 0-100: " + score)`. The caller now cannot ignore a bad value.
2. **Remove the triple duplication**: one private `validate(double score, String subject)` helper used by all three setters (or store scores in a `Map<String, Double>`).
3. **Make `name` and `rollNumber` `final`** and validate them in the constructor (non-blank name, positive roll number): an object that can't exist in an invalid state needs no later checks.
4. **Go immutable**: no setters; pass all three scores to the constructor, and "changing" a score returns a new `StudentReportCard`. Compare how the rest of the code reads.
5. **Looking ahead**: `Grade` as an `enum` (A, B, C, F) rather than a `String` (no typos possible, class05); the card as a `record` (class05+).
