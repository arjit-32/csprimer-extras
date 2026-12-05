package class03_encapsulation_and_packages.s1_packages.school.english;

public class Teacher {

    private String name;

    public Teacher(String name) {
        this.name = name;
    }

    public void teach() {
        System.out.println(name + " is teaching English.");
    }
}
