import java.util.*;


class Product implements Comparable<Product> {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public int compareTo(Product other) {
        return Integer.compare(this.id, other.id); // natural ordering by ID
    }

    @Override
    public String toString() {
        return id + ":" + name + "(₹" + price + ")";
    }
}

public class MapAndSortingDemo {
    public static void main(String[] args) {
        // HashMap (O(1) lookup, unordered) vs TreeMap (sorted keys)
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("IT", 12);
        hashMap.put("HR", 5);
        hashMap.put("Finance", 8);

        Map<String, Integer> treeMap = new TreeMap<>(hashMap);
        System.out.println("HashMap: " + hashMap);
        System.out.println("TreeMap (sorted keys): " + treeMap);

        List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(3, "Keyboard", 1500),
            new Product(1, "Laptop", 65000),
            new Product(2, "Mouse", 800)
        ));

        Collections.sort(products);
        System.out.println("Sorted by ID (Comparable): " + products);

        products.sort(Comparator.comparingDouble((Product p) -> p.price));
        System.out.println("Sorted by Price (Comparator): " + products);
    }
}
