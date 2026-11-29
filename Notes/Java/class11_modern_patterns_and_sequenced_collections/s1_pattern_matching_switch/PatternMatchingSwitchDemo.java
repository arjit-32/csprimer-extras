package class11_modern_patterns_and_sequenced_collections.s1_pattern_matching_switch;

/**
 * PatternMatchingSwitchDemo — Modern Java 21+ Pattern Matching for switch.
 *
 * Demonstrates:
 * 1. Type patterns in switch expressions (no manual casting).
 * 2. Guarded patterns with the 'when' clause.
 * 3. Explicit null handling in switch.
 * 4. Exhaustiveness checking with sealed interface hierarchies.
 */
public class PatternMatchingSwitchDemo {

    // Sealed hierarchy for exhaustiveness demonstration
    sealed interface Notification permits EmailNotification, SmsNotification, PushNotification {}

    record EmailNotification(String address, String subject, String body) implements Notification {}
    record SmsNotification(String phoneNumber, String message) implements Notification {}
    record PushNotification(String deviceToken, String title, int badgeCount) implements Notification {}

    public static void main(String[] args) {
        System.out.println("=== 1. Type Patterns in Switch Expressions ===");
        Object[] values = { 42, 3.14159, "Modern Java 21", true, new int[]{1, 2, 3} };
        for (Object val : values) {
            System.out.println(describeType(val));
        }

        System.out.println("\n=== 2. Guarded Patterns with 'when' ===");
        Object[] scores = { 95, 78, 42, -5, "ABSENT", "INVALID" };
        for (Object score : scores) {
            System.out.printf("Score [%s] -> Evaluation: %s%n", score, evaluateScore(score));
        }

        System.out.println("\n=== 3. Explicit Null Handling in Switch ===");
        testNullSafety("Hello World");
        testNullSafety(null);

        System.out.println("\n=== 4. Exhaustive Sealed Hierarchy Dispatch ===");
        Notification n1 = new EmailNotification("user@domain.com", "Welcome", "Thanks for joining!");
        Notification n2 = new SmsNotification("+91-9876543210", "Your OTP is 948215");
        Notification n3 = new PushNotification("tok_xyz123", "New Message", 3);

        dispatchNotification(n1);
        dispatchNotification(n2);
        dispatchNotification(n3);
    }

    /**
     * Demonstrates type patterns: matches the runtime type and binds
     * it directly to a local variable with zero manual casting.
     */
    static String describeType(Object obj) {
        return switch (obj) {
            case Integer i -> "Integer with square = " + (i * i);
            case Double d  -> String.format("Double rounded = %.2f", d);
            case Boolean b -> "Boolean flag: " + b;
            case String s  -> "String of length " + s.length() + ": \"" + s + "\"";
            case boolean[] ba -> "boolean array of length " + ba.length;
            case int[] ia     -> "int array with first element = " + (ia.length > 0 ? ia[0] : "empty");
            case null         -> "Received null reference";
            default           -> "Unknown type: " + obj.getClass().getSimpleName();
        };
    }

    /**
     * Demonstrates guarded patterns: 'when' checks conditions inline.
     * Note dominance rule: guarded conditions must precede unguarded fallback of the same type.
     */
    static String evaluateScore(Object input) {
        return switch (input) {
            case Integer score when score < 0 || score > 100 -> "Out of range (must be 0-100)";
            case Integer score when score >= 90              -> "Grade A (Honors)";
            case Integer score when score >= 75              -> "Grade B (Merit)";
            case Integer score when score >= 50              -> "Grade C (Pass)";
            case Integer score                               -> "Grade F (Fail)";
            case String s when s.equalsIgnoreCase("absent")  -> "Candidate was absent";
            case String s                                    -> "Unrecognized text entry: " + s;
            case null                                        -> "No score recorded (null)";
            default                                          -> "Invalid data type for score";
        };
    }

    /**
     * Demonstrates explicit null case in switch statement.
     * In Java < 21, switch(val) on a null reference unconditionally threw NullPointerException.
     */
    static void testNullSafety(String text) {
        switch (text) {
            case null -> System.out.println("Handled null safely without throwing NullPointerException!");
            case String s when s.isBlank() -> System.out.println("String is blank or whitespace.");
            case String s -> System.out.println("Processed valid string: " + s.toUpperCase());
        }
    }

    /**
     * Demonstrates exhaustive pattern matching on a sealed hierarchy.
     * NOTICE: No 'default' branch is required! The Java compiler verifies
     * that all 3 permitted types (EmailNotification, SmsNotification, PushNotification)
     * are handled.
     */
    static void dispatchNotification(Notification notification) {
        String logMessage = switch (notification) {
            case EmailNotification email -> 
                "[EMAIL] Sending to " + email.address() + " | Subject: " + email.subject();
            case SmsNotification sms -> 
                "[SMS] Sending to " + sms.phoneNumber() + " | Text: " + sms.message();
            case PushNotification push -> 
                "[PUSH] Dispatching to device " + push.deviceToken() + " | Badge count: " + push.badgeCount();
        };
        System.out.println(logMessage);
    }
}
