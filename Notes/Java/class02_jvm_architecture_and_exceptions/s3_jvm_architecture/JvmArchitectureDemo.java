package class02_jvm_architecture_and_exceptions.s3_jvm_architecture;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryPoolMXBean;

/**
 * JvmArchitectureDemo — peek at the runtime areas of the JVM you are running.
 *
 * Sample output (HotSpot, G1):
 *   Heap       : used=6MB committed=256MB max=4096MB
 *   Pools: G1 Eden Space, G1 Old Gen, Metaspace, CodeHeap 'non-nmethods', ...
 *   JIT compiler: HotSpot 64-Bit Tiered Compilers
 *   Collectors  : G1 Young Generation, G1 Old Generation
 *   Threads (platform): main + several JVM-internal ones
 */
public class JvmArchitectureDemo {

    public static void main(String[] args) {
        MemoryMXBean mem = ManagementFactory.getMemoryMXBean();
        long mb = 1024 * 1024;
        System.out.printf("Heap       : used=%dMB committed=%dMB max=%dMB%n",
                mem.getHeapMemoryUsage().getUsed() / mb,
                mem.getHeapMemoryUsage().getCommitted() / mb,
                mem.getHeapMemoryUsage().getMax() / mb);
        System.out.printf("Non-heap   : used=%dMB (Metaspace + code cache; native memory)%n",
                mem.getNonHeapMemoryUsage().getUsed() / mb);

        System.out.println("\nMemory pools the JVM manages:");
        for (MemoryPoolMXBean pool : ManagementFactory.getMemoryPoolMXBeans()) {
            System.out.println("  " + pool.getType() + "  " + pool.getName());   // HEAP / NON_HEAP
        }

        System.out.println("\nJIT compiler: " + ManagementFactory.getCompilationMXBean().getName());
        ManagementFactory.getGarbageCollectorMXBeans()
                .forEach(gc -> System.out.println("Collector   : " + gc.getName()));

        // Each thread has its own stack and PC register; main is just one of several JVM threads.
        System.out.println("\nCurrent thread : " + Thread.currentThread().getName());
        System.out.println("Live threads   : " + ManagementFactory.getThreadMXBean().getThreadCount());

        // Static fields live in the Class object (heap); the class metadata in Metaspace.
        System.out.println("Class mirror   : " + JvmArchitectureDemo.class + " (an object on the heap)");
    }
}
