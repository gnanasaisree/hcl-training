import java.util.*;

class InvalidEnrollmentException extends RuntimeException {
    public InvalidEnrollmentException(String message) {
        super(message);
    }
}

class CourseEnrollment {
    private final int id;
    private final String traineeName;
    private final String track;

    public CourseEnrollment(int id, String traineeName, String track) {
        if (traineeName == null || traineeName.isBlank()) {
            throw new InvalidEnrollmentException("Trainee name cannot be blank");
        }
        this.id = id;
        this.traineeName = traineeName.trim();
        this.track = track;
    }

    public int getId() {
        return id;
    }

    public String getTraineeName() {
        return traineeName;
    }

    public String getTrack() {
        return track;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CourseEnrollment other)) return false;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + " - " + traineeName + " (" + track + ")";
    }
}

public class CoreJavaAssessmentAndAiDemo {
    public static void main(String[] args) {
        List<CourseEnrollment> roster = new ArrayList<>();
        roster.add(new CourseEnrollment(101, "Sneha", "Java Fullstack"));
        roster.add(new CourseEnrollment(102, "Ravi", "Java Fullstack"));
        roster.add(new CourseEnrollment(103, "Priya", "Cloud & DevOps"));

        Map<String, List<CourseEnrollment>> byTrack = new HashMap<>();
        for (CourseEnrollment entry : roster) {
            byTrack.computeIfAbsent(entry.getTrack(), k -> new ArrayList<>()).add(entry);
        }

        for (Map.Entry<String, List<CourseEnrollment>> entry : byTrack.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        try {
            roster.add(new CourseEnrollment(104, "   ", "Java Fullstack"));
        } catch (InvalidEnrollmentException ex) {
            System.out.println("Validation caught: " + ex.getMessage());
        }
    }
}
