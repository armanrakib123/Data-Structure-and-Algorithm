class Class {

    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int newAge) {
        if(newAge > 0){
            age = newAge;
        } else {
            System.out.println("Invalid age!");
        }
    }
}

public class  Encapsulation{
    public static void main(String[] args) {
        Class p1 = new Class();
        p1.setName("Arman");
        p1.setAge(25);

        System.out.println("Name: " + p1.getName());
        System.out.println("Age: " + p1.getAge());
    }
}
