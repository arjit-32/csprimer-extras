package class05_abstraction_interfaces_and_object.s10_enums;

import java.util.EnumMap;
import java.util.EnumSet;

/**
 * EnumsDemo — Demonstrates enum declaration, fields, methods, switch on enum,
 * EnumSet, and EnumMap.
 */
public class EnumsDemo {

    public enum Priority {
        LOW(1, "Can wait"),
        MEDIUM(2, "Normal business priority"),
        HIGH(3, "Urgent attention required"),
        CRITICAL(4, "Immediate production blocker");

        private final int level;
        private final String description;

        Priority(int level, String description) {
            this.level = level;
            this.description = description;
        }

        public int getLevel() { return level; }
        public String getDescription() { return description; }

        public boolean isUrgent() {
            return this == HIGH || this == CRITICAL;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Iterating Enum Constants with values() ===");
        for (Priority p : Priority.values()) {
            System.out.printf("Priority: %-8s | Level: %d | Urgent: %-5b | Desc: %s%n", 
                p.name(), p.getLevel(), p.isUrgent(), p.getDescription());
        }

        System.out.println("\n=== 2. Switch on Enum ===");
        Priority current = Priority.CRITICAL;
        String action = switch (current) {
            case LOW, MEDIUM -> "Assign to standard queue";
            case HIGH        -> "Notify team lead";
            case CRITICAL    -> "Page on-call engineer immediately!";
        };
        System.out.println("Action for " + current + ": " + action);

        System.out.println("\n=== 3. High-Performance EnumSet ===");
        // EnumSet is backed by a single 64-bit long bitmask!
        EnumSet<Priority> escalations = EnumSet.of(Priority.HIGH, Priority.CRITICAL);
        System.out.println("Escalation set contains CRITICAL? " + escalations.contains(Priority.CRITICAL));
        System.out.println("Escalation set contains LOW?      " + escalations.contains(Priority.LOW));

        System.out.println("\n=== 4. High-Performance EnumMap ===");
        EnumMap<Priority, Integer> ticketCounts = new EnumMap<>(Priority.class);
        ticketCounts.put(Priority.LOW, 14);
        ticketCounts.put(Priority.HIGH, 3);
        ticketCounts.put(Priority.CRITICAL, 1);

        System.out.println("Active tickets by priority: " + ticketCounts);
    }
}
