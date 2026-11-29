package class11_modern_patterns_and_sequenced_collections.s2_record_patterns;

/**
 * RecordPatternsDemo — Modern Java 21+ Record Patterns and Nested Deconstruction.
 *
 * Demonstrates:
 * 1. Basic record pattern matching in instanceof.
 * 2. Nested record patterns (deep structural deconstruction).
 * 3. Record patterns within switch expressions and 'when' guards.
 * 4. Component type inference with 'var'.
 * 5. Handling nullable nested structures safely.
 */
public class RecordPatternsDemo {

    // Domain Model: Geometry & Spatial Points
    record Point(double x, double y) {}
    record ColoredPoint(Point point, String color) {}
    record Rectangle(Point topLeft, Point bottomRight) {}
    record Circle(Point center, double radius) {}

    // Domain Model: E-Commerce Orders
    record Money(double amount, String currency) {}
    record Customer(String id, String name, String email) {}
    record ShippingAddress(String street, String city, String postalCode, String country) {}
    record Order(String orderId, Customer customer, ShippingAddress address, Money total) {}

    public static void main(String[] args) {
        System.out.println("=== 1. Basic Record Pattern in instanceof ===");
        Object shape1 = new Point(12.5, 45.0);
        demonstrateBasicPattern(shape1);

        System.out.println("\n=== 2. Nested Record Patterns ===");
        Object colored = new ColoredPoint(new Point(3.0, 4.0), "Crimson");
        demonstrateNestedPattern(colored);

        System.out.println("\n=== 3. Geometry Dispatch via Record Patterns in switch ===");
        Object[] geometries = {
            new Circle(new Point(0, 0), 5.0),
            new Rectangle(new Point(0, 10), new Point(10, 0)),
            new ColoredPoint(new Point(1, 1), "Blue"),
            "Invalid geometry object"
        };
        for (Object g : geometries) {
            System.out.println(describeGeometry(g));
        }

        System.out.println("\n=== 4. Deep Domain Deconstruction (E-Commerce Order) ===");
        Order order = new Order(
            "ORD-2026-9041",
            new Customer("CUST-101", "Arjit Sharma", "arjit@example.com"),
            new ShippingAddress("100 Tech Park Blvd", "Bengaluru", "560100", "India"),
            new Money(15499.00, "INR")
        );
        processOrder(order);

        System.out.println("\n=== 5. Null Safety with Record Deconstruction ===");
        demonstrateNullSafety(new ColoredPoint(null, "Green"));
        demonstrateNullSafety(null);
    }

    /**
     * Demonstrates basic record pattern matching with 'var'.
     */
    static void demonstrateBasicPattern(Object obj) {
        if (obj instanceof Point(var x, var y)) {
            System.out.printf("Matched Point! x = %.2f, y = %.2f%n", x, y);
            double distanceFromOrigin = Math.hypot(x, y);
            System.out.printf("Euclidean distance from (0,0): %.2f%n", distanceFromOrigin);
        }
    }

    /**
     * Demonstrates nested record pattern: pulls x, y and color directly
     * without needing to access intermediate objects.
     */
    static void demonstrateNestedPattern(Object obj) {
        if (obj instanceof ColoredPoint(Point(var x, var y), var color)) {
            System.out.printf("Matched Nested ColoredPoint: Color=%s at (%.1f, %.1f)%n", color, x, y);
        }
    }

    /**
     * Demonstrates record patterns combined with switch expressions.
     */
    static String describeGeometry(Object shape) {
        return switch (shape) {
            case Circle(Point(var cx, var cy), var r) when r <= 0 -> 
                String.format("Degenerate circle at (%.1f, %.1f) with non-positive radius %.2f", cx, cy, r);
            case Circle(Point(var cx, var cy), var r) -> 
                String.format("Circle centered at (%.1f, %.1f), Radius=%.2f, Area=%.2f", cx, cy, r, Math.PI * r * r);
            case Rectangle(Point(var x1, var y1), Point(var x2, var y2)) -> {
                double width = Math.abs(x2 - x1);
                double height = Math.abs(y2 - y1);
                yield String.format("Rectangle from (%.1f,%.1f) to (%.1f,%.1f), Area=%.2f", x1, y1, x2, y2, width * height);
            }
            case ColoredPoint(Point(var x, var y), var color) -> 
                String.format("Colored point [%s] at (%.1f, %.1f)", color, x, y);
            case null -> "Null geometry provided";
            default -> "Unrecognized object: " + shape;
        };
    }

    /**
     * Demonstrates deep pattern matching on real-world multi-layer domain records.
     */
    static void processOrder(Order order) {
        // Deeply unpack customer name, city, country, and total amount in a single pattern
        if (order instanceof Order(
                var orderId,
                Customer(var custId, var name, var email),
                ShippingAddress(var street, var city, var zip, var country),
                Money(var amount, var currency))) {

            System.out.println("Order Processing Ticket:");
            System.out.println("  Order ID : " + orderId);
            System.out.println("  Customer : " + name + " (" + email + ")");
            System.out.println("  Ship To  : " + street + ", " + city + " - " + zip + ", " + country);
            System.out.printf("  Total    : %.2f %s%n", amount, currency);
        }
    }

    /**
     * Demonstrates runtime behavior when components are null.
     */
    static void demonstrateNullSafety(Object obj) {
        // If obj is null, the pattern match fails cleanly (evaluates to false)
        // If obj is ColoredPoint with point == null, nested Point(...) fails cleanly
        if (obj instanceof ColoredPoint(Point(var x, var y), var color)) {
            System.out.printf("Both ColoredPoint and Point are present: (%f, %f) %s%n", x, y, color);
        } else if (obj instanceof ColoredPoint(var pt, var color)) {
            System.out.printf("ColoredPoint is present, but Point component is null! Color=%s%n", color);
        } else {
            System.out.println("Object is null or not a ColoredPoint.");
        }
    }
}
