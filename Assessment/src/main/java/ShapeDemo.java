// Abstract class Shape
abstract class Shape {
    // Abstract methods to be implemented by subclasses
    public abstract double area();
    public abstract double perimeter();

    // Concrete method that can be used by all subclasses
    public void displayInfo() {
        System.out.println("This is a shape");
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

// Circle class extending Shape
class Circle extends Shape {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Implement area() for Circle
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    // Implement perimeter() for Circle (circumference)
    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    // Circle-specific method
    public double getRadius() {
        return radius;
    }
}

// Rectangle class extending Shape
class Rectangle extends Shape {
    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implement area() for Rectangle
    @Override
    public double area() {
        return length * width;
    }

    // Implement perimeter() for Rectangle
    @Override
    public double perimeter() {
        return 2 * (length + width);
    }

    // Rectangle-specific methods
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

// Main class to demonstrate the implementation
public class ShapeDemo {
    public static void main(String[] args) {
        // Create a Circle object
        Circle circle = new Circle(5.0);
        System.out.println("Circle with radius " + circle.getRadius() + ":");
        circle.displayInfo();
        System.out.println();

        // Create a Rectangle object
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        System.out.println("Rectangle with length " + rectangle.getLength() +
                " and width " + rectangle.getWidth() + ":");
        rectangle.displayInfo();
        System.out.println();

        // Demonstrate polymorphism
        Shape[] shapes = new Shape[2];
        shapes[0] = new Circle(3.5);
        shapes[1] = new Rectangle(5.0, 7.5);

        System.out.println("Demonstrating polymorphism:");
        for (Shape shape : shapes) {
            shape.displayInfo();
            System.out.println();
        }
    }
}