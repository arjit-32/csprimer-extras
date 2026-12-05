# Exercise — Learner Management System (Session 6)

## Problem Statement
Build a **Learner Management System (LMS)** that manages learner records.

## Requirements

### Core Features (Menu-Driven Interface)
1. **Add new learners** — name, age, XP score
2. **Display all learner details**
3. **Calculate and display the average XP** of all learners
4. **Exit** the program

### Validation Rules
- Use `if-else` to validate learner age (must be between 18 and 100)
- Use a `switch` statement to handle menu selection

### Loops
- Keep the menu active until the user chooses to exit
- Use loops to iterate through learners for display and average calculation

### Exception Handling (Session 6)
- Handle `InputMismatchException` for invalid menu/number input
- Handle capacity limits safely without crashing
- Use `try-catch` to prevent program crashes on bad input
- **Stretch:** replace the capacity check with a custom `LearnerRegistryFullException` and the age check with an `IllegalArgumentException` thrown by a `validateAge(int)` method (fail fast, then catch at the menu level). Which of the two should be checked, and why? (See `s1_exception_handling/NOTES.md`.)

### Compilation & Execution
From `Notes/Java/`:
```bash
javac -d out class06_exception_handling/s2_exercise/LearnerManagementSystem.java
java -cp out class06_exception_handling.s2_exercise.LearnerManagementSystem
```

## Sample Output
```
=== Learner Management System ===
1. Add Learner
2. Display All Learners
3. Calculate Average XP
4. Exit
Choose an option: 1
Enter learner name: Alice
Enter learner age: 22
Enter learner XP: 85
Learner added successfully!
```
