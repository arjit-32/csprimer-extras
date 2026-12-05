# Exercise: Academic Gradebook & Rank Leaderboard

## Objective
Design an academic performance management system demonstrating:
1. **Student Record**:
   - `record Student(String studentId, String name)` with natural sort by ID.
2. **Gradebook Registry**:
   - Use `Map<Student, List<Double>>` to store multiple exam scores per student.
   - Implement `calculateAverage(Student s)`.
3. **Rank Leaderboard (TreeSet + Custom Comparator)**:
   - Rank students by average score in **descending order**.
   - If two students have identical averages, break the tie alphabetically by student name.
4. **Execution**:
   - Populate with at least 4 students, print average scores, and print the ordered leaderboard.
