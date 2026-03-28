class Person {
    String name;
    int age;

    // Parent Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person Constructor called");
    }
}

class Student extends Person {
    String dept;

    // Child Constructor
    Student(String name, int age, String dept) {
        super(name, age); // calls parent constructor
        this.dept = dept;
        System.out.println("Student Constructor called");
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Dept: " + dept);
    }
}

public class Main2 {
    public static void main(String[] args) {
        Student s = new Student("Rakib", 21, "CSE");
        s.display();
    }
}