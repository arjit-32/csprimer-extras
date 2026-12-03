package class02_jvm_architecture_and_exceptions.s1_jdk_jre_jvm;

/**
 * JdkJreJvmDemo — Which Java am I actually running?
 *
 * Typical output (values differ per machine):
 *   JVM name        : OpenJDK 64-Bit Server VM
 *   JVM vendor      : Eclipse Adoptium
 *   Java version    : 21.0.2
 *   Class-file ver  : 65.0        (Java 21 -> 65; Java 17 -> 61; Java 8 -> 52)
 *   Is JDK?         : true        (the compiler module is present)
 */
public class JdkJreJvmDemo {

    public static void main(String[] args) {
        System.out.println("JVM name        : " + System.getProperty("java.vm.name"));
        System.out.println("JVM vendor      : " + System.getProperty("java.vm.vendor"));
        System.out.println("Java version    : " + System.getProperty("java.version"));
        System.out.println("Java home       : " + System.getProperty("java.home"));
        System.out.println("Class-file ver  : " + System.getProperty("java.class.version"));
        System.out.println("OS / arch       : " + System.getProperty("os.name") + " / " + System.getProperty("os.arch"));

        // A JDK contains the jdk.compiler module (javac); a jlink'd runtime usually does not.
        boolean isJdk = ModuleLayer.boot().findModule("jdk.compiler").isPresent();
        System.out.println("Is JDK?         : " + isJdk);

        // Same bytecode, different platform-specific JVMs underneath.
        System.out.println("\nThis same .class file runs unchanged on Windows, Linux and macOS —"
                + "\nit is the JVM that is platform-specific, not the bytecode.");
    }
}
