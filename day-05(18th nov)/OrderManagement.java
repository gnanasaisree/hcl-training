import java.util.*;
import java.util.stream.*;
import java.util.function.*;

class Order {
    int orderId;
    String customerName;
    String product;
    String category;
    double amount;
    String status;
    String city;

    Order(int orderId, String customerName, String product,
          String category, double amount, String status, String city) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    public String toString() {
        return orderId + " " + customerName + " " +
               product + " " + category + " " +
               amount + " " + status + " " + city;
    }
}

public class OrderManagement {

    public static void main(String[] args) {

        // Creating order dataset
        List<Order> orders = Arrays.asList(

            new Order(101, "Sneha", "Laptop",
                      "Electronics", 60000, "Delivered", "Hyderabad"),

            new Order(102, "Ravi", "Mobile",
                      "Electronics", 25000, "Pending", "Chennai"),

            new Order(103, "Priya", "Shoes",
                      "Fashion", 3000, "Delivered", "Hyderabad"),

            new Order(104, "Rahul", "Watch",
                      "Fashion", 5000, "Cancelled", "Bangalore"),

            new Order(105, "Kiran", "Tablet",
                      "Electronics", 35000, "Delivered", "Chennai")
        );

        // 1. Filter orders based on amount and status
        System.out.println("1. Filtered Orders:");

        orders.stream()
              .filter(o -> o.amount > 10000 &&
                           o.status.equals("Delivered"))
              .forEach(System.out::println);

        // 2. Sort orders by amount
        System.out.println("\n2. Orders Sorted by Amount:");

        orders.stream()
              .sorted(Comparator.comparingDouble(o -> o.amount))
              .forEach(System.out::println);

        // 3. Find highest order amount
        System.out.println("\n3. Highest Order Amount:");

        orders.stream()
              .max(Comparator.comparingDouble(o -> o.amount))
              .ifPresent(System.out::println);

        // Find lowest order amount
        System.out.println("\nLowest Order Amount:");

        orders.stream()
              .min(Comparator.comparingDouble(o -> o.amount))
              .ifPresent(System.out::println);

        // 4. Calculate total sales
        double totalSales = orders.stream()
                                  .mapToDouble(o -> o.amount)
                                  .sum();

        System.out.println("\n4. Total Sales: " + totalSales);

        // 5. Count number of orders
        long count = orders.stream().count();

        System.out.println("\n5. Total Number of Orders: " + count);

        // 6. Group orders by category
        System.out.println("\n6. Orders Grouped by Category:");

        Map<String, List<Order>> categoryGroups =
            orders.stream()
                  .collect(Collectors.groupingBy(o -> o.category));

        categoryGroups.forEach((category, list) -> {
            System.out.println(category + " : " + list);
        });

        // Group orders by city
        System.out.println("\nOrders Grouped by City:");

        Map<String, List<Order>> cityGroups =
            orders.stream()
                  .collect(Collectors.groupingBy(o -> o.city));

        cityGroups.forEach((city, list) -> {
            System.out.println(city + " : " + list);
        });

        // 7. Calculate average order amount
        double average = orders.stream()
                               .mapToDouble(o -> o.amount)
                               .average()
                               .orElse(0);

        System.out.println("\n7. Average Order Amount: " + average);
    }
}
