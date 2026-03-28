class Student {
    String name;
    int age;
    String dept;

    // Constructor 1
    Student() {
        this("Unknown"); // calls Constructor 2
        System.out.println("Default Constructor called");
    }

    // Constructor 2
    Student(String name) {
        this(name, 18); // calls Constructor 3
        System.out.println("Constructor with name called");
    }

    // Constructor 3
    Student(String name, int age) {
        this(name, age, "CSE"); // calls Constructor 4
        System.out.println("Constructor with name & age called");
    }

    // Constructor 4
    Student(String name, int age, String dept) {
        this.name = name;
        this.age = age;
        this.dept = dept;
        System.out.println("Constructor with name, age & dept called");
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Dept: " + dept);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(); // starts chaining
        s1.display();
    }
}