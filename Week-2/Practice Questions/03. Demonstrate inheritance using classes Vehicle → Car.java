3. Demonstrate inheritance using classes Vehicle → Car.


// Parent class
class Vehicle {

    String brand;
    int speed;

    // Method
    void displayVehicle() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }

    void start() {
        System.out.println("Vehicle is starting...");
    }
}

// Child class
class Car extends Vehicle {

    int numberOfDoors;

    // Method
    void displayCar() {
        displayVehicle();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

// Main class
public class VehicleDemo {

    public static void main(String[] args) {

        // Creating Car object
        Car car = new Car();

        // Assigning parent class attributes
        car.brand = "BMW";
        car.speed = 180;

        // Assigning child class attribute
        car.numberOfDoors = 4;

        // Calling methods
        car.start();
        car.displayCar();
    }
}

OUTPUT
----------
Vehicle is starting...
Brand: BMW
Speed: 180 km/h
Number of Doors: 4
