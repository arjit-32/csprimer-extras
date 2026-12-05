package class09_lambdas_and_streams_api.s2_streams_pipeline;

import java.util.List;

/**
 * StreamsPipelineDemo — Demonstrates lazy evaluation, filtering, mapping,
 * flatMap, reduction, and short-circuiting.
 */
public class StreamsPipelineDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Core Stream Pipeline ===");
        List<String> names = List.of("alice", "bob", "alexander", "charlie", "anna", "bob");

        // Filter names starting with 'a', deduplicate, convert to uppercase, sort by length desc
        List<String> filteredNames = names.stream()
                .filter(name -> name.startsWith("a"))
                .distinct()
                .map(String::toUpperCase)
                .sorted((s1, s2) -> Integer.compare(s2.length(), s1.length()))
                .toList(); // Modern Java 16+ terminal operation

        System.out.println("Processed names: " + filteredNames);

        System.out.println("\n=== 2. flatMap Demonstration ===");
        List<List<String>> developerSkills = List.of(
                List.of("Java", "Spring"),
                List.of("Docker", "Kubernetes"),
                List.of("Java", "PostgreSQL", "Kafka")
        );

        List<String> uniqueSkills = developerSkills.stream()
                .flatMap(List::stream) // Flattens Stream<List<String>> to Stream<String>
                .distinct()
                .sorted()
                .toList();

        System.out.println("Unique flattened skills: " + uniqueSkills);

        System.out.println("\n=== 3. Reduction (Aggregations) ===");
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        int sum = numbers.stream().reduce(0, Integer::sum);
        System.out.println("Sum of numbers: " + sum);

        int max = numbers.stream().reduce(Integer.MIN_VALUE, Integer::max);
        System.out.println("Max number: " + max);

        System.out.println("\n=== 4. Proof of Lazy Evaluation & Short-Circuiting ===");
        List<String> words = List.of("apple", "banana", "avocado", "cherry", "apricot");

        String firstMatch = words.stream()
                .filter(w -> {
                    System.out.println("  [filter] testing: " + w);
                    return w.startsWith("a");
                })
                .map(w -> {
                    System.out.println("  [map] transforming: " + w);
                    return w.toUpperCase();
                })
                .findFirst() // Short-circuits immediately after finding the first item!
                .orElse("None");

        System.out.println("Result: " + firstMatch);
        System.out.println("Notice: 'banana', 'avocado', 'cherry', 'apricot' were never mapped!");
    }
}
