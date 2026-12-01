
import java.util.Scanner;

// Interface
interface Shape {

    double area();

    double perimeter();
}

// Circle class
class Circle implements Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return 3.14 * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * 3.14 * radius;
    }
}

// Rectangle class
class Rectangle implements Shape {

    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }
}

// Main class
public class ShapeDemo {

    public static void main(String[] args) {

        Shape circle = new Circle(5);

        System.out.println("Circle Area: " + circle.area());
        System.out.println("Circle Perimeter: " + circle.perimeter());

        Shape rectangle = new Rectangle(10, 5);

        System.out.println("\nRectangle Area: " + rectangle.area());
        System.out.println("Rectangle Perimeter: " + rectangle.perimeter());
    }
}

OUTPUT
---------
Circle Area: 78.5
Circle Perimeter: 31.400000000000002

Rectangle Area: 50.0
Rectangle Perimeter: 30.0
