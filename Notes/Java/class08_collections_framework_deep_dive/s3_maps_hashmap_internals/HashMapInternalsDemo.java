package class08_collections_framework_deep_dive.s3_maps_hashmap_internals;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMapInternalsDemo — Demonstrates hash map put/get, collision behavior,
 * and entrySet traversal.
 */
public class HashMapInternalsDemo {

    // Deliberate hash collision key to demonstrate internal bucket chaining
    static class CollidingKey {
        private final String id;

        public CollidingKey(String id) {
            this.id = id;
        }

        @Override
        public int hashCode() {
            // Force every key into the exact same hash code (bucket index 0)
            return 42;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof CollidingKey ck)) return false;
            return id.equals(ck.id);
        }

        @Override
        public String toString() {
            return "Key(" + id + ")";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Standard HashMap Operations ===");
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Laptops", 45);
        inventory.put("Monitors", 120);
        inventory.put("Keyboards", 85);

        // Idiomatic Map iteration using entrySet()
        System.out.println("Inventory Items (entrySet traversal):");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.printf("  %-10s : %d units%n", entry.getKey(), entry.getValue());
        }

        // Modern getOrDefault and computeIfAbsent
        int mice = inventory.getOrDefault("Mice", 0);
        System.out.println("Mice stock (getOrDefault): " + mice);

        inventory.computeIfAbsent("Mice", k -> 200);
        System.out.println("Mice stock after computeIfAbsent: " + inventory.get("Mice"));

        System.out.println("\n=== 2. Simulating Hash Collisions & Bucket Chaining ===");
        Map<CollidingKey, String> collisionMap = new HashMap<>();

        // Adding 10 colliding keys. Inside HashMap, these all enter the SAME bucket!
        for (int i = 1; i <= 10; i++) {
            collisionMap.put(new CollidingKey("ID-" + i), "Value #" + i);
        }

        System.out.printf("Successfully stored %,d colliding keys in a single bucket!%n", collisionMap.size());
        System.out.println("Querying colliding key ID-7: " + collisionMap.get(new CollidingKey("ID-7")));
        System.out.println("Note: Because bucket size exceeded 8, Java 8+ internally treeified this bucket into a Red-Black tree!");
    }
}
