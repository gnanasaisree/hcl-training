import java.util.*;
import java.util.stream.*;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {

        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        employees.stream()
            .filter(e -> e.salary > 40000)
            .forEach(System.out::println);

        employees.stream()
            .map(e -> e.name.toUpperCase())
            .forEach(System.out::println);

        employees.stream()
            .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
            .forEach(System.out::println);

        employees.stream()
            .map(e -> e.department)
            .distinct()
            .forEach(System.out::println);

        employees.stream()
            .peek(e -> System.out.println("processing: " + e.name))
            .forEach(System.out::println);

        Optional<Employee> highest = employees.stream()
            .min(Comparator.comparingDouble(e -> e.salary));
        System.out.println(highest);

        double totalSalary = employees.stream()
            .map(e -> e.salary)
            .reduce(0.0, (a, b) -> a + b);
        System.out.println(totalSalary);

        boolean result = employees.stream()
            .allMatch(e -> e.salary > 20000);
        System.out.println(result);

        long count = employees.stream()
            .filter(e -> e.salary > 200000)
            .count();
        System.out.println(count);

        boolean any = employees.stream()
            .anyMatch(e -> e.salary > 65000);
        System.out.println(any);

        boolean none = employees.stream()
            .noneMatch(e -> e.salary < 10000);
        System.out.println(none);

        Optional<Employee> first = employees.stream()
            .filter(e -> e.department.equals("IT"))
            .findFirst();
        first.ifPresent(System.out::println);

        System.out.println("\n--- Find Any ---");

        Optional<Employee> find = employees.stream()
            .filter(e -> e.salary > 40000)
            .findAny();
        find.ifPresent(System.out::println);

        System.out.println("\n--- To Array ---");

        Employee[] arr = employees.stream()
            .filter(e -> e.salary > 40000)
            .toArray(Employee[]::new);

        for (Employee e : arr) {
            System.out.println(e);
        }

        System.out.println("\n--- Partitioning By ---");

        Map<Boolean, List<Employee>> partition =
            employees.stream()
                .collect(Collectors.partitioningBy(
                    e -> e.salary > 50000
                ));

        System.out.println("Salary > 50000: " + partition.get(true));
        System.out.println("Salary <= 50000: " + partition.get(false));
    }
}
