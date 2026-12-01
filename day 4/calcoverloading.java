class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class calcoverloading {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Addition of two integers: " + c.add(10, 20));

        System.out.println("Addition of three integers: " + c.add(10, 20, 30));

        System.out.println("Addition of two double values: " + c.add(10.5, 20.5));
    }
}