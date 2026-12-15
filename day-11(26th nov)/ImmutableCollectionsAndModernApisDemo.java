import java.util.*;

public class ImmutableCollectionsAndModernApisDemo {
    public static void main(String[] args) {
        List<String> modules = List.of("Core Java", "Lambdas", "Streams", "CompletableFuture");
        Set<Integer> batchIds = Set.of(101, 102, 103);
        Map<String, String> mentorMap = Map.of(
            "Core Java", "Completed",
            "Modern Java", "Completed up to AI Integration"
        );

        System.out.println("Modules: " + modules);
        System.out.println("Batch IDs: " + batchIds);
        System.out.println("Status Map: " + mentorMap);

        // Modern String methods (Java 11–15)
        String raw = "   HCL Training\nJava Fullstack   ";
        System.out.println("isBlank(\"   \"): " + "   ".isBlank());
        System.out.println("strip(): '" + raw.strip() + "'");
        System.out.println("repeat(): " + "-".repeat(20));
        System.out.println("formatted(): " + "Batch %d -> %s".formatted(1, "Active"));
        raw.strip().lines().forEach(line -> System.out.println("Line: " + line));
    }
}
