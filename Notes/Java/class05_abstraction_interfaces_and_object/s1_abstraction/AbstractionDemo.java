package class05_abstraction_interfaces_and_object.s1_abstraction;

/**
 * AbstractionDemo — abstract class with shared state, concrete methods, and abstract methods.
 */
public class AbstractionDemo {

    static abstract class Shape {
        final String color;

        Shape(String color) {
            this.color = color;
        }

        abstract double area();   // no body — every subclass must implement

        void displayInfo() {      // concrete — inherited as-is
            System.out.printf("%s shape | area = %.2f%n", color, area());
        }
    }

    static class Circle extends Shape {
        private final double radius;

        Circle(String color, double radius) {
            super(color);
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private final double length, width;

        Rectangle(String color, double length, double width) {
            super(color);
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }
    }

    public static void main(String[] args) {
        // Shape s = new Shape("Red");   // Compile error: cannot instantiate abstract class

        Shape circle = new Circle("Red", 5);
        Shape rect = new Rectangle("Blue", 4, 6);

        circle.displayInfo();
        rect.displayInfo();
    }
}
