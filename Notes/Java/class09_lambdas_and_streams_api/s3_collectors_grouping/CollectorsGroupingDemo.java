package class09_lambdas_and_streams_api.s3_collectors_grouping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * CollectorsGroupingDemo — Demonstrates groupingBy, partitioningBy,
 * downstream aggregations, and Collectors.teeing.
 */
public class CollectorsGroupingDemo {

    record Employee(String name, String department, double salary) {}

    record SalaryStats(double min, double max, double average) {}

    public static void main(String[] args) {
        List<Employee> roster = List.of(
            new Employee("Alice", "Engineering", 125_000),
            new Employee("Bob", "Engineering", 110_000),
            new Employee("Charlie", "HR", 75_000),
            new Employee("Diana", "Marketing", 90_000),
            new Employee("Evan", "Engineering", 140_000),
            new Employee("Fiona", "Marketing", 95_000)
        );

        System.out.println("=== 1. Basic groupingBy Department ===");
        Map<String, List<Employee>> byDept = roster.stream()
            .collect(Collectors.groupingBy(Employee::department));

        byDept.forEach((dept, empList) -> {
            System.out.println(dept + " : " + empList.stream().map(Employee::name).toList());
        });

        System.out.println("\n=== 2. groupingBy with Downstream Aggregations ===");
        // Count employees per department
        Map<String, Long> headCount = roster.stream()
            .collect(Collectors.groupingBy(Employee::department, Collectors.counting()));
        System.out.println("Headcount per department: " + headCount);

        // Average salary per department
        Map<String, Double> avgSalaryByDept = roster.stream()
            .collect(Collectors.groupingBy(
                Employee::department,
                Collectors.averagingDouble(Employee::salary)
            ));
        avgSalaryByDept.forEach((dept, avg) -> System.out.printf("  %-12s : $%,.2f%n", dept, avg));

        System.out.println("\n=== 3. partitioningBy (High Earners >= 100k) ===");
        Map<Boolean, List<Employee>> partitioned = roster.stream()
            .collect(Collectors.partitioningBy(e -> e.salary() >= 100_000));

        System.out.println("High Earners (>= 100k): " + partitioned.get(true).stream().map(Employee::name).toList());
        System.out.println("Standard Earners (< 100k): " + partitioned.get(false).stream().map(Employee::name).toList());

        System.out.println("\n=== 4. Modern Collectors.teeing (Dual Collector Merge) ===");
        // Compute min and max salary simultaneously in one pass!
        record MinMaxSalary(double min, double max) {}

        MinMaxSalary salaryBounds = roster.stream().collect(Collectors.teeing(
            Collectors.minBy((e1, e2) -> Double.compare(e1.salary(), e2.salary())),
            Collectors.maxBy((e1, e2) -> Double.compare(e1.salary(), e2.salary())),
            (optMin, optMax) -> new MinMaxSalary(
                optMin.map(Employee::salary).orElse(0.0),
                optMax.map(Employee::salary).orElse(0.0)
            )
        ));

        System.out.printf("Company Salary Range: Min = $%,.2f | Max = $%,.2f%n", 
            salaryBounds.min(), salaryBounds.max());
    }
}
