package class03_encapsulation_and_packages.s1_packages.school.science;

// Same simple name as math.Teacher, but a completely different class.
public class Teacher {
    private final String name;

    public Teacher(String name) {
        this.name = name;
    }

    public void teach() {
        System.out.println(name + " is teaching Science.");
    }
}
