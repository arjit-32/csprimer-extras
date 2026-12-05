package class04_inheritance_and_polymorphism.s4_polymorphism;

/**
 * OverloadingDemo — compile-time polymorphism (same name, different parameters).
 */
public class OverloadingDemo {

    static class Calculator {
        int add(int a, int b)                  { return a + b; }
        int add(int a, int b, int c)           { return a + b + c; }        // different count
        double add(double a, double b)         { return a + b; }            // different types
        String add(String text, int number)    { return text + number; }    // different order
        // Note: changing ONLY the return type does NOT compile.
    }

    static class Employee {
        String name;
        int age;

        Employee()                 { this("Unknown", 0); }   // constructor overloading
        Employee(String name)      { this(name, 0); }
        Employee(String name, int age) {
            this.name = name;
            this.age = age;
        }

        void display() {
            System.out.println("  " + name + " (age " + age + ")");
        }
    }

    static void show(int a)    { System.out.println("show(int): " + a); }
    static void show(double a) { System.out.println("show(double): " + a); }

    public static void main(String[] args) {
        System.out.println("=== Method Overloading ===");
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 3));
        System.out.println(calc.add(5, 3, 2));
        System.out.println(calc.add(2.5, 3.5));
        System.out.println(calc.add("Score: ", 100));

        System.out.println("\n=== Constructor Overloading ===");
        new Employee().display();
        new Employee("Rahul").display();
        new Employee("Priya", 25).display();

        System.out.println("\n=== Automatic Type Promotion ===");
        byte b = 5;
        float f = 3.14f;
        show(b);   // byte -> promoted to int
        show(f);   // float -> promoted to double
    }
}
