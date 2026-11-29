package class01_syntax_basics_control_flow.s14_console_scanner_input;

import java.util.Scanner;

/**
 * ScannerInputDemo — Demonstrates reading user input from console,
 * validating input, and solving the infamous nextInt() leftover newline trap.
 */
public class ScannerInputDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Simulating Input Stream with Scanner ===");
        // We simulate keyboard input using a multi-line string stream
        String simulatedInput = """
                42
                Bel Software Engineer
                98.5
                """;

        Scanner scanner = new Scanner(simulatedInput);

        // Step 1: Read integer
        int age = scanner.nextInt();
        System.out.println("Read age: " + age);

        // Step 2: CONSUME LEFTOVER NEWLINE!
        scanner.nextLine();

        // Step 3: Read full line
        String role = scanner.nextLine();
        System.out.println("Read role: " + role);

        // Step 4: Read double
        double score = scanner.nextDouble();
        System.out.println("Read score: " + score);

        scanner.close();

        System.out.println("\n=== 2. Safe Parsing Technique (Best Practice) ===");
        String rawNumber = "  1250  ";
        int parsedNumber = Integer.parseInt(rawNumber.trim());
        System.out.println("Parsed cleanly from string: " + (parsedNumber * 2));
    }
}
