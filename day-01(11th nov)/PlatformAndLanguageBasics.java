
public class PlatformAndLanguageBasics {
    public static final double PI = 3.14159; // Constant

    public static void main(String[] args) {
        // Primitive data types
        byte age = 22;
        short year = 2026;
        int employeeId = 101;
        long population = 1_400_000_000L;
        float rating = 4.5f;
        double salary = 55000.75;
        char grade = 'A';
        boolean isActive = true;

        // Implicit (widening) & explicit (narrowing) type casting
        double widenedId = employeeId;
        int roundedSalary = (int) salary;

        // Operators
        double bonus = salary * 0.10;
        double totalPay = salary + bonus;
        boolean eligible = isActive && salary > 40000;

        // Arrays
        int[] scores = {85, 90, 78, 92, 88};

        System.out.println("Employee ID: " + employeeId + ", Age: " + age + ", Year: " + year);
        System.out.println("Population: " + population + ", Rating: " + rating + ", Grade: " + grade);
        System.out.println("Widened ID: " + widenedId + ", Rounded Salary: " + roundedSalary);
        System.out.println("Total Pay: " + totalPay + ", Eligible: " + eligible);
        System.out.println("First Score: " + scores[0] + ", Array Length: " + scores.length);
    }
}
