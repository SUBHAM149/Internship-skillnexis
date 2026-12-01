
// Parent class
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

// Child class 1
class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

// Child class 2
class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts with a self-start button");
    }
}

// Main class
public class Vehicle {

    public static void main(String[] args) {

        Car c1 = new Car();
        Bike b1 = new Bike();

        c1.start();
        b1.start();
    }
}



OUTPUT
----------
Car starts with a key
Bike starts with a self-start button
