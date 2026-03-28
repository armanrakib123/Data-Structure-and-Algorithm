class Student {
    String name;
    int age;


    Student() {
        name = "Unknown";
        age = 0;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Default_Constructor {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}