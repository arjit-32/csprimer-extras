package class01_syntax_basics_control_flow.s12_strings;

import java.util.Arrays;

/**
 * StringBasicsDemo — immutability, the pool, ==/equals, constant folding, common methods.
 */
public class StringBasicsDemo {

    public static void main(String[] args) {

        System.out.println("=== 1. Immutability ===");
        String original = "Java Programming";
        original.toUpperCase();                                  // result thrown away
        System.out.println("still: " + original);                // Java Programming
        original = original.toUpperCase();
        System.out.println("rebound: " + original);              // JAVA PROGRAMMING

        System.out.println("\n=== 2. The pool: == vs equals ===");
        String a = "hello";
        String b = "hello";
        String c = new String("hello");
        System.out.println("a == b          : " + (a == b));                // true  (pooled)
        System.out.println("a == c          : " + (a == c));                // false (new object)
        System.out.println("a.equals(c)     : " + a.equals(c));             // true
        System.out.println("a == c.intern() : " + (a == c.intern()));       // true

        System.out.println("\n=== 3. Constant folding ===");
        String folded = "hel" + "lo";
        String part = "hel";
        String runtime = part + "lo";
        final String constPart = "hel";
        String folded2 = constPart + "lo";
        System.out.println("\"hel\"+\"lo\" == \"hello\"      : " + (folded == "hello"));    // true
        System.out.println("part + \"lo\" == \"hello\"      : " + (runtime == "hello"));    // false
        System.out.println("final part + \"lo\" == \"hello\": " + (folded2 == "hello"));    // true

        System.out.println("\n=== 4. Null-safe comparison ===");
        String input = null;
        System.out.println("\"ADMIN\".equals(null): " + "ADMIN".equals(input));    // false
        try {
            input.equals("ADMIN");
        } catch (NullPointerException e) {
            System.out.println("input.equals(...) -> NullPointerException");
        }

        System.out.println("\n=== 5. Slicing and searching ===");
        String message = "Learn Java with Examples";
        System.out.println(message.substring(6));                      // Java with Examples
        System.out.println(message.substring(6, 10));                  // Java  (end exclusive)
        System.out.println(message.indexOf("Java") + " " + message.indexOf("Rust"));   // 6 -1
        System.out.println(message.contains("with") + " " + message.charAt(0));        // true L

        System.out.println("\n=== 6. Cleaning ===");
        String raw = "   user@domain.com   \n";
        System.out.println("[" + raw.strip() + "] " + "   ".isBlank() + " " + "   ".isEmpty());   // true false

        System.out.println("\n=== 7. split takes a regex ===");
        System.out.println(Arrays.toString("Alice,Eng,Pune".split(",")));      // [Alice, Eng, Pune]
        System.out.println("a.b".split(".").length);                           // 0  ('.' matches every char)
        System.out.println(Arrays.toString("a.b".split("\\.")));               // [a, b]

        System.out.println("\n=== 8. UTF-16: length counts code units ===");
        String emoji = "\uD83D\uDE00";   // one emoji = two UTF-16 chars
        System.out.println(emoji.length() + " chars, " + emoji.codePointCount(0, emoji.length()) + " code point");  // 2, 1

        System.out.println("\n=== 9. Formatting and text blocks ===");
        System.out.println(String.format("%s earned %,d XP (%.1f%%)", "Asha", 12500, 87.456)); // Asha earned 12,500 XP (87.5%)
        String json = """
                {"name": "Asha", "xp": 120}
                """;
        System.out.print(json);                                                // {"name": "Asha", "xp": 120}

        System.out.println("\n=== 10. switch on a string ===");
        String cmd = new String("stop");                  // not pooled, yet switch still matches (uses equals)
        switch (cmd) {
            case "start" -> System.out.println("starting");
            case "stop"  -> System.out.println("stopping");                    // stopping
            default      -> System.out.println("unknown");
        }
    }
}
