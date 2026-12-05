package class08_collections_framework_deep_dive.s5_exercise;

import java.util.*;

/**
 * StudentGradeBookApp — Complete Solution for Class 7 Capstone Exercise.
 */
public class StudentGradeBookApp {

    public record Student(String id, String name) implements Comparable<Student> {
        @Override
        public int compareTo(Student other) {
            return this.id.compareTo(other.id);
        }
    }

    public record StudentRank(Student student, double average) {}

    public static class GradeBook {
        private final Map<Student, List<Double>> grades = new HashMap<>();

        public void addGrade(Student s, double score) {
            grades.computeIfAbsent(s, k -> new ArrayList<>()).add(score);
        }

        public double calculateAverage(Student s) {
            List<Double> scores = grades.get(s);
            if (scores == null || scores.isEmpty()) return 0.0;
            double sum = 0.0;
            for (double sc : scores) sum += sc;
            return sum / scores.size();
        }

        public Set<StudentRank> getLeaderboard() {
            // Sort by average descending; tie-break alphabetically by student name
            Comparator<StudentRank> rankComparator = Comparator
                .comparingDouble(StudentRank::average).reversed()
                .thenComparing(sr -> sr.student().name());

            Set<StudentRank> leaderboard = new TreeSet<>(rankComparator);
            for (Student s : grades.keySet()) {
                leaderboard.add(new StudentRank(s, calculateAverage(s)));
            }
            return leaderboard;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Academic Gradebook & Rank Leaderboard ===");

        GradeBook gradeBook = new GradeBook();

        Student s1 = new Student("STU-101", "Bob Johnson");
        Student s2 = new Student("STU-102", "Alice Smith");
        Student s3 = new Student("STU-103", "Charlie Brown");
        Student s4 = new Student("STU-104", "Diana Prince");

        // Add exam scores
        gradeBook.addGrade(s1, 85.0);
        gradeBook.addGrade(s1, 90.0);

        gradeBook.addGrade(s2, 95.0);
        gradeBook.addGrade(s2, 98.0);

        gradeBook.addGrade(s3, 78.0);
        gradeBook.addGrade(s3, 82.0);

        gradeBook.addGrade(s4, 95.0);
        gradeBook.addGrade(s4, 98.0); // Exact tie with Alice Smith!

        System.out.println("Student Averages:");
        for (Student s : List.of(s1, s2, s3, s4)) {
            System.out.printf("  %s (%s): %.2f%n", s.name(), s.id(), gradeBook.calculateAverage(s));
        }

        System.out.println("\nOfficial Leaderboard (Sorted by Avg Desc, Name Asc):");
        int rank = 1;
        for (StudentRank sr : gradeBook.getLeaderboard()) {
            System.out.printf("  Rank %d: %-15s (ID: %s) -> Average: %.2f%n", 
                rank++, sr.student().name(), sr.student().id(), sr.average());
        }
    }
}
