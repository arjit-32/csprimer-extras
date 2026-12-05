package class05_abstraction_interfaces_and_object.s9_object_and_strings;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * ObjectAndStringsDemo — Demonstrates the equals/hashCode contract,
 * String Constant Pool mechanics, StringBuilder vs StringBuffer, and Text Blocks.
 */
public class ObjectAndStringsDemo {

    // Domain Class with correct equals and hashCode implementation
    static class Employee {
        private final int id;
        private final String name;

        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true; // Identity check
            if (!(o instanceof Employee e)) return false; // Modern pattern matching instanceof
            return id == e.id && Objects.equals(name, e.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }

        @Override
        public String toString() {
            return "Employee{id=" + id + ", name='" + name + "'}";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. The equals() and hashCode() Contract ===");
        Employee emp1 = new Employee(101, "Arjit");
        Employee emp2 = new Employee(101, "Arjit");

        System.out.println("emp1 == emp2 (reference comparison) : " + (emp1 == emp2)); // false
        System.out.println("emp1.equals(emp2) (logical value)   : " + emp1.equals(emp2)); // true
        System.out.println("emp1.hashCode() == emp2.hashCode()  : " + (emp1.hashCode() == emp2.hashCode())); // true

        // Testing inside a HashSet (relies strictly on hashCode + equals)
        Set<Employee> employees = new HashSet<>();
        employees.add(emp1);
        employees.add(emp2); // Should NOT add duplicate because equals and hashCode match!
        System.out.println("HashSet size (expected 1 duplicate-free): " + employees.size());

        System.out.println("\n=== 2. String Constant Pool (SCP) Mechanics ===");
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println("s1 == s2 (both refer to SCP literal) : " + (s1 == s2)); // true
        System.out.println("s1 == s3 (s3 is a separate heap object): " + (s1 == s3)); // false
        System.out.println("s1.equals(s3) (value comparison)       : " + s1.equals(s3)); // true
        System.out.println("s1 == s3.intern() (explicit SCP fetch) : " + (s1 == s3.intern())); // true

        System.out.println("\n=== 3. Efficient String Mutation (StringBuilder) ===");
        StringBuilder sb = new StringBuilder("Core");
        sb.append(" Java").append(" 21").append(" LTS");
        System.out.println("Constructed string: " + sb.toString());

        System.out.println("\n=== 4. Modern Java Text Blocks (\"\"\") ===");
        String jsonPayload = """
                {
                    "course": "Core Java",
                    "version": 21,
                    "status": "Active"
                }
                """;
        System.out.println("JSON Text Block:\n" + jsonPayload);
    }
}
