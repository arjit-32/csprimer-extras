package class02_jvm_architecture_and_exceptions.s10_jvm_tools;

import java.util.ArrayList;
import java.util.List;

/**
 * JvmToolsDemo — a small program to practise the JVM tools on.
 *
 * Build and run:
 *   javac -d out JvmToolsDemo.java
 *   java -cp out -Xlog:class+load -Xlog:gc class02_jvm_architecture_and_exceptions.s10_jvm_tools.JvmToolsDemo
 *
 * While it is running (it waits ~60 s), in another terminal:
 *   jps -l                         -> find the PID
 *   jcmd <pid> VM.flags            -> effective JVM flags
 *   jcmd <pid> GC.heap_info        -> heap summary
 *   jcmd <pid> Thread.print        -> thread dump (same as jstack <pid>)
 *   jmap -histo:live <pid> | head  -> look for "[B" (byte[]) and JvmToolsDemo$Order
 *   jstat -gcutil <pid> 1000       -> live GC percentages
 *
 * And for bytecode:
 *   javap -c -p -cp out class02_jvm_architecture_and_exceptions.s10_jvm_tools.JvmToolsDemo
 */
public class JvmToolsDemo {

    record Order(int id, String customer) { }

    static int multiply(int a, int b) {
        return a * b;
    }

    static int sumUpTo(int n) {          // look at this loop's bytecode with javap -c
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("multiply(6, 7) = " + multiply(6, 7));    // 42
        System.out.println("sumUpTo(100)   = " + sumUpTo(100));      // 5050
        System.out.println("JVM            : " + System.getProperty("java.vm.name"));
        System.out.println("PID            : " + ProcessHandle.current().pid());

        // Keep some objects alive so jmap -histo:live has something to show.
        List<Order> orders = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            orders.add(new Order(i, "customer-" + i));
        }
        System.out.println("Holding " + orders.size() + " orders. Attach your tools now (waiting 60 s)...");
        Thread.sleep(60_000);
        System.out.println("Done. Still holding: " + orders.size());   // keeps 'orders' reachable
    }
}
