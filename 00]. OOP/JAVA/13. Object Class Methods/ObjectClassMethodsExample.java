class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }


    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Student s = (Student) obj;
        return id == s.id && name.equals(s.name);
    }

    @Override
    public int hashCode() {
        return id * 31 + name.hashCode();
    }
}

public class ObjectClassMethodsExample {
    public static void main(String[] args) throws CloneNotSupportedException {
        Student s1 = new Student(101, "Rakib");
        Student s2 = new Student(101, "Rakib");
        Student s3 = new Student(102, "Arman");

        // toString()
        System.out.println("toString() Example:");
        System.out.println(s1);

        // equals()
        System.out.println("\nequals() Example:");
        System.out.println("s1.equals(s2)? " + s1.equals(s2)); // true
        System.out.println("s1.equals(s3)? " + s1.equals(s3)); // false

        // hashCode()
        System.out.println("\nhashCode() Example:");
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s2 hashCode: " + s2.hashCode());
        System.out.println("s3 hashCode: " + s3.hashCode());

        // getClass()
        System.out.println("\ngetClass() Example:");
        System.out.println("Class of s1: " + s1.getClass().getName());

        System.gc(); // Request Garbage Collector
    }
}