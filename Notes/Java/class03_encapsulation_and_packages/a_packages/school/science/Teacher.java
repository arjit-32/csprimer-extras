package class03_encapsulation_and_packages.a_packages.school.science;

/*
class3.a_packages.school.science.Teacher
 */
public class Teacher {
    private String name;

    public Teacher(String name) {
        this.name = name;
    }

    public void teach() {
        System.out.println(name + " is teaching Science.");
    }
}
