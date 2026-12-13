
import java.util.Scanner;

public class problem1 {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String args[]) {

        String name = readNonEmptyString("Enter your full name: ");

        boolean earlybird = readBooleann(
            "Are you an early bird? (yes or no): "
        );

        boolean ticketCategory = readBoolean(
            "Enter your ticket category (Student or Professional): "
        );

        int seatcount = readInt(
            "Enter number of seats: ", 1, 20
        );

        int studentprice = 1200;
        int professionalprice = 2000;

        String category;
        int ticketPrice;

        if (ticketCategory) {
            category = "Student";
            ticketPrice = studentprice;
        } else {
            category = "Professional";
            ticketPrice = professionalprice;
        }

        // Calculate subtotal
        double subtotal = ticketPrice * seatcount;

        double earlyDiscount = 0;

        if (earlybird) {
            earlyDiscount = subtotal * 0.10;
        }

        double afterEarlyDiscount = subtotal - earlyDiscount;

        double groupDiscount = 0;

        if (seatcount >= 5) {
            groupDiscount = afterEarlyDiscount * 0.05;
        }

        double taxableAmount = afterEarlyDiscount - groupDiscount;

        // GST calculation
        double gst = taxableAmount * 0.18;

        double finalAmount = taxableAmount + gst;


        System.out.println("Participant Name : " + name);
        System.out.println("Category         : " + category);
        System.out.println("Number of Seats  : " + seatcount);

        System.out.printf("Subtotal         : Rs. %.2f%n", subtotal);
        System.out.printf("Early Bird (10%%) : Rs. %.2f%n", earlyDiscount);
        System.out.printf("Group Discount   : Rs. %.2f%n", groupDiscount);
        System.out.printf("Taxable Amount   : Rs. %.2f%n", taxableAmount);
        System.out.printf("GST (18%%)        : Rs. %.2f%n", gst);
        System.out.printf("Final Payable    : Rs. %.2f%n", finalAmount);
    }

    private static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Name cannot be empty!");
        }
    }

    private static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                int value = Integer.parseInt(input);

                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println(
                        "Enter a number between " + min + " and " + max
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid integer! Enter a valid number.");
            }
        }
    }

    private static boolean readBoolean(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("Student")) {
                return true;
            }

            if (input.equalsIgnoreCase("Professional")) {
                return false;
            }

            System.out.println(
                "Invalid input! Type Student or Professional."
            );
        }
    }

    private static boolean readBooleann(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("yes")) {
                return true;
            }

            if (input.equalsIgnoreCase("no")) {
                return false;
            }

            System.out.println("Invalid input! Type yes or no.");
        }
    }
}
