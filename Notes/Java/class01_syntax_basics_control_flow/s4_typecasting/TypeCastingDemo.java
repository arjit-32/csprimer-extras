package class01_syntax_basics_control_flow.s4_typecasting;

/**
 * TypeCastingDemo — widening, narrowing, and the traps that don't warn you.
 */
public class TypeCastingDemo {

    public static void main(String[] args) {

        System.out.println("--- Widening (automatic) ---");
        int   intValue    = 15;
        long  longValue   = intValue;
        double doubleValue = longValue;
        System.out.println(intValue + " -> " + longValue + " -> " + doubleValue); // 15 -> 15 -> 15.0

        // Widening can still lose precision
        int big = 16_777_217;                // 2^24 + 1
        float asFloat = big;
        System.out.println("int " + big + " as float = " + (int) asFloat);   // 16777216

        System.out.println("\n--- Narrowing (manual) ---");
        double price = 99.95;
        System.out.println("(int) 99.95        = " + (int) price);               // 99, truncates
        System.out.println("Math.round(99.95)  = " + Math.round(price));         // 100
        System.out.println("(int) -2.7         = " + (int) -2.7);                // -2 (toward zero)

        System.out.println("\n--- Overflow on narrowing ---");
        System.out.println("(byte) 200         = " + (byte) 200);                // -56
        System.out.println("(byte) 128         = " + (byte) 128);                // -128
        System.out.println("(int) 3e9L         = " + (int) 3_000_000_000L);      // -1294967296

        System.out.println("\n--- Hidden cast in compound assignment ---");
        byte b = 127;
        b += 1;                              // legal: b = (byte)(b + 1)
        System.out.println("byte 127 += 1     = " + b);                          // -128
        // b = b + 1;                        // compile error: int cannot go into byte

        System.out.println("\n--- Integer division before widening ---");
        int sum = 7, count = 2;
        double wrong = sum / count;
        double right = (double) sum / count;
        System.out.println("sum / count            = " + wrong);                 // 3.0
        System.out.println("(double) sum / count   = " + right);                 // 3.5

        System.out.println("\n--- char is a number ---");
        char c = 'A';
        System.out.println(c + 1);                                               // 66
        System.out.println((char) (c + 1));                                      // B
    }
}
