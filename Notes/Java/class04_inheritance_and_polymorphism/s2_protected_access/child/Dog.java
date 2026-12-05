package class04_inheritance_and_polymorphism.s2_protected_access.child;

import class04_inheritance_and_polymorphism.s2_protected_access.parent.Animal;

/** Dog lives in a DIFFERENT package from Animal but extends it, so protected members are reachable. */
public class Dog extends Animal {

    private final String breed;

    public Dog(int id, String name, int age, String breed) {
        super(id, name, age, "Dog");
        this.breed = breed;                       // (the old demo self-assigned: this.breed = breed on a missing param)
    }

    public void showDetails(Dog otherDog, Animal plainAnimal) {
        System.out.println("name  = " + name);              // protected via this: OK
        System.out.println("age   = " + age);               // protected via this: OK
        System.out.println("breed = " + breed);             // Dog's own private
        System.out.println("other = " + otherDog.name);     // protected via a Dog reference: OK
        // System.out.println(plainAnimal.name);            // COMPILE ERROR: reference type is Animal
        // plainAnimal.displayInfo();                       // COMPILE ERROR: same reason
        // System.out.println(id);                          // COMPILE ERROR: private in Animal
        displayInfo();                                       // protected method via this: OK
        System.out.println("species= " + plainAnimal.species); // public: always OK
    }

    public static void main(String[] args) {
        Dog rex = new Dog(1, "Rex", 3, "Labrador");
        Dog fido = new Dog(2, "Fido", 5, "Beagle");
        rex.showDetails(fido, new Animal(3, "Kitty", 2, "Cat"));
        // Output:
        // name  = Rex
        // age   = 3
        // breed = Labrador
        // other = Fido
        // [LOG] Animal id=1
        // Name: Rex | Age: 3 | Species: Dog
        // species= Cat
    }
}
