package class01_syntax_basics_control_flow.s12_strings;

import java.util.Arrays;

/**
 * StringBasicsDemo — Complete demonstration of String operations, immutability,
 * comparison (== vs .equals), slicing, and essential utility methods.
 */
public class StringBasicsDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. String Immutability Demo ===");
        String original = "Java Programming";
        String modified = original.toUpperCase();

        System.out.println("Original string (unchanged): " + original);
        System.out.println("Modified string (new copy) : " + modified);

        System.out.println("\n=== 2. The == vs .equals() Comparison Trap ===");
        String literal1 = "BelCorp";
        String literal2 = "BelCorp";
        String heapString = new String("BelCorp");

        System.out.println("literal1 == literal2     : " + (literal1 == literal2));     // true (same SCP memory address)
        System.out.println("literal1 == heapString   : " + (literal1 == heapString));   // FALSE! (different memory addresses)
        System.out.println("literal1.equals(heapString): " + literal1.equals(heapString)); // TRUE! (same characters)

        // Case-insensitive comparison
        System.out.println("'belcorp'.equalsIgnoreCase(literal1): " + "belcorp".equalsIgnoreCase(literal1));

        System.out.println("\n=== 3. Slicing with substring() ===");
        String message = "Learn Java with Antigravity";
        System.out.println("Full message: \"" + message + "\"");
        System.out.println("substring(6)       : \"" + message.substring(6) + "\"");       // "Java with Antigravity"
        System.out.println("substring(6, 10)   : \"" + message.substring(6, 10) + "\"");   // "Java" (endIndex is exclusive)

        System.out.println("\n=== 4. Searching & Inspecting ===");
        System.out.println("Length of message  : " + message.length());
        System.out.println("charAt(0) (first)  : " + message.charAt(0));
        System.out.println("charAt(last)       : " + message.charAt(message.length() - 1));
        System.out.println("contains('Java')   : " + message.contains("Java"));
        System.out.println("startsWith('Learn'): " + message.startsWith("Learn"));
        System.out.println("indexOf('Java')    : " + message.indexOf("Java"));

        System.out.println("\n=== 5. Cleaning, Trimming & Blank Checking ===");
        String rawInput = "   user@domain.com   \n";
        String cleaned = rawInput.strip(); // Modern Java 11+ strip (handles Unicode whitespace)
        System.out.printf("Raw input length: %d -> Cleaned: \"%s\" (Length: %d)%n", 
            rawInput.length(), cleaned, cleaned.length());

        System.out.println("\"\".isEmpty()      : " + "".isEmpty());        // true
        System.out.println("\"   \".isBlank()   : " + "   ".isBlank());     // true (Java 11+)
        System.out.println("\"   \".isEmpty()   : " + "   ".isEmpty());     // false (has length 3)

        System.out.println("\n=== 6. Splitting, Replacing & Joining ===");
        String csvData = "Alice,Engineering,Bengaluru,95000";
        String[] fields = csvData.split(",");
        System.out.println("Split CSV into array: " + Arrays.toString(fields));

        String joined = String.join(" | ", fields);
        System.out.println("Joined back with delimiter: " + joined);

        String replaced = csvData.replace(",", " - ");
        System.out.println("Replaced commas: " + replaced);

        System.out.println("\n=== 7. String.format() ===");
        String report = String.format("Employee: %s | Role: %s | Salary: $%,.2f", 
            fields[0], fields[1], Double.parseDouble(fields[3]));
        System.out.println(report);
    }
}
