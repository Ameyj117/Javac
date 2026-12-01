import java.util.Scanner;

public class studentdetailsscanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter your roll number: ");
        int rollNumber = scanner.nextInt();
        System.out.print("Enter your marks: ");
        int marks = scanner.nextInt();}}