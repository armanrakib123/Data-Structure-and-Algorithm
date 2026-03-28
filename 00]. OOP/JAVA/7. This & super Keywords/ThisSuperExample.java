class Animal {
    String color = "White";

    Animal() {
        System.out.println("Animal constructor called");
    }

    void eat() {
        System.out.println("Animal is eating...");
    }
}

class Dog extends Animal {
    String color = "Black";

    Dog() {
        System.out.println("Dog constructor called");
    }

    void printColor() {
        System.out.println("Dog color: " + this.color);
        System.out.println("Animal color: " + super.color);
    }

    void eat() {
        System.out.println("Dog is eating...");
        super.eat();
    }
}

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + this.id + ", Name: " + this.name);
    }

    Student() {
        this(0, "Unknown");
    }
}

public class ThisSuperExample {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rakib");
        Student s2 = new Student();

        s1.display();
        s2.display();

        System.out.println("------------------------");

        Dog d = new Dog();
        d.printColor();
        d.eat();
    }
}