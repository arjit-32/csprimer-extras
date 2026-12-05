package class03_encapsulation_and_packages.s1_packages;

// Importing ONE Teacher is fine. Importing two classes with the same simple name is a compile error,
// so the second one is referred to by its fully qualified name (FQN).
import class03_encapsulation_and_packages.s1_packages.school.math.Teacher;

import java.util.List; // java.lang (String, System, Math...) is imported automatically; java.util is not.

public class PackageDemo {
    public static void main(String[] args) {
        // Simple name "Teacher" -> math.Teacher because of the import above
        Teacher mathTeacher = new Teacher("Mr. Sharma");
        mathTeacher.teach();                       // Mr. Sharma is teaching Mathematics.

        // FQN: no import needed, no ambiguity
        class03_encapsulation_and_packages.s1_packages.school.science.Teacher scienceTeacher =
                new class03_encapsulation_and_packages.s1_packages.school.science.Teacher("Ms. Gupta");
        scienceTeacher.teach();                    // Ms. Gupta is teaching Science.

        var englishTeacher = new class03_encapsulation_and_packages.s1_packages.school.english.Teacher("Mrs. Rao");
        englishTeacher.teach();                    // Mrs. Rao is teaching English.

        // The identity of a class is package + name, not just name:
        System.out.println(mathTeacher.getClass().getName());
        // class03_encapsulation_and_packages.s1_packages.school.math.Teacher
        System.out.println(mathTeacher.getClass() == scienceTeacher.getClass()); // false

        // import is only a compile-time shortcut for typing. It copies nothing and loads nothing;
        // the JVM loads a class lazily when it is first used.
        List<String> names = List.of(mathTeacher.getClass().getSimpleName());
        System.out.println(names);                 // [Teacher]
    }
}
