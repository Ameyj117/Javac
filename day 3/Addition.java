public class Addition {
    public static void main(String[] args) {

        int sum = 0;

        Arithmetic obj = new Arithmetic();

        sum = obj.addition(10, 20);

        System.out.println(sum);
    }
}

class Arithmetic {
    int multiply = 1;

    Arithmetic() {
        System.out.println("Inside default constructor");
    }

    Arithmetic(int a, int b) {
        System.out.println("Inside parameterized constructor");
    }

    int addition(int a, int b) {
        return a + b;
    }
}