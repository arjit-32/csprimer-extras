package class03_encapsulation_and_packages.a_packages.school.math;

/*
// Library
package = "XYZ"
class Cache {
}
class3.a_packages.school.math.Teacher
className = {package name}.{className}
class3.a_packages.school.math.Teacher


 */
public class Teacher {
    private String name;

    public Teacher(String name) {
        this.name = name;
    }

    public void teach() {
        System.out.println(name + " is teaching Mathematics.");
    }
}
