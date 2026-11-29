
class Rectanglemethods {
    int length;
    int breadth;
    void calculateArea() {
        int area = length * breadth;
        System.out.println("Area: " + area);
    }

    void calculatePerimeter() {
        int perimeter = 2 * (length + breadth);
        System.out.println("Perimeter: " + perimeter);
    }
}

public class RectangleMain {
    public static void main(String[] args) {

        Rectanglemethods r1 = new Rectanglemethods();
        r1.length = 100;
        r1.breadth = 5;

        Rectanglemethods r2 = new Rectanglemethods();
        r2.length = 20;
        r2.breadth = 10;

        System.out.println("Rectangle 1:");
        r1.calculateArea();
        r1.calculatePerimeter();

        System.out.println("-------------------");

        System.out.println("Rectangle 2:");
        r2.calculateArea();
        r2.calculatePerimeter();
    }
}
