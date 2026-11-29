package class08_lambdas_and_streams_api.s5_exercise;

import java.util.*;
import java.util.stream.Collectors;

/**
 * SalesAnalyticsPipeline — Complete Solution for Class 8 Capstone Exercise.
 */
public class SalesAnalyticsPipeline {

    public record Sale(String txId, String category, double amount, String region) {}

    public static void main(String[] args) {
        System.out.println("=== Corporate Sales Intelligence Engine ===");

        List<Sale> sales = List.of(
            new Sale("TX-101", "Electronics", 1299.99, "US"),
            new Sale("TX-102", "Books", 29.50, "EU"),
            new Sale("TX-103", "Electronics", 499.00, "APAC"),
            new Sale("TX-104", "Home & Kitchen", 185.00, "US"),
            new Sale("TX-105", "Books", 14.99, "US"),
            new Sale("TX-106", "Electronics", 2199.00, "US"),
            new Sale("TX-107", "Home & Kitchen", 64.50, "EU"),
            new Sale("TX-108", "Electronics", 89.00, "US")
        );

        // Query 1: Total Revenue
        double totalRevenue = sales.stream()
            .mapToDouble(Sale::amount)
            .sum();
        System.out.printf("Total Gross Revenue: $%,.2f%n%n", totalRevenue);

        // Query 2: Revenue grouped by Category
        System.out.println("Revenue by Category:");
        Map<String, Double> revenueByCategory = sales.stream()
            .collect(Collectors.groupingBy(
                Sale::category,
                Collectors.summingDouble(Sale::amount)
            ));
        revenueByCategory.forEach((cat, rev) -> System.out.printf("  %-16s : $%,.2f%n", cat, rev));

        // Query 3: Top 3 Highest Sales
        System.out.println("\nTop 3 Highest-Value Transactions:");
        List<Sale> top3 = sales.stream()
            .sorted(Comparator.comparingDouble(Sale::amount).reversed())
            .limit(3)
            .toList();
        top3.forEach(s -> System.out.printf("  [%s] %-14s : $%,.2f (%s)%n", s.txId(), s.category(), s.amount(), s.region()));

        // Query 4: Partition Domestic (US) vs International
        System.out.println("\nDomestic (US) vs International Breakdown:");
        Map<Boolean, List<Sale>> regionalBreakdown = sales.stream()
            .collect(Collectors.partitioningBy(s -> "US".equalsIgnoreCase(s.region())));

        System.out.printf("  Domestic Sales Count      : %d transactions%n", regionalBreakdown.get(true).size());
        System.out.printf("  International Sales Count : %d transactions%n", regionalBreakdown.get(false).size());
    }
}
