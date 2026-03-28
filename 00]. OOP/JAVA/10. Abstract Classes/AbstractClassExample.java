abstract class Animal {
    String name;

    // Constructor
    Animal(String name) {
        this.name = name;
    }

    abstract void sound();

    // Normal method
    void sleep() {
        System.out.println(name + " is sleeping...");
    }
}

// Subclass Dog
class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    // Implementing abstract method
    @Override
    void sound() {
        System.out.println(name + " says: Woof Woof!");
    }
}

// Subclass Cat
class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " says: Meow Meow!");
    }
}

// Main Class
public class AbstractClassExample {
    public static void main(String[] args) {

        Animal d = new Dog("Tommy");
        Animal c = new Cat("Kitty");

        d.sound();   // Calls Dog's sound()
        d.sleep();   // Calls normal method from Animal

        c.sound();   // Calls Cat's sound()
        c.sleep();   // Calls normal method from Animal
    }
}