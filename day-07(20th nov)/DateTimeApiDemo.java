import java.time.*;
import java.time.format.DateTimeFormatter;


public class DateTimeApiDemo {
    public static void main(String[] args) {
        LocalDate trainingStart = LocalDate.of(2026, Month.NOVEMBER, 11);
        LocalDate breakStart = LocalDate.of(2026, Month.NOVEMBER, 28);
        Period durationDays = Period.between(trainingStart, breakStart);
        System.out.println("Training Start: " + trainingStart + ", Break Start: " + breakStart);
        System.out.println("Span: " + durationDays.getDays() + " days");

        LocalTime sessionStart = LocalTime.of(9, 30);
        LocalTime sessionEnd = LocalTime.of(17, 30);
        Duration sessionLength = Duration.between(sessionStart, sessionEnd);
        System.out.println("Daily Session Hours: " + sessionLength.toHours());

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");
        System.out.println("Formatted LocalDateTime: " + now.format(fmt));

        ZonedDateTime istTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utcTime = istTime.withZoneSameInstant(ZoneId.of("UTC"));
        System.out.println("IST: " + istTime.toLocalTime() + " | UTC: " + utcTime.toLocalTime());
    }
}
