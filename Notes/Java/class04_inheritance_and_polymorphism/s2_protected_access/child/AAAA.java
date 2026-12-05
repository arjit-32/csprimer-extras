package class04_inheritance_and_polymorphism.s2_protected_access.child;

import class04_inheritance_and_polymorphism.s2_protected_access.parent.Animal;

/** A NON-subclass in a different package: only public members of Animal are reachable. */
public class AAAA {

    public void xyz() {
        Animal animal = new Animal();
        System.out.println(animal.species);   // public: OK
        // System.out.println(animal.name);   // COMPILE ERROR: protected, and AAAA is not a subclass
    }
}
