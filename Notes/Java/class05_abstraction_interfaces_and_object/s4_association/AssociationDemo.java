package class05_abstraction_interfaces_and_object.s4_association;

/**
 * AssociationDemo — "uses-a": independent objects that interact without ownership.
 */
public class AssociationDemo {

    static class Driver {
        final String name;
        Driver(String name) { this.name = name; }
    }

    static class Car {
        final String model;
        Driver driver;   // Car uses a Driver, doesn't own them

        Car(String model) { this.model = model; }

        void assignDriver(Driver driver) {
            this.driver = driver;
        }

        void displayInfo() {
            String who = (driver != null) ? driver.name : "none";
            System.out.println(model + " | driver: " + who);
        }
    }

    public static void main(String[] args) {
        Driver rahul = new Driver("Rahul");
        Driver priya = new Driver("Priya");

        Car car = new Car("Tesla Model 3");
        car.displayInfo();

        car.assignDriver(rahul);
        car.displayInfo();

        // Drivers exist independently and can be reassigned
        car.assignDriver(priya);
        car.displayInfo();
    }
}
