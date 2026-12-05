package class04_inheritance_and_polymorphism.s4_polymorphism;

/** Boxing in overload resolution: 1L boxes to Long (not Integer); a plain int cannot become Long. */
public class Sample {
    void show(Long l)    { System.out.println("Long"); }
    void show(Integer i) { System.out.println("Integer"); }

    public static void main(String[] args) {
        Sample obj = new Sample();
        obj.show(1L);      // Long
        obj.show(1);       // Integer
        // obj.show((short) 1);   // compile error: short can't box to Integer or Long (no widening+boxing)
    }
}
