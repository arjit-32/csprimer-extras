package class12_modern_patterns_and_sequenced_collections.s1_pattern_matching_switch;

/**
 * PatternMatchingSwitchDemo — type patterns, 'when' guards, null handling, and sealed exhaustiveness.
 */
public class PatternMatchingSwitchDemo {

    sealed interface Notification permits Email, Sms, Push {}
    record Email(String address, String subject) implements Notification {}
    record Sms(String phone, String text) implements Notification {}
    record Push(String deviceId, String title) implements Notification {}

    static String describe(Object obj) {
        return switch (obj) {
            case null       -> "null";
            case Integer i  -> "Integer: " + i;
            case Double d   -> String.format("Double: %.2f", d);
            case String s when s.isBlank() -> "Blank string";
            case String s   -> "String: " + s;
            default         -> "Other: " + obj.getClass().getSimpleName();
        };
    }

    static String grade(Object score) {
        return switch (score) {
            case Integer i when i >= 90 -> "A";
            case Integer i when i >= 50 -> "Pass";
            case Integer i              -> "Fail";
            case String s when s.equalsIgnoreCase("absent") -> "Absent";
            case null, default -> "Invalid";
        };
    }

    // Sealed hierarchy: compiler verifies all subtypes are covered — no 'default' needed
    static String dispatch(Notification n) {
        return switch (n) {
            case Email e -> "[EMAIL] " + e.address() + ": " + e.subject();
            case Sms s   -> "[SMS] " + s.phone() + ": " + s.text();
            case Push p  -> "[PUSH] " + p.deviceId() + ": " + p.title();
        };
    }

    public static void main(String[] args) {
        System.out.println("=== Type Patterns & Null ===");
        for (Object v : new Object[]{42, 3.14159, "  ", "Java 21", null}) {
            System.out.println(describe(v));
        }

        System.out.println("\n=== Guarded Patterns (when) ===");
        for (Object s : new Object[]{95, 62, 30, "ABSENT"}) {
            System.out.println(s + " -> " + grade(s));
        }

        System.out.println("\n=== Sealed Exhaustive Switch ===");
        System.out.println(dispatch(new Email("user@example.com", "Welcome")));
        System.out.println(dispatch(new Sms("+91-9876543210", "OTP: 1234")));
        System.out.println(dispatch(new Push("dev-1", "New message")));
    }
}
