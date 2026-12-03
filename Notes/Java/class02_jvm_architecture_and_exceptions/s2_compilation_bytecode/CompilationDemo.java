package class02_jvm_architecture_and_exceptions.s2_compilation_bytecode;

/**
 * CompilationDemo — a tiny class to disassemble with javap.
 *
 *   javac -d out CompilationDemo.java
 *   javap -c -p -cp out class02_jvm_architecture_and_exceptions.s2_compilation_bytecode.CompilationDemo
 *
 * Expected bytecode for add():            iload_0, iload_1, iadd, ireturn
 * Expected bytecode for lineTotal():      iload_0, i2d, dload_1, dmul, ldc2_w 0.9, dmul, dreturn
 * Expected for SECONDS_PER_HOUR usage:    the folded constant 3600 (no multiplication at runtime)
 */
public class CompilationDemo {

    // Compile-time constant: javac folds 60 * 60 into 3600 and copies it into every user.
    static final int SECONDS_PER_HOUR = 60 * 60;

    static int add(int a, int b) {
        return a + b;
    }

    static double lineTotal(int qty, double price) {
        return qty * price * 0.9;   // 10% discount; note the implicit int -> double (i2d)
    }

    static int secondsIn(int hours) {
        return hours * SECONDS_PER_HOUR;  // bytecode: iload_0, sipush 3600, imul, ireturn
    }

    public static void main(String[] args) {
        System.out.println("add(2, 3)           = " + add(2, 3));            // 5
        System.out.println("lineTotal(4, 25.0)  = " + lineTotal(4, 25.0));   // 90.0
        System.out.println("secondsIn(2)        = " + secondsIn(2));         // 7200
        System.out.println("class-file version  = " + System.getProperty("java.class.version"));
    }
}
