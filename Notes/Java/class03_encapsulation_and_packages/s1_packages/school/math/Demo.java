package class03_encapsulation_and_packages.s1_packages.school.math;

// Same package as math.Teacher -> no import needed.
// (Importing science.Teacher here would clash with math.Teacher in the same package scope.)
public class Demo {

    public void test() {
        Teacher teacher = new Teacher("test");
        teacher.teach();
    }
}
