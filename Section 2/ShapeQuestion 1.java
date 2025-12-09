package session2;

// Abstract base class
abstract class Shape {
    // Abstract method to be implemented by subclasses
    public abstract double calculateArea();
}

// Concrete subclass: Circle
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Concrete subclass: Rectangle
class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}

// Testing polymorphism
public class ShapeQuestion {
    public static void main(String[] args) {

        Shape shape1 = new Circle(5);        // Polymorphism
        Shape shape2 = new Rectangle(4, 6);  // Polymorphism

        System.out.println("Area of Circle: " + shape1.calculateArea());
        System.out.println("Area of Rectangle: " + shape2.calculateArea());
    }
}

