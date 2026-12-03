package class01_syntax_basics_control_flow.s8_methods;

/**
 * Car — tiny class used by ConstructorDemo to show a field that holds another object.
 */
public class Car {

    static int carsBuilt = 0;      // shared by all cars
    final String model;            // set once, by the constructor
    int speed;                     // per-car state

    Car(String model) {
        this.model = model;
        carsBuilt++;
    }

    void accelerate(int delta) {
        speed += delta;
    }

    public static void test() {
        System.out.println("static method: needs no Car object");
    }

    @Override
    public String toString() {
        return model + " @ " + speed + " km/h";
    }
}
