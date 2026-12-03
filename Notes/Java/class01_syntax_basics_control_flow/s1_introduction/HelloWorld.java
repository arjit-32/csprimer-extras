package class01_syntax_basics_control_flow.s1_introduction;

/**
 * HelloWorld — the smallest complete Java program.
 *
 * Try after compiling:   javap -c class01_syntax_basics_control_flow.s1_introduction.HelloWorld
 * You will see getstatic / ldc / invokevirtual: that is the bytecode the JVM executes.
 */
public class HelloWorld {

    // The JVM calls this before any object exists, hence 'static'.
    public static void main(String[] args) {
        System.out.println("Hello, World!");   // println adds a newline
        System.out.print("Java is ");          // print does not
        System.out.print("fun!");
        System.out.println();

        // args holds command-line arguments: java HelloWorld Alice Bob
        System.out.println("Arguments received: " + args.length);   // 0 when none given
        for (String arg : args) {
            System.out.println("  arg: " + arg);
        }
    }
}
