package class02_jvm_architecture_and_exceptions.s12_garbage_collection;

/**
 * GarbageCollectionDemo — Demonstrates object dereferencing,
 * Runtime memory inspection, and requesting garbage collection.
 */
public class GarbageCollectionDemo {

    static class HeavyPayload {
        private final byte[] memoryBuffer = new byte[1024 * 1024]; // 1 MB payload
        private final int id;

        public HeavyPayload(int id) {
            this.id = id;
        }

        public int getId() { return id; }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Inspecting JVM Runtime Memory ===");
        Runtime runtime = Runtime.getRuntime();

        long maxMemoryMB = runtime.maxMemory() / (1024 * 1024);
        long totalMemoryMB = runtime.totalMemory() / (1024 * 1024);
        long freeMemoryMB = runtime.freeMemory() / (1024 * 1024);

        System.out.println("Max Heap Memory   : " + maxMemoryMB + " MB (-Xmx)");
        System.out.println("Current Allocated : " + totalMemoryMB + " MB");
        System.out.println("Initial Free Heap : " + freeMemoryMB + " MB");

        System.out.println("\n=== 2. Allocating & Dereferencing Objects ===");
        // Allocate 50 MB of objects
        HeavyPayload[] payloads = new HeavyPayload[50];
        for (int i = 0; i < payloads.length; i++) {
            payloads[i] = new HeavyPayload(i);
        }

        long memoryAfterAllocation = runtime.freeMemory() / (1024 * 1024);
        System.out.println("Free memory after allocating 50 MB: " + memoryAfterAllocation + " MB");

        // Sever the GC Root references (objects become eligible for Garbage Collection!)
        for (int i = 0; i < payloads.length; i++) {
            payloads[i] = null;
        }
        System.out.println("Dereferenced all 50 objects (now unreachable from GC Roots).");

        System.out.println("\n=== 3. Requesting Garbage Collection ===");
        System.gc(); // Suggestion to JVM to execute Garbage Collection

        try {
            Thread.sleep(100); // Give GC thread a moment
        } catch (InterruptedException ignored) {}

        long memoryAfterGC = runtime.freeMemory() / (1024 * 1024);
        System.out.println("Free memory after System.gc()      : " + memoryAfterGC + " MB");
        System.out.printf("Reclaimed approximately %,d MB of heap memory!%n", (memoryAfterGC - memoryAfterAllocation));
    }
}
