
class Rectangle {
    int length, breadth;

    // Default constructor
    Rectangle() {
        length = 10;
        breadth = 5;
    }

    // Parameterized constructor with one argument
    Rectangle(int side) {
        length = side;
        breadth = side;
    }

    // Parameterized constructor with two arguments
    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }

    void area() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area of Rectangle: " + (length * breadth));
        System.out.println("--------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5);
        Rectangle r3 = new Rectangle(10, 20);

        r1.area();
        r2.area();
        r3.area();
    }
}
