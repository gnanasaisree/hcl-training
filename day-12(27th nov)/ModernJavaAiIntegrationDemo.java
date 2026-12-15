import java.util.*;
import java.util.stream.*;

public class ModernJavaAiIntegrationDemo {
    record OrderItem(String name, String category, Double price, boolean delivered) {}

    public static void main(String[] args) {
        List<OrderItem> items = List.of(
            new OrderItem("Laptop", "Electronics", 60000.0, true),
            new OrderItem("Cable", "Electronics", null, true),      // nullable price edge case!
            new OrderItem("Watch", "Fashion", 5000.0, false),
            new OrderItem("Tablet", "Electronics", 35000.0, true)
        );

        // AI-generated draft might blindly do: .mapToDouble(OrderItem::price).sum() -> NullPointerException!
        // Validated, null-safe & readable pipeline:
        Map<String, Double> deliveredTotalsByCategory = items.stream()
            .filter(OrderItem::delivered)
            .filter(item -> item.price() != null)
            .collect(Collectors.groupingBy(
                OrderItem::category,
                Collectors.summingDouble(OrderItem::price)
            ));

        System.out.println("Validated Delivered Totals by Category: " + deliveredTotalsByCategory);
    }
}
