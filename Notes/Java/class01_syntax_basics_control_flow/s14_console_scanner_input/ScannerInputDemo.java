package class01_syntax_basics_control_flow.s14_console_scanner_input;

import java.util.Scanner;

/**
 * ScannerInputDemo — the newline trap, token vs line reading, and validating input.
 * Input is simulated with a String so the demo runs without a keyboard.
 */
public class ScannerInputDemo {

    public static void main(String[] args) {

        System.out.println("=== 1. The newline trap ===");
        try (Scanner in = new Scanner("25\nAsha\n")) {
            int age = in.nextInt();
            String leftover = in.nextLine();                  // consumes only the "\n" after 25
            String name = in.nextLine();
            System.out.println("age=" + age + ", leftover=[" + leftover + "], name=" + name);  // age=25, leftover=[], name=Asha
        }

        System.out.println("\n=== 2. Line-based reading avoids it ===");
        try (Scanner in = new Scanner("25\nAsha Rao\n98.5\n")) {
            int age = Integer.parseInt(in.nextLine().trim());
            String name = in.nextLine();                      // full line, spaces preserved
            double score = Double.parseDouble(in.nextLine().trim());
            System.out.println(age + " | " + name + " | " + score);    // 25 | Asha Rao | 98.5
        }

        System.out.println("\n=== 3. next() reads a token, nextLine() a line ===");
        try (Scanner in = new Scanner("Asha Rao\n")) {
            System.out.println("next() -> " + in.next());              // Asha
            System.out.println("nextLine() -> [" + in.nextLine() + "]"); // [ Rao]
        }

        System.out.println("\n=== 4. Validate with hasNextInt ===");
        try (Scanner in = new Scanner("abc\n-\n42\n")) {
            while (!in.hasNextInt()) {
                System.out.println("rejected: " + in.next());      // must consume the bad token or we'd loop forever
            }
            System.out.println("accepted: " + in.nextInt());       // 42
        }

        System.out.println("\n=== 5. Parse-and-catch version ===");
        for (String line : new String[] {" 1250 ", "12x"}) {
            try {
                System.out.println("parsed: " + Integer.parseInt(line.trim()) * 2);   // 2500
            } catch (NumberFormatException e) {
                System.out.println("not a number: '" + line.trim() + "'");
            }
        }

        // For real console input you would use:  Scanner console = new Scanner(System.in);
        // and NOT close it until the program ends (closing it closes System.in).
    }
}
