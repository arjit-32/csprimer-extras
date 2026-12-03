package class02_jvm_architecture_and_exceptions.s9_exception_handling;

import java.io.FileReader;
import java.io.IOException;
import java.io.UncheckedIOException;

/**
 * CheckedExceptionDemo — the compiler forces you to decide: handle it, or declare it.
 *
 * Expected output:
 *   --- A. handle locally ---
 *   Could not open settings: missing-settings.txt (No such file or directory)
 *   --- B. declare with throws, caller decides ---
 *   Caller caught: missing-settings.txt (No such file or directory)
 *   --- C. wrap with cause (translate layers) ---
 *   ConfigLoadException: Cannot load app settings
 *     cause: java.io.FileNotFoundException: missing-settings.txt (No such file or directory)
 *   --- D. unchecked wrapper for lambdas/streams ---
 *   UncheckedIOException: java.io.FileNotFoundException: ...
 *   --- E. ClassNotFoundException is checked too ---
 *   Caught: com.shop.PaymentDriver
 *
 * (The "No such file or directory" wording is OS-specific; on Windows it is "The system cannot find the file specified".)
 */
public class CheckedExceptionDemo {

    /** A domain exception that wraps the low-level cause. */
    static class ConfigLoadException extends Exception {
        ConfigLoadException(String message, Throwable cause) {
            super(message, cause);       // keep the cause! otherwise the real reason is lost
        }
    }

    // A. Handle locally: this method is the right place to decide what "missing file" means.
    static void openSettingsOrIgnore(String path) {
        try (FileReader reader = new FileReader(path)) {
            System.out.println("Opened " + path);
        } catch (IOException e) {
            System.out.println("Could not open settings: " + e.getMessage());
        }
    }

    // B. Declare: this method cannot sensibly recover, so it tells callers it may fail.
    static void openSettings(String path) throws IOException {
        try (FileReader reader = new FileReader(path)) {
            System.out.println("Opened " + path);
        }
    }

    // C. Translate to a higher-level exception, preserving the cause.
    static void loadConfig(String path) throws ConfigLoadException {
        try {
            openSettings(path);
        } catch (IOException e) {
            throw new ConfigLoadException("Cannot load app settings", e);
        }
    }

    // D. Lambdas/streams can't throw checked exceptions -> wrap in an unchecked one.
    static void loadInsideLambda(String path) {
        Runnable r = () -> {
            try {
                openSettings(path);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        };
        r.run();
    }

    public static void main(String[] args) {
        String missing = "missing-settings.txt";

        System.out.println("--- A. handle locally ---");
        openSettingsOrIgnore(missing);

        System.out.println("--- B. declare with throws, caller decides ---");
        try {
            openSettings(missing);
        } catch (IOException e) {
            System.out.println("Caller caught: " + e.getMessage());
        }

        System.out.println("--- C. wrap with cause (translate layers) ---");
        try {
            loadConfig(missing);
        } catch (ConfigLoadException e) {
            System.out.println("ConfigLoadException: " + e.getMessage());
            System.out.println("  cause: " + e.getCause());
        }

        System.out.println("--- D. unchecked wrapper for lambdas/streams ---");
        try {
            loadInsideLambda(missing);
        } catch (UncheckedIOException e) {
            System.out.println("UncheckedIOException: " + e.getCause());
        }

        System.out.println("--- E. ClassNotFoundException is checked too ---");
        try {
            Class.forName("com.shop.PaymentDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
