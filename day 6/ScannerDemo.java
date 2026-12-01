import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter full name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter percentage: ");
        double percentage = scanner.nextDouble();   
        System.out.println("Name" + name + ", Age: " + age + ", Percentage: " + percentage);
    }
}