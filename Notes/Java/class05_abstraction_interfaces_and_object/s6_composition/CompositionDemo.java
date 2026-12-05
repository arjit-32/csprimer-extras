package class05_abstraction_interfaces_and_object.s6_composition;

import java.util.List;

/**
 * CompositionDemo — strong "has-a": parts are created inside and owned by the parent.
 */
public class CompositionDemo {

    static class Room {
        final String name;
        final double area;

        Room(String name, double area) {
            this.name = name;
            this.area = area;
        }
    }

    static class House {
        final String address;
        private final List<Room> rooms;

        House(String address) {
            this.address = address;
            // Rooms are created INSIDE the House — they don't exist independently
            this.rooms = List.of(
                    new Room("Living Room", 300),
                    new Room("Bedroom", 200),
                    new Room("Kitchen", 150)
            );
        }

        void displayInfo() {
            System.out.println("House at: " + address);
            rooms.forEach(r -> System.out.println("  - " + r.name + " (" + r.area + " sq ft)"));
        }
    }

    public static void main(String[] args) {
        House house = new House("123 Main Street");
        house.displayInfo();

        // Demolishing the house leaves no external references to its rooms
        house = null;
        System.out.println("House demolished — rooms are gone too.");
    }
}
