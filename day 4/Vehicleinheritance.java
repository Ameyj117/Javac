class Vehicle {
    String brand;
    int speed;
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayVehicle() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {

    Car(String brand, int speed) {
        super(brand, speed);
    }
    void carDetails() {
        System.out.println("This is a Car");
        System.out.println("Number of wheels: 4");
    }
}

class Bike extends Vehicle {

    Bike(String brand, int speed) {
        super(brand, speed);
    }

    void bikeDetails() {
        System.out.println("This is a Bike");
        System.out.println("Number of wheels: 2");
    }
}

public class Vehicleinheritance {
    public static void main(String[] args) {

        Car c1 = new Car("BMW", 220);
        Bike b1 = new Bike("Yamaha", 120);

        System.out.println("--- Car Details ---");
        c1.displayVehicle();  
        c1.carDetails();      

        System.out.println("\n--- Bike Details ---");
        b1.displayVehicle(); 
        b1.bikeDetails();     
    }
}