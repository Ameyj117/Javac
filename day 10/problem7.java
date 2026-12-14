
import java.util.Scanner;

class InvalidPaymentException extends Exception {
    InvalidPaymentException(String message) {
        super(message);
    }
}

public class problem7 {

    static Scanner sc = new Scanner(System.in);

    static void validatePayment(double fee, double paid, double totalPaid)
            throws InvalidPaymentException {

        if (paid <= 0)
            throw new InvalidPaymentException("Payment must be greater than zero.");

        if (paid > fee - totalPaid)
            throw new InvalidPaymentException("Payment exceeds outstanding fee.");
    }

    static double calculatePayment(double totalPaid, double paid) {
        return totalPaid + paid;
    }

    static void displayReceipt(String id, String name, double fee,
                               double totalPaid) {

        double balance = fee - totalPaid;

        System.out.println("\nPAYMENT RECEIPT");
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Course Fee: " + fee);
        System.out.println("Total Paid: " + totalPaid);
        System.out.println("Remaining Balance: " + balance);

        if (balance == 0)
            System.out.println("Status: Paid");
        else if (totalPaid > 0)
            System.out.println("Status: Partially Paid");
        else
            System.out.println("Status: Pending");

        System.out.println("");
    }

    static double getNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());

                if (!Double.isFinite(value))
                    throw new NumberFormatException();

                if (value < 0)
                    throw new NumberFormatException();

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid non-negative number.");
            }
        }
    }

    public static void main(String[] args) {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double fee = getNumber("Enter Course Fee: ");

        while (fee <= 0) {
            System.out.println("Course fee must be greater than zero.");
            fee = getNumber("Enter Course Fee: ");
        }

        double totalPaid = 0;

        while (totalPaid < fee) {

            double paid = getNumber("Enter Payment Amount: ");

            try {
                validatePayment(fee, paid, totalPaid);

                totalPaid = calculatePayment(totalPaid, paid);

                System.out.println("Payment successful!");

                displayReceipt(id, name, fee, totalPaid);

            } catch (InvalidPaymentException e) {
                System.out.println("Payment Error: " + e.getMessage());
            }

            if (totalPaid < fee) {
                System.out.print("\nDo you want to pay another installment? (yes/no): ");
                String choice = sc.nextLine();

                if (!choice.equalsIgnoreCase("yes"))
                    break;
            }
        }

        if (totalPaid == 0) {
            System.out.println("\nStatus: Pending");
        }

        sc.close();
    }
}
