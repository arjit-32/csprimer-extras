package class10_io_nio2_and_datetime.s5_annotations_and_reflection;

import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * AnnotationsReflectionDemo — Demonstrates custom runtime annotations,
 * reflective method discovery, invocation, and private field inspection.
 */
public class AnnotationsReflectionDemo {

    // 1. Custom Runtime Annotation
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    public @interface TestMethod {
        String description() default "Standard unit test";
        boolean enabled() default true;
    }

    // 2. Target Component
    public static class PaymentService {
        private final String encryptionKey = "SEC-KEY-998877";

        @TestMethod(description = "Validates standard checkout logic", enabled = true)
        public void testCheckout() {
            System.out.println("  -> [TEST] Executing testCheckout successfully.");
        }

        @TestMethod(description = "Tests deprecated payment provider", enabled = false)
        public void testLegacyProvider() {
            System.out.println("  -> [TEST] This test should be skipped.");
        }

        public void unannotatedHelperMethod() {
            System.out.println("  -> Ordinary method without annotations.");
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Reflective Test Runner (Like JUnit) ===");
        Class<?> serviceClass = PaymentService.class;
        PaymentService instance = new PaymentService();

        int passed = 0;
        int skipped = 0;

        for (Method method : serviceClass.getDeclaredMethods()) {
            if (method.isAnnotationPresent(TestMethod.class)) {
                TestMethod testMeta = method.getAnnotation(TestMethod.class);
                System.out.printf("Discovered Test: '%s' | Description: \"%s\"%n", 
                    method.getName(), testMeta.description());

                if (testMeta.enabled()) {
                    method.invoke(instance); // Dynamic invocation via reflection!
                    passed++;
                } else {
                    System.out.println("  -> [SKIPPED] Test marked enabled=false.");
                    skipped++;
                }
            }
        }
        System.out.printf("Test Runner Summary: %d executed, %d skipped.%n", passed, skipped);

        System.out.println("\n=== 2. Inspecting Private Fields via Reflection ===");
        Field keyField = serviceClass.getDeclaredField("encryptionKey");

        // Suppress Java language access checking to read private field
        keyField.setAccessible(true);
        String extractedKey = (String) keyField.get(instance);

        System.out.println("Field Name     : " + keyField.getName());
        System.out.println("Field Type     : " + keyField.getType().getSimpleName());
        System.out.println("Extracted Value: " + extractedKey);
    }
}
