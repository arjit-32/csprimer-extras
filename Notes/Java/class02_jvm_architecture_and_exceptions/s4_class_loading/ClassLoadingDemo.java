package class02_jvm_architecture_and_exceptions.s4_class_loading;

import java.sql.Connection;

/**
 * ClassLoadingDemo — which loader loaded what, and how parent delegation looks from Java.
 *
 * Expected output (Java 17/21):
 *   String            -> null                     (bootstrap)
 *   Connection (java.sql) -> jdk.internal.loader.ClassLoaders$PlatformClassLoader@...
 *   ClassLoadingDemo  -> jdk.internal.loader.ClassLoaders$AppClassLoader@...
 *
 *   Chain for ClassLoadingDemo:
 *     app      jdk.internal.loader.ClassLoaders$AppClassLoader@...
 *     platform jdk.internal.loader.ClassLoaders$PlatformClassLoader@...
 *     bootstrap (null)
 */
public class ClassLoadingDemo {

    public static void main(String[] args) {
        System.out.println("String            -> " + String.class.getClassLoader());
        System.out.println("Connection (java.sql) -> " + Connection.class.getClassLoader());
        System.out.println("ClassLoadingDemo  -> " + ClassLoadingDemo.class.getClassLoader());

        System.out.println("\nChain for ClassLoadingDemo:");
        ClassLoader loader = ClassLoadingDemo.class.getClassLoader();
        while (loader != null) {
            System.out.println("  " + loader.getName() + "  " + loader);   // names: "app", "platform"
            loader = loader.getParent();
        }
        System.out.println("  bootstrap (null)");

        // ClassNotFoundException: we asked for a class by name at runtime and nobody could find it.
        try {
            Class.forName("com.shop.payments.StripeGateway");
        } catch (ClassNotFoundException e) {
            System.out.println("\nClassNotFoundException: " + e.getMessage());
            // -> com.shop.payments.StripeGateway   (app -> platform -> bootstrap all said no)
        }

        // A class found through delegation is the same Class object no matter who asks.
        try {
            Class<?> viaName = Class.forName("java.lang.String");
            System.out.println("Class.forName(String) == String.class ? " + (viaName == String.class)); // true
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }
}
