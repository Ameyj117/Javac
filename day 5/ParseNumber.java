
public class ParseNumber {
    public static void main(String[] args) {

        String input = "16";

        try {
            int number = Integer.parseInt(input);
            System.out.println("Parsed number: " + number);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + input);
        }

        finally {
            System.out.println("Parsing operation completed.");
        }
    }
}

