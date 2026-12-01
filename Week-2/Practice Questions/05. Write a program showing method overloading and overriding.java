
// Parent class
class Animal {

    // Method for overriding
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class
class Dog extends Animal {

    // Method Overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Main class
public class MethodDemo {

    // Method Overloading: Same method name, different parameters
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        MethodDemo obj = new MethodDemo();

        // Method Overloading
        System.out.println("Method Overloading:");
        System.out.println("Addition of 2 numbers: " + obj.add(10, 20));
        System.out.println("Addition of 3 numbers: " + obj.add(10, 20, 30));
        System.out.println("Addition of decimal numbers: " + obj.add(10.5, 20.5));

        // Method Overriding
        System.out.println("\nMethod Overriding:");

        Animal animal = new Dog();
        animal.sound();
    }
}

OUTPUT
---------
Method Overloading:
Addition of 2 numbers: 30
Addition of 3 numbers: 60
Addition of decimal numbers: 31.0

Method Overriding:
Dog barks
