
public class ControlFlowPractice {
    public static void main(String[] args) {
        int marks = 82;

        // if / else-if / else
        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 75) {
            System.out.println("Grade: A");
        } else if (marks >= 50) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: Fail");
        }

        // switch statement
        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }

        // for loop with continue & break
        System.out.print("Odd numbers under 10 (stopping at 7): ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;
            if (i > 7) break;
            System.out.print(i + " ");
        }
        System.out.println();

        // while loop
        int count = 3;
        while (count > 0) {
            System.out.println("Countdown: " + count);
            count--;
        }

        // enhanced for-each loop
        String[] modules = {"Basics", "Language", "Control Flow"};
        for (String module : modules) {
            System.out.println("Completed: " + module);
        }
    }
}
