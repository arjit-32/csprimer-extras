package class12_modern_patterns_and_sequenced_collections.s2_record_patterns;

/**
 * RecordPatternsDemo — unpacking record fields directly in instanceof and switch.
 */
public class RecordPatternsDemo {

    record Point(double x, double y) {}
    record ColoredPoint(Point point, String color) {}

    sealed interface Shape permits Circle, Rectangle {}
    record Circle(Point center, double radius) implements Shape {}
    record Rectangle(Point topLeft, Point bottomRight) implements Shape {}

    static double area(Shape shape) {
        return switch (shape) {
            case Circle(Point(var cx, var cy), var r) -> Math.PI * r * r;
            case Rectangle(Point(var x1, var y1), Point(var x2, var y2)) ->
                Math.abs(x2 - x1) * Math.abs(y2 - y1);
        };
    }

    static void inspectColoredPoint(Object obj) {
        if (obj instanceof ColoredPoint(Point(var x, var y), var color)) {
            System.out.printf("ColoredPoint %s at (%.1f, %.1f)%n", color, x, y);
        } else if (obj instanceof ColoredPoint(var pt, var color)) {
            System.out.println("ColoredPoint has null Point! color=" + color);
        } else {
            System.out.println("Null or not a ColoredPoint");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Basic & Nested Record Patterns ===");
        Object p = new Point(3, 4);
        if (p instanceof Point(var x, var y)) {
            System.out.println("Distance from origin: " + Math.hypot(x, y));
        }

        inspectColoredPoint(new ColoredPoint(new Point(1, 2), "Red"));
        inspectColoredPoint(new ColoredPoint(null, "Green"));
        inspectColoredPoint(null);

        System.out.println("\n=== 2. Record Patterns in switch ===");
        Shape c = new Circle(new Point(0, 0), 5);
        Shape r = new Rectangle(new Point(0, 10), new Point(4, 0));
        System.out.printf("Circle area    : %.2f%n", area(c));
        System.out.printf("Rectangle area : %.2f%n", area(r));
    }
}
