public class Product {

    // Variables
    String name;
    double price;

    // 1. No-argument constructor
    Product() {

    }

    // 2. One-parameter constructor
    Product(String name) {
        this.name = name;
    }

    // 3. Two-parameter constructor
    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Display method
    void display() {
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {

        // Create objects using all three constructors
        Product p1 = new Product();
        Product p2 = new Product("zero");
        Product p3 = new Product("chai", 80);

        // Display details
        p1.display();
        p2.display();
        p3.display();
    }
}