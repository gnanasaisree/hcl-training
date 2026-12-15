import java.time.*;
import java.util.*;
import java.util.stream.*;


public class EmployeeAnalyticsPractice {
    static class StaffRecord {
        String name;
        String dept;
        LocalDate joinDate;
        String email;

        StaffRecord(String name, String dept, LocalDate joinDate, String email) {
            this.name = name;
            this.dept = dept;
            this.joinDate = joinDate;
            this.email = email;
        }
    }

    public static void main(String[] args) {
        List<StaffRecord> staff = Arrays.asList(
            new StaffRecord("Ravi", "IT", LocalDate.of(2023, 5, 10), "ravi@hcl.example.com"),
            new StaffRecord("Priya", "HR", LocalDate.of(2025, 1, 15), null),
            new StaffRecord("Kiran", "IT", LocalDate.of(2021, 8, 1), "kiran@hcl.example.com")
        );

        LocalDate refDate = LocalDate.of(2026, 11, 23);

        // Find IT staff emails safely using Optional + Streams
        List<String> itEmails = staff.stream()
            .filter(s -> s.dept.equals("IT"))
            .map(s -> Optional.ofNullable(s.email).orElse("no-email@hcl.example.com"))
            .collect(Collectors.toList());
        System.out.println("IT Emails: " + itEmails);

        // Compute tenure in years using java.time.Period
        staff.forEach(s -> {
            int years = Period.between(s.joinDate, refDate).getYears();
            System.out.println(s.name + " (" + s.dept + ") -> Tenure: " + years + " year(s)");
        });
    }
}
