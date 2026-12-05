package class03_encapsulation_and_packages.s1_packages.school.math;

// Fully qualified name = package + "." + class name
// -> class03_encapsulation_and_packages.s1_packages.school.math.Teacher
// The file must live in the matching folder: <source root>/class03_encapsulation_and_packages/s1_packages/school/math/Teacher.java
public class Teacher {
    private final String name;

    public Teacher(String name) {
        this.name = name;
    }

    public void teach() {
        System.out.println(name + " is teaching Mathematics.");
    }
}
