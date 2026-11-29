package class04_inheritance_and_polymorphism.e_nested_and_inner_classes;

/**
 * NestedClassesDemo — Demonstrates static nested classes, member inner classes,
 * local inner classes, and anonymous inner classes.
 */
public class NestedClassesDemo {

    private final String outerSecret = "OuterScopeSecretKey";

    // 1. Static Nested Class
    public static class StaticNestedHelper {
        public void display() {
            // Cannot access 'outerSecret' directly because there is no outer instance!
            System.out.println("[StaticNestedHelper] Operates independently of outer instance.");
        }
    }

    // 2. Member Inner Class (non-static)
    public class MemberInnerEngine {
        public void revealOuterSecret() {
            // Directly accesses outer instance private fields!
            System.out.println("[MemberInnerEngine] Accessing outer secret: " + outerSecret);
        }
    }

    // 3. Local Inner Class inside a method
    public void processPayment(double amount) {
        final double feeRate = 0.02;

        class FeeCalculator {
            double calculateTotal() {
                return amount + (amount * feeRate);
            }
        }

        FeeCalculator calc = new FeeCalculator();
        System.out.printf("[LocalInnerClass] Total charged with fees: $%.2f%n", calc.calculateTotal());
    }

    // Functional interface for anonymous class demo
    interface TaskCallback {
        void onComplete(String status);
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Static Nested Class ===");
        StaticNestedHelper staticHelper = new StaticNestedHelper();
        staticHelper.display();

        System.out.println("\n=== 2. Member Inner Class ===");
        NestedClassesDemo outer = new NestedClassesDemo();
        // Inner class requires an outer instance
        MemberInnerEngine engine = outer.new MemberInnerEngine();
        engine.revealOuterSecret();

        System.out.println("\n=== 3. Local Inner Class ===");
        outer.processPayment(500.00);

        System.out.println("\n=== 4. Anonymous Inner Class ===");
        TaskCallback callback = new TaskCallback() {
            @Override
            public void onComplete(String status) {
                System.out.println("[AnonymousInnerClass] Callback fired with status: " + status);
            }
        };
        callback.onComplete("SUCCESS");
    }
}
