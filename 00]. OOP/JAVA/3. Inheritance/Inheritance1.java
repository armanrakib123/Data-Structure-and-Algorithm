class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Student extends Person {
    String studentId;

    Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    void show() {
        display();
        System.out.println("Student ID: " + studentId);
    }

    public static void main(String[] args) {
        Student s = new Student("Rakib", 21, "ST123");
        s.show();
    }
}