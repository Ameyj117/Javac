import java.util.Scanner;

public class problem3 {

    static Scanner sc = new Scanner(System.in);

    static String[] subjects = {
        "Java",
        "DBMS",
        "Web Technology",
        "Computer Networks",
        "Software Testing"
    };

    // Method to calculate total marks
    static int calculateTotal(int[] marks) {
        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }

        return total;
    }
    static double calculateAverage(int total) {
        return total / 5.0;
    }

    static boolean checkPass(int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }

        return true;
    }

    static String calculateGrade(double avg, boolean pass) {

        if (!pass) {
            return "F";
        }

        if (avg > 85) {
            return "A";
        } else if (avg > 70) {
            return "B";
        } else if (avg > 55) {
            return "C";
        } else {
            return "D";
        }
    }

    static void findHighestLowest(int[] marks) {

        int highest = marks[0];
        int lowest = marks[0];

        int highIndex = 0;
        int lowIndex = 0;

        for (int i = 1; i < marks.length; i++) {

            if (marks[i] > highest) {
                highest = marks[i];
                highIndex = i;
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowIndex = i;
            }
        }

        System.out.println("\nHighest Marks: " + highest
                + " (" + subjects[highIndex] + ")");

        System.out.println("Lowest Marks: " + lowest
                + " (" + subjects[lowIndex] + ")");
    }

    public static void main(String[] args) {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int[] marks = new int[5];

        // Input marks with validation
        for (int i = 0; i < marks.length; i++) {

            do {
                System.out.print("Enter marks for "
                        + subjects[i] + " (0-100): ");

                marks[i] = sc.nextInt();

                if (marks[i] < 0 || marks[i] > 100) {
                    System.out.println(
                        "Invalid marks! Enter between 0 and 100."
                    );
                }

            } while (marks[i] < 0 || marks[i] > 100);
        }
        int total = calculateTotal(marks);

        double avg = calculateAverage(total);

        boolean pass = checkPass(marks);

        String grade = calculateGrade(avg, pass);

        System.out.println("Student Name: " + name);

        System.out.println("Total Marks: " + total + "/500");

        System.out.printf("Average: %.2f%n", avg);

        System.out.println("Status: " + (pass ? "PASS" : "FAIL"));

        System.out.println("Grade: " + grade);

        findHighestLowest(marks);

        sc.close();
    }
}
