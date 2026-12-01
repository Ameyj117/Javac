
import java.util.Scanner;

public class StudentValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rollNo, marks;

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();

        while (rollNo <= 0) {
            System.out.println("Invalid Roll Number! Enter a positive number.");
            System.out.print("Enter Roll Number: ");
            rollNo = sc.nextInt();
        }

        System.out.print("Enter Marks (0-100): ");
        marks = sc.nextInt();

        while (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks! Enter between 0 and 100.");
            System.out.print("Enter Marks: ");
            marks = sc.nextInt();
        }

        System.out.println("\nValid Details:");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);

        sc.close();
    }
}
