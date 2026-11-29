package class08_lambdas_and_streams_api.s4_optional_type;

import java.util.Optional;

/**
 * OptionalDemo — Demonstrates safe creation, fallback defaults,
 * lazy computation, and monadic map/filter transformations with Optional.
 */
public class OptionalDemo {

    record Address(String city, String zipCode) {}
    record UserProfile(String id, String username, Address address) {}

    public static void main(String[] args) {
        System.out.println("=== 1. Safe Creation & Fallback Defaults ===");
        Optional<String> presentOpt = Optional.ofNullable("Arjit");
        Optional<String> missingOpt = Optional.ofNullable(null);

        // orElse: static fallback
        System.out.println("Present value : " + presentOpt.orElse("Guest"));
        System.out.println("Missing value : " + missingOpt.orElse("Guest"));

        // orElseGet: lazy supplier fallback
        String fallback = missingOpt.orElseGet(() -> {
            System.out.println("  [Lazy] Generating dynamic fallback UUID...");
            return "ANONYMOUS-" + System.currentTimeMillis();
        });
        System.out.println("Lazy result   : " + fallback);

        System.out.println("\n=== 2. ifPresentOrElse (Java 9) ===");
        presentOpt.ifPresentOrElse(
            name -> System.out.println("Welcome back, " + name + "!"),
            () -> System.out.println("User is not signed in.")
        );

        missingOpt.ifPresentOrElse(
            name -> System.out.println("Welcome back, " + name + "!"),
            () -> System.out.println("User is not signed in.")
        );

        System.out.println("\n=== 3. Deep Monadic Extraction without NullPointerExceptions ===");
        UserProfile userWithAddress = new UserProfile("USR-101", "dev_master", new Address("Bengaluru", "560100"));
        UserProfile userWithoutAddress = new UserProfile("USR-102", "guest_user", null);

        System.out.println("User 1 City: " + extractCity(userWithAddress));
        System.out.println("User 2 City: " + extractCity(userWithoutAddress));

        System.out.println("\n=== 4. orElseThrow for Domain Error Handling ===");
        try {
            String requiredVal = missingOpt.orElseThrow(() -> new IllegalStateException("Mandatory field missing!"));
            System.out.println("Value: " + requiredVal);
        } catch (IllegalStateException ex) {
            System.out.println("CAUGHT EXPECTED EXCEPTION: " + ex.getMessage());
        }
    }

    static String extractCity(UserProfile profile) {
        return Optional.ofNullable(profile)
                .map(UserProfile::address)
                .map(Address::city)
                .map(String::toUpperCase)
                .orElse("CITY NOT PROVIDED");
    }
}
