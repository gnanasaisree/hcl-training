import java.io.*;
import java.util.*;


class Box<T extends Number> { // Bounded generic type
    private final T value;

    Box(T value) {
        this.value = value;
    }

    public double doubleValue() {
        return value.doubleValue();
    }
}

public class GenericsAndMemoryDemo {
    // Upper-bounded wildcard (? extends Number)
    public static double sumNumbers(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100);
        Box<Double> doubleBox = new Box<>(45.5);
        System.out.println("Boxes sum: " + (intBox.doubleValue() + doubleBox.doubleValue()));

        List<Integer> nums = Arrays.asList(10, 20, 30);
        System.out.println("Wildcard sum: " + sumNumbers(nums));

        // try-with-resources ensures AutoCloseable resources are closed automatically
        String sampleData = "Assessment 1: Core Java Checkpoint Passed";
        try (BufferedReader reader = new BufferedReader(new StringReader(sampleData))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }

        // Memory notes: local primitives/references live on Stack; objects live on Heap (managed by GC).
    }
}
