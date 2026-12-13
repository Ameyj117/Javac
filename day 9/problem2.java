import java.util.Scanner;

public class problem2 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter trainer name: ");
        String name = sc.nextLine().trim();

        while (name.isEmpty()) {
            System.out.print("Name cannot be empty ");
            name = sc.nextLine().trim();
        }

        double baseSalary;
        do {
            System.out.print("Enter base salary: ");
            baseSalary = sc.nextDouble();

            if (baseSalary < 0) {
                System.out.println("Base salary cannot be negative.");
            }
        } while (baseSalary < 0);

        int workingDays;
        do {
            System.out.print("Enter working days: ");
            workingDays = sc.nextInt();

            if (workingDays <= 1 || workingDays > 31) {
                System.out.println("Working days must be between 1 and 31.");
            }
        } while (workingDays <= 1 || workingDays > 31);

        int presentDays;
        do {
            System.out.print("Enter present days: ");
            presentDays = sc.nextInt();

            if (presentDays < 0 || presentDays > workingDays) {
                System.out.println("Invalid present days.");
            }
        } while (presentDays < 0 || presentDays > workingDays);

        int paidLeaves;
        do {
            System.out.print("Enter approved paid leaves: ");
            paidLeaves = sc.nextInt();

            if (paidLeaves < 0 || presentDays + paidLeaves > workingDays) {
                System.out.println("Invalid paid leaves.");
            }
        } while (paidLeaves < 0 || presentDays + paidLeaves > workingDays);

        int payableDays = presentDays + paidLeaves;

        double dailyRate = baseSalary / workingDays;

        double attendancePercentage =
                (payableDays * 100.0) / workingDays;

        double grossPayable = dailyRate * payableDays;

        double penalty = 0;

        if (attendancePercentage < 75) {
            penalty = baseSalary * 0.02;
        }

        double finalPayable = Math.max(0, grossPayable - penalty);

        System.out.println("Trainer Name: " + name);

        System.out.printf("Daily Rate: Rs. %.2f%n", dailyRate);

        System.out.println("Payable Days: " + payableDays);

        System.out.printf("Attendance Percentage: %.2f%%%n",
                attendancePercentage);

        System.out.printf("Gross Payable: Rs. %.2f%n",
                grossPayable);

        System.out.printf("Attendance Penalty: Rs. %.2f%n",
                penalty);

        System.out.printf("Final Payable: Rs. %.2f%n",finalPayable);


        sc.close();
    }
}


