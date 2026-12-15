import java.util.*;
import java.util.stream.*;


public class CollectorsAndParallelStreamsDemo {
    static class Sale {
        String region;
        String item;
        double revenue;

        Sale(String region, String item, double revenue) {
            this.region = region;
            this.item = item;
            this.revenue = revenue;
        }
    }

    public static void main(String[] args) {
        List<Sale> sales = Arrays.asList(
            new Sale("South", "Laptop", 60000),
            new Sale("South", "Mouse", 1200),
            new Sale("North", "Monitor", 18000),
            new Sale("North", "Keyboard", 2500),
            new Sale("West", "Tablet", 32000)
        );

        // Downstream collectors: summingDouble & counting
        Map<String, Double> revenueByRegion = sales.stream()
            .collect(Collectors.groupingBy(s -> s.region, Collectors.summingDouble(s -> s.revenue)));
        System.out.println("Revenue by Region: " + revenueByRegion);

        Map<String, Long> countByRegion = sales.stream()
            .collect(Collectors.groupingBy(s -> s.region, Collectors.counting()));
        System.out.println("Count by Region: " + countByRegion);

        // Joining strings
        String itemList = sales.stream()
            .map(s -> s.item)
            .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Items Sold: " + itemList);

        // Summary statistics
        DoubleSummaryStatistics stats = sales.stream()
            .collect(Collectors.summarizingDouble(s -> s.revenue));
        System.out.println("Stats -> Count: " + stats.getCount() + ", Max: " + stats.getMax() + ", Avg: " + stats.getAverage());

        // Parallel stream awareness (best for CPU-bound stateless work on large datasets)
        double parallelTotal = sales.parallelStream()
            .mapToDouble(s -> s.revenue)
            .sum();
        System.out.println("Parallel Stream Total: " + parallelTotal);
    }
}
